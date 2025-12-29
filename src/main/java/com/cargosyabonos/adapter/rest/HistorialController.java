package com.cargosyabonos.adapter.rest;

import java.sql.Date;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cargosyabonos.application.port.in.HistorialUseCase;
import com.cargosyabonos.domain.Historial;
import com.cargosyabonos.domain.HistorialEntity;

@RequestMapping("/historiales")
@RestController
public class HistorialController {

	Logger log = LoggerFactory.getLogger(HistorialController.class);

	@Autowired
	HistorialUseCase HistorialUseCase;

	@GetMapping
	public List<HistorialEntity> obtenerHistorials() {
		return HistorialUseCase.obtenerHistoriales();
	}
	
	@GetMapping("{idHistorial}")
	public HistorialEntity obtenerHistorialPorId(@PathVariable("idHistorial") int idHistorial) {
		return HistorialUseCase.buscarPorId(idHistorial);
	}
	
	@GetMapping("historiales-por-fecha/{fecha}")
	public List<HistorialEntity> obtenerHistorialsDeFecha(@PathVariable("fecha") Date fecha) {
		System.out.println("fecha:"+fecha);
		return HistorialUseCase.obtenerHistorialsPorFecha(fecha);
	}
	
	@GetMapping("historiales-por-semana/{idPaciente}")
	public List<HistorialEntity> obtenerHistorialsPorSemana(@RequestParam("fechai") Date fechai,
			@RequestParam("fechaf") Date fechaf,@PathVariable("idPaciente") int idPaciente) {
		return HistorialUseCase.obtenerHistorialesPorFechaYPaciente(fechai, fechaf, idPaciente);
	}
	
	@GetMapping("historiales-por-semana/{idPaciente}/{idSociedad}")
	public List<HistorialEntity> obtenerHistorialsPorSemanaPorSociedad(@RequestParam("fechai") Date fechai,
			@RequestParam("fechaf") Date fechaf,@PathVariable("idPaciente") int idPaciente,
			@PathVariable("idSociedad") int iSociedad) {
		return HistorialUseCase.obtenerHistorialesPorFechaYPaciente(fechai, fechaf, idPaciente);
	}
	
	@GetMapping("de-paciente/{idPaciente}")
	public List<HistorialEntity> obtenerHistorialesDePaciente(@PathVariable("idPaciente") int idPaciente) {
		return HistorialUseCase.obtenerHistorialesPorPaciente(idPaciente);
	}

	@PostMapping
	public HistorialEntity crearHistorial(@RequestBody Historial Historial) {
		return HistorialUseCase.crearHistorial(Historial);
	}
	
	@PutMapping
	public void actualizarHistorial(@RequestBody Historial Historial) {
		HistorialUseCase.crearHistorial(Historial);
	}
	
	@DeleteMapping("{idHistorial}")
	public void eliminarHistorial(@PathVariable("idHistorial") int idHistorial) {
		HistorialUseCase.eliminarHistorial(idHistorial);
	}

}
