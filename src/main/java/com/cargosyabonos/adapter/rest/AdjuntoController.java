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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.cargosyabonos.application.port.in.AdjuntosUseCase;
import com.cargosyabonos.domain.AdjuntoEntity;

@RequestMapping("/adjuntos")
@RestController
public class AdjuntoController {

	Logger log = LoggerFactory.getLogger(AdjuntoController.class);

	@Autowired
	AdjuntosUseCase AdjuntoUseCase;

	@GetMapping
	public List<AdjuntoEntity> obtenerAdjuntos() {
		return AdjuntoUseCase.obtenerAdjuntos();
	}
	
	@GetMapping("historial/{idHistorial}")
	public List<AdjuntoEntity> obtenerAdjuntosDeFecha(@PathVariable("idHistorial") int idHistorial) {
		return AdjuntoUseCase.buscarPorHistorial(idHistorial);
	}

	@PostMapping("historial/{idHistorial}/adjunto")
	public void crearAdjunto(@PathVariable("idHistorial") int idHistorial,@RequestParam(value = "archivo", required = false) MultipartFile archivo) {
			AdjuntoUseCase.crearAdjunto(idHistorial,archivo);
	}
	
	@PutMapping
	public void actualizarAdjunto(@RequestBody AdjuntoEntity Adjunto) {
		AdjuntoUseCase.actualizarAdjunto(Adjunto);
	}
	
	@DeleteMapping
	public void eliminarAdjunto(@RequestBody AdjuntoEntity Adjunto) {
		AdjuntoUseCase.eliminarAdjunto(Adjunto);
	}

}
