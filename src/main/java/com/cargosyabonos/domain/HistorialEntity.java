package com.cargosyabonos.domain;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "historial")
public class HistorialEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int idHistorial;

	@Column(name = "descripcion", length = 200)
	private String descripcion;

	@Column(name = "fecha", columnDefinition = "TIMESTAMP")
	@Temporal(TemporalType.TIMESTAMP)
	@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
	private Date fecha;

	@JoinColumn(name = "id_paciente", nullable = false)
	@ManyToOne(fetch = FetchType.EAGER)
	private PacienteEntity paciente;
	
	@JoinColumn(name = "id_usuario", nullable = false)
	@ManyToOne(fetch = FetchType.EAGER)
	private UsuarioEntity usuario;
	

	@OneToMany(mappedBy = "historial", cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    private List<AdjuntoEntity> adjuntos;
	
	@JoinColumn(name = "tipo", nullable = false)
	@ManyToOne(fetch = FetchType.EAGER)
	private TipoHistorialEntity tipo;

	public int getIdHistorial() {
		return idHistorial;
	}

	public void setIdHistorial(int idHistorial) {
		this.idHistorial = idHistorial;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public PacienteEntity getPaciente() {
		return paciente;
	}

	public void setPaciente(PacienteEntity paciente) {
		this.paciente = paciente;
	}
	
	public UsuarioEntity getUsuario() {
		return usuario;
	}

	public void setUsuario(UsuarioEntity usuario) {
		this.usuario = usuario;
	}

	public List<AdjuntoEntity> getAdjuntos() {
		return adjuntos;
	}

	public void setAdjuntos(List<AdjuntoEntity> adjuntos) {
		this.adjuntos = adjuntos;
	}

	public TipoHistorialEntity getTipo() {
		return tipo;
	}

	public void setTipo(TipoHistorialEntity tipo) {
		this.tipo = tipo;
	}
	
	
	
}
