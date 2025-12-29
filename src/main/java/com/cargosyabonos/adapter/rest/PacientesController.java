package com.cargosyabonos.adapter.rest;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cargosyabonos.application.port.in.PacientesUseCase;
import com.cargosyabonos.domain.Paciente;
import com.cargosyabonos.domain.PacienteEntity;

@RequestMapping("/pacientes")
@RestController
public class PacientesController {

	Logger log = LoggerFactory.getLogger(PacientesController.class);

	@Autowired
	PacientesUseCase pctUseCase;

	@GetMapping
	public List<PacienteEntity> obtenerpacientes() {
		return pctUseCase.obtenerPacientes();
	}
	
	@GetMapping("por-sociedad/{idSociedad}")
	public List<PacienteEntity> obtenerpacientesPorSociedad(@PathVariable("idSociedad") int idSociedad) {
		return pctUseCase.obtenerPacientesPorSociedad(idSociedad);
	}

	@GetMapping("por-nombre")
	public List<PacienteEntity> buscarPorNombre(String nombre) {
		return pctUseCase.buscarPorNombre(nombre);
	}
	
	@GetMapping("{id-paciente}")
	public PacienteEntity buscarPorId(@PathVariable("id-paciente") int idPaciente) {
		return pctUseCase.buscarPorIdPaciente(idPaciente);
	}

	@PostMapping
	public PacienteEntity crearpaciente(@RequestBody PacienteEntity paciente) {
		return pctUseCase.crearPaciente(paciente,false);
	}
	
	@PutMapping
	public void actualizarpaciente(@RequestBody PacienteEntity paciente) {
		pctUseCase.crearPaciente(paciente,true);
	}
	
	@DeleteMapping("{id-paciente}")
	public void eliminarpaciente(@PathVariable("id-paciente") int idPaciente) {
		pctUseCase.eliminarPaciente(idPaciente);
	}
	
	@GetMapping("datos-paciente/{idPaciente}")
	public Paciente obtenerDatosPaciente(@PathVariable("idPaciente") int idPaciente) {
		return pctUseCase.obtenerDatosPaciente(idPaciente);
	}

}
