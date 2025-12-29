package com.cargosyabonos.application.port.in;

import java.util.List;

import com.cargosyabonos.domain.MembresiaSociedad;
import com.cargosyabonos.domain.MembresiaSociedadEntity;

public interface MembresiasSociedadUseCase {
	
	public List<MembresiaSociedad> obtenerMembresiasSociedades();
	public List<MembresiaSociedad> obtenerMembresiasSociedadesDe(int idSociedad);
	public void crearMembresiaSociedad(MembresiaSociedadEntity membresiaSociedad);
	public void actualizarMembresiaSociedad(MembresiaSociedadEntity membresiaSociedad);
	public void eliminarMembresiaSociedad(MembresiaSociedadEntity membresiaSociedad);

}
