package com.cargosyabonos.application;

import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cargosyabonos.ApiException;
import com.cargosyabonos.UtilidadesAdapter;
import com.cargosyabonos.application.port.in.CitasUseCase;
import com.cargosyabonos.application.port.out.CitasPort;
import com.cargosyabonos.application.port.out.EnviarCorreoPort;
import com.cargosyabonos.application.port.out.PacientesPort;
import com.cargosyabonos.application.port.out.UsuariosPort;
import com.cargosyabonos.domain.Cita;
import com.cargosyabonos.domain.CitaEntity;
import com.cargosyabonos.domain.PacienteEntity;
import com.cargosyabonos.domain.UsuarioEntity;

@Service
public class CitasService implements CitasUseCase {

	Logger log = LoggerFactory.getLogger(CitasService.class);

	@Autowired
	private CitasPort citaPort;

	@Autowired
	private PacientesPort pctPort;

	@Autowired
	private UsuariosPort usPort;

	@Autowired
	private EnviarCorreoPort envCorrPort;

	@Override
	public List<CitaEntity> obtenerCitas() {
		return citaPort.obtenerCitas();
	}
	
	@Override
	public List<CitaEntity> obtenerCitasDeSociedad(int idSociedad) {
		return citaPort.obtenerCitasDeSociedad(idSociedad);
	}

	@Override
	public List<CitaEntity> obtenerCitasSemana(Date fecha) {
		return citaPort.obtenerCitasSemana(fecha);
	}
	
	@Override
	public List<CitaEntity> obtenerCitasSemanaDeSociedad(Date fecha,int idSociedad) {
		return citaPort.obtenerCitasSemanaDeSociedad(fecha,idSociedad);
	}

	@Override
	public void crearCita(Cita cita) {
		
		String correoPaciente = "";
		PacienteEntity p = pctPort.buscarPorId(cita.getIdPaciente());
		if (p == null) {
			throw new ApiException(409, "El paciente ingresado no existe");
		}
		citaPort.crearCita(convertirACitaEntity(cita));
		correoPaciente = p.getCorreoElectronico();
		if (p.getCorreoElectronico() != null) {
			Map<String, Object> params = new HashMap<>();
			params.put("${usuario}", correoPaciente);
			params.put("${sociedad}", p.getSociedad().getNombre());
			String descripcionCita = " " + UtilidadesAdapter.formatearFecha(cita.getFecha()) + " horario: "
					+ cita.getHora() + " " + cita.getTipo();
			params.put("${descripcion}", descripcionCita);
			log.info("paciente:" + p.getSociedad().getNombre());
			envCorrPort.enviarCorreoNuevaCita(correoPaciente, params, p.getSociedad());
		} else {
			System.out.println("Error no se tiene correo del paciente");
		}

	}

	@Override
	public void actualizarCita(Cita cita) {
		citaPort.actualizarCita(convertirACitaEntity(cita));
	}

	@Override
	public void eliminarCita(int idCita) {
		CitaEntity c = citaPort.buscarPorId(idCita);
		citaPort.eliminarCita(c);
	}

	@Override
	public CitaEntity buscarPorId(int idcita) {
		return citaPort.buscarPorId(idcita);
	}

	private CitaEntity convertirACitaEntity(Cita cita) {
		CitaEntity ce = new CitaEntity();
		ce.setComentario(cita.getComentario());
		ce.setFecha(cita.getFecha());
		ce.setHora(cita.getHora());
		ce.setTipo(cita.getTipo());
		PacienteEntity p = pctPort.buscarPorId(cita.getIdPaciente());
		ce.setPaciente(p);
		UsuarioEntity u = usPort.buscarPorId(cita.getIdUsuario());
		if (u == null) {
			throw new ApiException(409, "El usuario ingresado no existe");
		}
		ce.setUsuario(u);
		ce.setIdCita(cita.getIdCita());
		return ce;
	}

	@Override
	public int numeroDeCitasDelDía() {
		return citaPort.numeroDeCitasDelDía();
	}

}
