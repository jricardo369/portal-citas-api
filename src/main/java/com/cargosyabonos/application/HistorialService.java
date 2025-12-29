package com.cargosyabonos.application;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cargosyabonos.application.port.in.HistorialUseCase;
import com.cargosyabonos.application.port.out.AdjuntoPort;
import com.cargosyabonos.application.port.out.HistorialPort;
import com.cargosyabonos.application.port.out.PacientesPort;
import com.cargosyabonos.application.port.out.TipoHistorialPort;
import com.cargosyabonos.application.port.out.UsuariosPort;
import com.cargosyabonos.domain.AdjuntoEntity;
import com.cargosyabonos.domain.Historial;
import com.cargosyabonos.domain.HistorialEntity;
import com.cargosyabonos.domain.PacienteEntity;
import com.cargosyabonos.domain.UsuarioEntity;

@Service
public class HistorialService implements HistorialUseCase {

	Logger log = LoggerFactory.getLogger(HistorialService.class);

	@Autowired
	private HistorialPort historialPort;

	@Autowired
	private PacientesPort pctPort;

	@Autowired
	private UsuariosPort usPort;

	@Autowired
	private TipoHistorialPort tipoHisPort;

	@Autowired
	private AdjuntoPort adjPort;

	@Override
	public List<HistorialEntity> obtenerHistoriales() {
		return historialPort.obtenerHistoriales();
	}

	@Override
	public List<HistorialEntity> obtenerHistorialsPorFecha(Date fecha) {
		return historialPort.obtenerHistorialesPorFecha(fecha);
	}

	@Override
	public List<HistorialEntity> obtenerHistorialesPorFechaYPaciente(Date fechai, Date fechaf, int idPaciente) {
		return historialPort.obtenerHistorialesPorFechaYPaciente(fechai, fechaf, idPaciente);
	}

	@Override
	public List<HistorialEntity> obtenerHistorialesPorFechaYPacientePorSociedad(Date fechai, Date fechaf,
			int idPaciente, int idSociedad) {
		return historialPort.obtenerHistorialesPorFechaYPacientePorSociedad(fechai, fechaf, idPaciente, idSociedad);
	}

	@Override
	public HistorialEntity crearHistorial(Historial Historial) {
		return historialPort.crearHistorial(convertirAHistorialEntity(Historial));
	}

	@Override
	public void actualizarHistorial(Historial Historial) {
		historialPort.actualizarHistorial(convertirAHistorialEntity(Historial));
	}

	@Override
	public void eliminarHistorial(int idHistorial) {
		HistorialEntity h = historialPort.buscarPorId(idHistorial);
		historialPort.eliminarHistorial(h);
		// Eliminar de filesystem adjuntos
		List<AdjuntoEntity> listAdjs = new ArrayList<>();
		for (AdjuntoEntity adjuntoEntity : listAdjs) {
			adjPort.eliminarAdjunto(adjuntoEntity);
		}
	} 

	@Override
	public HistorialEntity buscarPorId(int idHistorial) {
		return historialPort.buscarPorId(idHistorial);
	}

	private HistorialEntity convertirAHistorialEntity(Historial Historial) {
		HistorialEntity ce = new HistorialEntity();
		ce.setDescripcion(Historial.getDescripcion());
		ce.setFecha(Historial.getFecha());
		ce.setTipo(tipoHisPort.obtenerTipoHistorial(Historial.getTipo()));
		PacienteEntity p = pctPort.buscarPorId(Historial.getIdPaciente());
		ce.setPaciente(p);
		UsuarioEntity u = usPort.buscarPorId(Historial.getIdUsuario());
		ce.setUsuario(u);
		ce.setIdHistorial(Historial.getIdHistorial());
		return ce;
	}

	@Override
	public List<HistorialEntity> obtenerHistorialesPorPaciente(int idPaciente) {
		return historialPort.obtenerHistorialesPorPaciente(idPaciente);
	}

}
