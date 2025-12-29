package com.cargosyabonos.application.port.in;

import com.cargosyabonos.domain.ConfiguracionEntity;
import com.cargosyabonos.domain.SociedadEntity;

public interface ConfiguracionesUseCase {
     
	public ConfiguracionEntity obtenerConfiguracion(SociedadEntity sociedad); 
	public void crearConf(ConfiguracionEntity conf);
	public void actualizarConf(ConfiguracionEntity conf);
	public void eliminarConf(ConfiguracionEntity conf);
	
}
