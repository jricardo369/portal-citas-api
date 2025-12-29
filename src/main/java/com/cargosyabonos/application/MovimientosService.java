package com.cargosyabonos.application;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cargosyabonos.domain.MetodoPagoEntity;
import com.cargosyabonos.application.port.out.MetodosPagoPort;
import com.cargosyabonos.UtilidadesAdapter;
import com.cargosyabonos.application.port.in.MovimientosUseCase;
import com.cargosyabonos.application.port.out.EnviarCorreoPort;
import com.cargosyabonos.application.port.out.MovimientosPort;
import com.cargosyabonos.application.port.out.PacientesPort;
import com.cargosyabonos.application.port.out.TipoMovimientosPort;
import com.cargosyabonos.domain.Adeudo;
import com.cargosyabonos.domain.Movimiento;
import com.cargosyabonos.domain.MovimientoEntity;
import com.cargosyabonos.domain.PacienteEntity;
import com.cargosyabonos.domain.TipoMovimientoEntity;
@Service
public class MovimientosService implements MovimientosUseCase{
	
	Logger log = LoggerFactory.getLogger(MovimientosService.class);
	
	@Autowired
	private MovimientosPort movPort;
	
	@Autowired
	private EnviarCorreoPort envCorrPort;
	
	@Autowired
	private PacientesPort pctPort;
	
	@Autowired
	private TipoMovimientosPort tmovPort;
	
	@Autowired
	private MetodosPagoPort mpPort;

	@Override
	public List<MovimientoEntity> obtenerUltimosMovimientosDePaciente(int idPaciente) {
		return movPort.obtenerUltimosMovimientosDePaciente(idPaciente);
	}

	@Override
	public List<MovimientoEntity> obtenerMovimientosDePacientePorFecha(int idPaciente, Date fechai, Date fechaf) {
		return movPort.obtenerMovimientosDePacientePorFecha(idPaciente, fechai, fechaf);
	}

	@Override
	public void crearMovimiento(Movimiento mov, boolean envioNotificacion, boolean credito, BigDecimal abono) {
		
		MovimientoEntity me = convertirAMovimientoEntity(mov);
		me.setFolio("0000000324");
		
		if(envioNotificacion){
			
			Map<String, Object> params = new HashMap<>();
			
			params.put("${usuario}", me.getPaciente().getNombre());
			BigDecimal sald = movPort.obtenerAdeudo(mov.getIdPaciente());
			if(me.getTipoMovimiento().getIdTipo() == 1){
				sald = sald.add(me.getMonto());
			}else{
				sald = sald.subtract(me.getMonto());
			}
			
			String saldo = UtilidadesAdapter.currencyFormat(sald);
			params.put("${saldo}", saldo);
			String monto = UtilidadesAdapter.currencyFormat( me.getMonto());
			params.put("${monto}", monto);
			params.put("${tipo}",me.getTipoMovimiento().getDescripcion().toLowerCase());
			
			log.info("cliente:"+me.getPaciente().getSociedad().getSociedad());
			envCorrPort.enviarCorreoMovimiento(me.getPaciente().getCorreoElectronico(), params, me.getPaciente().getSociedad());
			
		}
		movPort.crearMovimiento(me);
		if(credito){
			MovimientoEntity ma = new MovimientoEntity();
			ma.setFecha(me.getFecha());
			ma.setDescripcion(me.getDescripcion());
			ma.setMetodoPago(me.getMetodoPago());
			ma.setMonto(abono);
			ma.setPaciente(me.getPaciente());
			TipoMovimientoEntity t = tmovPort.obtenerMovimiento(2);
			ma.setTipoMovimiento(t);
			movPort.crearMovimiento(ma);
		}
	}
	
	@Override
	public MovimientoEntity obtenerMovimiento(int idMovimiento){
		return movPort.obtenerMovimiento(idMovimiento);
	}

	@Override
	public void actualizarMovimiento(Movimiento mov) {
		movPort.actualizarMovimiento(convertirAMovimientoEntity(mov));
	}

	@Override
	public void eliminarMovimiento(int idMov) {
		MovimientoEntity m = movPort.obtenerMovimiento(idMov);
		movPort.eliminarMovimiento(m);
	}

	@Override
	public Adeudo obtenerAdeudo(int idCliente) {
		Adeudo a = new Adeudo();
		a.setAdeudo(movPort.obtenerAdeudo(idCliente));
		return a;
	}
	
	private MovimientoEntity convertirAMovimientoEntity(Movimiento mov){
		MovimientoEntity m = new MovimientoEntity();
		m.setFecha(mov.getFecha());
		m.setFolio(mov.getFolio());
		MetodoPagoEntity mp = mpPort.buscarPorId(mov.getIdMetodoPago());
		m.setMetodoPago(mp);
		m.setMonto(mov.getMonto());
		PacienteEntity p = pctPort.buscarPorId(mov.getIdPaciente());
		m.setPaciente(p);
		m.setDescripcion(mov.getDescripcion());
		TipoMovimientoEntity tm = tmovPort.buscarPorId(mov.getIdTipoMovimiento());
		m.setTipoMovimiento(tm);
		return m;
	}

	@Override
	public List<MovimientoEntity> obtenerMovimientos() {
		return movPort.obtenerMovimientos();
	}
	
	@Override
	public List<MovimientoEntity> obtenerMovimientosPorSociedad(int idSociedad){
		return movPort.obtenerMovimientosPorSociedad(idSociedad);
	}


}
