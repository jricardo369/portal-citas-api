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
import org.springframework.web.bind.annotation.RestController;

import com.cargosyabonos.application.port.in.CitasUseCase;
import com.cargosyabonos.domain.Cita;
import com.cargosyabonos.domain.CitaEntity;

@RequestMapping("/citas")
@RestController
public class CitasController {

	Logger log = LoggerFactory.getLogger(CitasController.class);

	@Autowired
	CitasUseCase citaUseCase;

	@GetMapping
	public List<CitaEntity> obtenerCitas() {
		return citaUseCase.obtenerCitas();
	}
	
	@GetMapping("por-sociedad/{idSociedad}")
	public List<CitaEntity> obtenerCitasDeSociedad(@PathVariable("idSociedad") int idSociedad) {
		return citaUseCase.obtenerCitasDeSociedad(idSociedad);
	}
	
	@GetMapping("{idCita}")
	public CitaEntity obtenerCitasDeFecha(@PathVariable("idCita") int idCita) {
		System.out.println("idCita:"+idCita);
		return citaUseCase.buscarPorId(idCita);
	}
	
	@GetMapping("citas-por-semana/{fecha}")
	public List<CitaEntity> obtenerCitasPorSemana(@PathVariable("fecha") Date fecha) {
		System.out.println("fecha:"+fecha);
		return citaUseCase.obtenerCitasSemana(fecha);
	}
	
	@GetMapping("citas-por-semana/por-sociedad/{fecha}/{idSociedad}")
	public List<CitaEntity> obtenerCitasPorSemanaDeSociedad(@PathVariable("fecha") Date fecha,@PathVariable("idSociedad") int idSociedad) {
		System.out.println("fecha:"+fecha);
		return citaUseCase.obtenerCitasSemanaDeSociedad(fecha, idSociedad);
	}
	
	@GetMapping("numero")
	public int obtenerNumeroDeCitasDeDiaActual() {
		return citaUseCase.numeroDeCitasDelDía();
	}

	@PostMapping
	public void crearCita(@RequestBody Cita Cita) {
		citaUseCase.crearCita(Cita);
	}
	
	@PutMapping
	public void actualizarCita(@RequestBody Cita Cita){
		citaUseCase.actualizarCita(Cita);
	}
	
	@DeleteMapping("{idCita}")
	public void eliminarCita(@PathVariable("idCita") int idCita)  {
		citaUseCase.eliminarCita(idCita);
	}

}
