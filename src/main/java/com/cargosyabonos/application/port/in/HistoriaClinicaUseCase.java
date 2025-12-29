package com.cargosyabonos.application.port.in;

import java.util.List;

import com.cargosyabonos.domain.HistoriaClinicaEntity;

public interface HistoriaClinicaUseCase {

	public List<HistoriaClinicaEntity> obtenerHistorialesClinica(); 
	public HistoriaClinicaEntity buscarPorId(int idHistorial);
	public HistoriaClinicaEntity crearHistoriaClinica(HistoriaClinicaEntity HistoriaClinica);
	public HistoriaClinicaEntity buscarPorPaciente(int idPaciente);
	public void actualizarHistoriaClinica(HistoriaClinicaEntity HistoriaClinica);
	public void eliminarHistoriaClinica(int HistoriaClinica);
	
}
