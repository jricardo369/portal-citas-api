package com.cargosyabonos.application.port.in;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.cargosyabonos.domain.AdjuntoEntity;

public interface AdjuntosUseCase {

	public List<AdjuntoEntity> obtenerAdjuntos(); 
	public List<AdjuntoEntity> buscarPorHistorial(int idHistorial);
	public void crearAdjunto(int idHistorial, MultipartFile archivo);
	public void actualizarAdjunto(AdjuntoEntity Adjunto);
	public void eliminarAdjunto(AdjuntoEntity Adjunto);
	
}
