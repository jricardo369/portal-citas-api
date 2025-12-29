package com.cargosyabonos.application;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cargosyabonos.UtilidadesAdapter;
import com.cargosyabonos.application.port.in.CitasUseCase;
import com.cargosyabonos.application.port.in.ReportesUseCase;
import com.cargosyabonos.application.port.out.jpa.CitaJpa;
import com.cargosyabonos.application.port.out.jpa.MovimientoJpa;
import com.cargosyabonos.domain.CitaEntity;
import com.cargosyabonos.domain.ReporteInicio;
import com.cargosyabonos.domain.ReporteMovimientos;

@Service
public class ReportesService implements ReportesUseCase {

	Logger log = LoggerFactory.getLogger(ReportesService.class);

	@Autowired
	CitaJpa citaJpa;
	
	@Autowired
	MovimientoJpa movJpa;
	
	@Autowired
	CitasUseCase citaUseCase;

	@Override
	public String ultimaCitaPaciente(int idPaciente) {
		String salida = "";
		List<CitaEntity> c = citaJpa.ultimaCitaPaciente(idPaciente);
		if (!c.isEmpty()) {
			CitaEntity e = c.get(0);
			salida =  "Su proxima cita es "+UtilidadesAdapter.fechaEnLetra(e.getFecha())
			+" de "+ e.getHora()+ " " + e.getTipo();
		}else{
			salida = "No tiene cita agendada";
		}
		return salida;
	}
	
	@Override
	public ReporteInicio reporteInicio() {
		ReporteInicio r = new ReporteInicio();
		int numeroCitas = citaJpa.numeroDeCitasDelDía();
		r.setCitasPendientes(numeroCitas);
		BigDecimal cargos = movJpa.obtenerSumaTipoMovimiento(1) == null ? BigDecimal.ZERO : movJpa.obtenerSumaTipoMovimiento(1);
		BigDecimal abonos = movJpa.obtenerSumaTipoMovimiento(2) == null ? BigDecimal.ZERO : movJpa.obtenerSumaTipoMovimiento(2);
		r.setTotalAdeudos(cargos);
		r.setTotalIngreso(abonos);
		return r;
	}
	
	@Override
	public ReporteMovimientos reporteMovDePaciente(int idPaciente,Date fechai, Date fechaf){
		ReporteMovimientos r = new ReporteMovimientos();
		BigDecimal cargos = movJpa.obtenerSumaTipoMovimientoYPaciente(1, idPaciente,fechai,fechaf) == null ? BigDecimal.ZERO : movJpa.obtenerSumaTipoMovimientoYPaciente(1, idPaciente,fechai,fechaf);
		BigDecimal abonos = movJpa.obtenerSumaTipoMovimientoYPaciente(2, idPaciente,fechai,fechaf) == null ? BigDecimal.ZERO : movJpa.obtenerSumaTipoMovimientoYPaciente(2, idPaciente,fechai,fechaf);
		BigDecimal saldo = cargos.subtract(abonos);
		r.setSaldo(saldo);
		r.setTotalAdeudos(cargos);
		r.setTotalIngreso(abonos);
		return r;
	}
	
	@Override
	public ReporteMovimientos reporteMovGeneral(int idSociedad){
		ReporteMovimientos r = new ReporteMovimientos();
		BigDecimal cargos = movJpa.obtenerSumaTipoMovimientoYSociedad(1,idSociedad) == null ? BigDecimal.ZERO : movJpa.obtenerSumaTipoMovimiento(1);
		BigDecimal abonos = movJpa.obtenerSumaTipoMovimientoYSociedad(2,idSociedad) == null ? BigDecimal.ZERO : movJpa.obtenerSumaTipoMovimiento(2);
		BigDecimal saldo = cargos.subtract(abonos);
		r.setSaldo(saldo);
		r.setTotalAdeudos(cargos);
		r.setTotalIngreso(abonos);
		return r;
	}

}
