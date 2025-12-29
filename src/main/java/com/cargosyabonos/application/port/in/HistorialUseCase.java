package com.cargosyabonos.application.port.in;

import java.sql.Date;
import java.util.List;

import com.cargosyabonos.domain.Historial;
import com.cargosyabonos.domain.HistorialEntity;

public interface HistorialUseCase {

	public List<HistorialEntity> obtenerHistoriales(); 
	public HistorialEntity buscarPorId(int idHistorial);
	public List<HistorialEntity> obtenerHistorialsPorFecha(Date fecha);
	public List<HistorialEntity> obtenerHistorialesPorFechaYPaciente(Date fechai,Date fechaf,int idPaciente);
	public List<HistorialEntity> obtenerHistorialesPorFechaYPacientePorSociedad(Date fechai,Date fechaf,int idPaciente,int idSociedad);
	public HistorialEntity crearHistorial(Historial Historial);
	public void actualizarHistorial(Historial Historial);
	public void eliminarHistorial(int idHistorial);
	public List<HistorialEntity> obtenerHistorialesPorPaciente(int idPaciente);
	
}
