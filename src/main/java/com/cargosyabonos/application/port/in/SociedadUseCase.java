package com.cargosyabonos.application.port.in;

import java.util.List;

import com.cargosyabonos.domain.SociedadEntity;

public interface SociedadUseCase {
	
	public List<SociedadEntity> obtenerSociedades(); 
	public List<SociedadEntity> buscarSociedadesPorId(int idSociedad);
	public void crearSociedad(SociedadEntity sociedad);
	public void actualizarSociedad(SociedadEntity sociedad);
	public void eliminarSociedad(SociedadEntity sociedad);


}
