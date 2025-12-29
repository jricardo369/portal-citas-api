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

import com.cargosyabonos.application.port.in.HistoriaClinicaUseCase;
import com.cargosyabonos.domain.HistoriaClinicaEntity;

@RequestMapping("/historia-clinica")
@RestController
public class HistoriaClinicaController {

	Logger log = LoggerFactory.getLogger(HistoriaClinicaController.class);

	@Autowired
	HistoriaClinicaUseCase HistoriaClinicaUseCase;

	@GetMapping
	public List<HistoriaClinicaEntity> obtenerHistorialesClinica() {
		return HistoriaClinicaUseCase.obtenerHistorialesClinica();
	}
	
	@GetMapping("{idHistoriaClinica}")
	public HistoriaClinicaEntity obtenerHistorialPorId(@PathVariable("idHistoriaClinica") int idHistoriaClinica) {
		return HistoriaClinicaUseCase.buscarPorId(idHistoriaClinica);
	}
	
	@GetMapping("por-paciente/{idPaciente}")
	public HistoriaClinicaEntity obtenerHistorialPorIdPaciente(@PathVariable("idPaciente") int idPaciente) {
		return HistoriaClinicaUseCase.buscarPorPaciente(idPaciente);
	}

	@PostMapping
	public HistoriaClinicaEntity crearHistorial(@RequestBody HistoriaClinicaEntity historiaClinica) {
		System.out.println("hc:"+historiaClinica);
		return HistoriaClinicaUseCase.crearHistoriaClinica(historiaClinica);
	}
	
	@PutMapping
	public void actualizarHistorial(@RequestBody HistoriaClinicaEntity historiaClinica) {
		HistoriaClinicaUseCase.actualizarHistoriaClinica(historiaClinica);
	}
	
	@DeleteMapping("{idHistoriaClinica}")
	public void eliminarHistorial(@PathVariable("idHistoriaClinica") int idHistorial) {
		HistoriaClinicaUseCase.eliminarHistoriaClinica(idHistorial);
	}

}
