package com.cargosyabonos.application.port.in;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.cargosyabonos.domain.Adeudo;
import com.cargosyabonos.domain.Movimiento;
import com.cargosyabonos.domain.MovimientoEntity;

public interface MovimientosUseCase {

	public List<MovimientoEntity> obtenerMovimientosPorSociedad(int idSociedad);
	public List<MovimientoEntity> obtenerMovimientos();
	public List<MovimientoEntity> obtenerUltimosMovimientosDePaciente(int idPaciente); 
	public List<MovimientoEntity> obtenerMovimientosDePacientePorFecha(int idPaciente,Date fechai,Date fechaf);
	public MovimientoEntity obtenerMovimiento(int idMovimiento);
	public void crearMovimiento(Movimiento mov,boolean envioNotificacion,boolean credito, BigDecimal abono);
	public void actualizarMovimiento(Movimiento mov);
	public void eliminarMovimiento(int idMov);
	public Adeudo obtenerAdeudo(int idCliente);
	
}
