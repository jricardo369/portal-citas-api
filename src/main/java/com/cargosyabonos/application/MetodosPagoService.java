package com.cargosyabonos.application;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cargosyabonos.application.port.in.MetodosPagoUseCase;
import com.cargosyabonos.application.port.out.MetodosPagoPort;
import com.cargosyabonos.domain.MetodoPagoEntity;

@Service
public class MetodosPagoService implements MetodosPagoUseCase {

	Logger log = LoggerFactory.getLogger(MetodosPagoService.class);

	@Autowired
	private MetodosPagoPort mpPort;

	@Override
	public List<MetodoPagoEntity> obtenerMetodosPago() {
		return mpPort.findAll();
	}

	@Override
	public MetodoPagoEntity buscarPorId(int idMetodoPago) {
		return mpPort.buscarPorId(idMetodoPago);
	}

}
