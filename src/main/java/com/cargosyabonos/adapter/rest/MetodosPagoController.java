package com.cargosyabonos.adapter.rest;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cargosyabonos.application.port.in.MetodosPagoUseCase;
import com.cargosyabonos.domain.MetodoPagoEntity;

@RequestMapping("/metodos-pago")
@RestController
public class MetodosPagoController {

	Logger log = LoggerFactory.getLogger(MetodosPagoController.class);

	@Autowired
	MetodosPagoUseCase metPagoUseCase;

	@GetMapping
	public List<MetodoPagoEntity> obtenerTipoMovimientos() {
		return metPagoUseCase.obtenerMetodosPago();
	}

}
