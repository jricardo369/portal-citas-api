package com.cargosyabonos.application.port.in;

import java.util.List;

import com.cargosyabonos.domain.TipoHistorialEntity;

public interface TipoHistorialUseCase {

	public List<TipoHistorialEntity> obtenerTiposHistorials(); 
	public TipoHistorialEntity obtenerHistorial(int idTipo);
	public void crearTipoHistorial(TipoHistorialEntity mov);
	public void actualizarTipoHistorial(TipoHistorialEntity mov);
	public void eliminarTipoHistorial(TipoHistorialEntity mov);
	
}
