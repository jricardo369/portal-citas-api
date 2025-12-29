package com.cargosyabonos.application.port.in;

import java.util.Date;

import com.cargosyabonos.domain.ReporteInicio;
import com.cargosyabonos.domain.ReporteMovimientos;

public interface ReportesUseCase {

	public ReporteInicio reporteInicio();
	public String ultimaCitaPaciente(int idPaciente);
	public ReporteMovimientos reporteMovDePaciente(int idPaciente,Date fechai, Date fechaf);
	public ReporteMovimientos reporteMovGeneral(int idSociedad);
	
}
