package com.cargosyabonos.application;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.cargosyabonos.application.port.in.PacientesUseCase;
import com.cargosyabonos.application.port.out.PacientesPort;
import com.cargosyabonos.domain.Paciente;
import com.cargosyabonos.domain.PacienteEntity;

@Service
public class PacientesService implements PacientesUseCase {

	Logger log = LoggerFactory.getLogger(PacientesService.class);

	@Autowired
	private PacientesPort pctPort;

	@Override
	public List<PacienteEntity> obtenerPacientes() {
		return pctPort.obtenerPacientes();
	}

	@Override
	public List<PacienteEntity> obtenerPacientesPorSociedad(int idSociedad) {
		return pctPort.obtenerPacientesPorSociedad(idSociedad);
	}

	@Override
	public List<PacienteEntity> buscarPorNombre(String nombre) {
		return pctPort.buscarPorNombre(nombre);
	}

	@Override
	public PacienteEntity buscarPorIdPaciente(int idPaciente) {
		return pctPort.buscarPorId(idPaciente);
	}

	@Override
	public PacienteEntity crearPaciente(PacienteEntity paciente, boolean esActualizar) {
		List<PacienteEntity> lpe = pctPort.buscarPorNombre(paciente.getNombre());
		if (!esActualizar) {
			if (lpe.isEmpty()) {
				return pctPort.crearPaciente(paciente);
			} else {
				// Error de duplicidad
				throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre del paciente ya existe");
			}
		} else {
			return pctPort.crearPaciente(paciente);
		}
	}

	@Override
	public void actualizarPaciente(PacienteEntity paciente) {
		pctPort.actualizarPaciente(paciente);
	}

	@Override
	public void eliminarPaciente(int idPaciente) {
		boolean salida = pctPort.eliminarPaciente(pctPort.buscarPorId(idPaciente));
		if (!salida) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"El paciente no puede ser eliminado porque tiene citas y/o historiales asociados");
		}
	}

	@Override
	public Paciente obtenerDatosPaciente(int idpaciente) {
		return pctPort.obtenerDatosPaciente(idpaciente);
	}

}
