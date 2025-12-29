package com.cargosyabonos.application.port.in;

import java.util.List;

import com.cargosyabonos.domain.MetodoPagoEntity;

public interface MetodosPagoUseCase {

	public List<MetodoPagoEntity> obtenerMetodosPago(); 
	public MetodoPagoEntity buscarPorId(int idTipoMovimiento); 
	
}
