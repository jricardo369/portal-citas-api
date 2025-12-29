package com.cargosyabonos.application;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cargosyabonos.application.port.in.HistoriaClinicaUseCase;
import com.cargosyabonos.application.port.out.HistoriaClinicaPort;
import com.cargosyabonos.application.port.out.PacientesPort;
import com.cargosyabonos.domain.HistoriaClinicaEntity;
import com.cargosyabonos.domain.PacienteEntity;

@Service
public class HistoriaClinicaService implements HistoriaClinicaUseCase {

	Logger log = LoggerFactory.getLogger(HistoriaClinicaService.class);

	@Autowired
	private HistoriaClinicaPort historiaClinicaPort;
	
	@Autowired
	private PacientesPort pctPort;

	@Override
	public List<HistoriaClinicaEntity> obtenerHistorialesClinica() {
		return historiaClinicaPort.obtenerHistorialesClinica();
	}

	@Override
	public HistoriaClinicaEntity buscarPorId(int idHistorial) {
		return historiaClinicaPort.buscarPorId(idHistorial);
	}

	@Override
	public HistoriaClinicaEntity crearHistoriaClinica(HistoriaClinicaEntity HistoriaClinica) {
		PacienteEntity p = pctPort.buscarPorId(HistoriaClinica.getIdPaciente());
		p.setConHistoriaClinica(true);
		pctPort.actualizarPaciente(p);
		return historiaClinicaPort.crearHistoriaClinica(HistoriaClinica);
	}

	@Override
	public void actualizarHistoriaClinica(HistoriaClinicaEntity HistoriaClinica) {
		historiaClinicaPort.actualizarHistoriaClinica(HistoriaClinica);
	}

	@Override
	public void eliminarHistoriaClinica(int idHistoriaClinica) {
		HistoriaClinicaEntity hc = historiaClinicaPort.buscarPorId(idHistoriaClinica);
		historiaClinicaPort.eliminarHistoriaClinica(hc);
	}

	@Override
	public HistoriaClinicaEntity buscarPorPaciente(int idPaciente) {
		return historiaClinicaPort.buscarPorPaciente(idPaciente);
	}

	

}
