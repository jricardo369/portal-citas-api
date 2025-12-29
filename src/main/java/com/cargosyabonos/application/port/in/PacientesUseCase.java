package com.cargosyabonos.application.port.in;

import java.util.List;

import com.cargosyabonos.domain.Paciente;
import com.cargosyabonos.domain.PacienteEntity;

public interface PacientesUseCase {

	public List<PacienteEntity> obtenerPacientes();
	public List<PacienteEntity> obtenerPacientesPorSociedad(int idSociedad);
	public List<PacienteEntity> buscarPorNombre(String nombre);
	public PacienteEntity buscarPorIdPaciente(int idPaciente);
	public PacienteEntity crearPaciente(PacienteEntity paciente,boolean esActualizar);
	public void actualizarPaciente(PacienteEntity paciente);
	public void eliminarPaciente(int idPaciente);
	public Paciente obtenerDatosPaciente(int idpaciente);
	
}
