package com.cargosyabonos.application.port.in;

import java.sql.Date;
import java.util.List;

import com.cargosyabonos.domain.Cita;
import com.cargosyabonos.domain.CitaEntity;

public interface CitasUseCase {

	public List<CitaEntity> obtenerCitas(); 
	public List<CitaEntity> obtenerCitasDeSociedad(int idSociedad); 
	public CitaEntity buscarPorId(int idcita);
	public List<CitaEntity> obtenerCitasSemana(Date fecha);
	public List<CitaEntity> obtenerCitasSemanaDeSociedad(Date fecha,int idSociedad);
	public void crearCita(Cita cita);
	public void actualizarCita(Cita cita);
	public void eliminarCita(int idCita);
	public int numeroDeCitasDelDía();
	
}
