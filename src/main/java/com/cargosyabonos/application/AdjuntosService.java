package com.cargosyabonos.application;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cargosyabonos.UtilidadesAdapter;
import com.cargosyabonos.application.port.in.AdjuntosUseCase;
import com.cargosyabonos.application.port.out.AdjuntoPort;
import com.cargosyabonos.application.port.out.ArchivosPort;
import com.cargosyabonos.application.port.out.HistorialPort;
import com.cargosyabonos.domain.AdjuntoEntity;
import com.cargosyabonos.domain.HistorialEntity;

@Service
public class AdjuntosService implements AdjuntosUseCase {

	@Value("${ruta.servidor}")
	private String rutaServidor;

	@Value("${ruta.servidor.qas}")
	private String rutaServidorQas;

	@Value("${ruta.servidor.pro}")
	private String rutaServidorPro;

	@Value("${ambiente}")
	private String ambiente;

	Logger log = LoggerFactory.getLogger(AdjuntosService.class);

	@Autowired
	private AdjuntoPort adjPort;

	@Autowired
	private ArchivosPort arcPort;

	@Autowired
	private HistorialPort histPort;

	@Override
	public List<AdjuntoEntity> obtenerAdjuntos() {
		List<AdjuntoEntity> al = adjPort.obtenerAdjuntos();
		return al;
	}

	@Override
	public List<AdjuntoEntity> buscarPorHistorial(int idHistorial) {

		String rutaServidorFinal = "";
		
		switch (ambiente) {
		case "qas":
			rutaServidorFinal = rutaServidorQas;
			break;
		case "pro":
			rutaServidorFinal = rutaServidorPro;
			break;
		case "test":
			rutaServidorFinal = rutaServidor;
			break;
		}
		
		List<AdjuntoEntity> al = adjPort.buscarPorIdHistorial(idHistorial);
		for (AdjuntoEntity a : al) {
			a.setRuta(rutaServidorFinal + a.getRuta());
		}
		return al;
	}

	@Override
	public void crearAdjunto(int idHistorial, MultipartFile archivo) {

		String tipoArchivo = archivo.getContentType().substring(archivo.getContentType().length() - 3,
				archivo.getContentType().length());
		String rutaArchivos = UtilidadesAdapter.generarRutaArchivo(idHistorial);
		String nombre = "/" + UUID.randomUUID() + "." + tipoArchivo;
		
		byte[] archivoB = null;

		try {
			archivoB = archivo.getBytes();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		System.out.println("rutaArchios:"+rutaArchivos);
		System.out.println("bytes:"+archivoB);
		System.out.println("nombre:"+nombre);
		
		arcPort.guardarArchivo(rutaArchivos, archivoB, nombre);
		HistorialEntity hist = histPort.buscarPorId(idHistorial);
		AdjuntoEntity a = new AdjuntoEntity();
		a.setHistorial(hist);
		a.setRuta(rutaArchivos + nombre);
		adjPort.crearAdjunto(a);
		
	}

	@Override
	public void actualizarAdjunto(AdjuntoEntity Adjunto) {
		adjPort.actualizarAdjunto(Adjunto);
	}

	@Override
	public void eliminarAdjunto(AdjuntoEntity Adjunto) {
		adjPort.eliminarAdjunto(Adjunto);
		//Eliminar de filesystem
		arcPort.eliminarArchivo(Adjunto.getRuta());
	}

}
