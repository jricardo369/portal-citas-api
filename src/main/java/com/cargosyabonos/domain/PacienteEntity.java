package com.cargosyabonos.domain;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "paciente")
public class PacienteEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_paciente")
	private int idPaciente;

	@Column(name = "nombre", length = 8)
	private String nombre;

	@Column(name = "direccion", length = 8)
	private String direccion;

	@Column(name = "telefono", length = 8)
	private String telefono;

	@Column(name = "ciudad", length = 8)
	private String ciudad;

	@Column(name = "correo_electronico", length = 8)
	private String correoElectronico;
	
	@Column(name = "ocupacion", length = 45)
	private String ocupacion;

	@Column(name = "fecha_creacion", columnDefinition = "TIMESTAMP")
	@Temporal(TemporalType.TIMESTAMP)
	@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
	private Date fechaCreacion;

	@JoinColumn(name = "id_sociedad", nullable = false)
	@ManyToOne(fetch = FetchType.EAGER)
	private SociedadEntity sociedad;
	
	@Column(name = "estatus", length = 11)
	private int estatus;
	
	@Column(name = "edad", length = 11)
	private int edad;
	
	@Column(name = "fecha_modificacion", columnDefinition = "TIMESTAMP")
	@Temporal(TemporalType.TIMESTAMP)
	@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
	private Date fechaModificacion;
	
	
	@Column(name = "sexo", length = 1)
	private String sexo;
	
	@Column(name = "iniciales", length = 10)
	private String iniciales;
	
	@Column(name = "con_historia_clinica")
	private boolean conHistoriaClinica;

	public int getIdPaciente() {
		return idPaciente;
	}

	public void setIdPaciente(int idPaciente) {
		this.idPaciente = idPaciente;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getCorreoElectronico() {
		return correoElectronico;
	}

	public void setCorreoElectronico(String correoElectronico) {
		this.correoElectronico = correoElectronico;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public SociedadEntity getSociedad() {
		return sociedad;
	}

	public void setSociedad(SociedadEntity sociedad) {
		this.sociedad = sociedad;
	}

	public int getEstatus() {
		return estatus;
	}

	public void setEstatus(int estatus) {
		this.estatus = estatus;
	}

	public Date getFechaModificacion() {
		return fechaModificacion;
	}

	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public String getOcupacion() {
		return ocupacion;
	}

	public void setOcupacion(String ocupacion) {
		this.ocupacion = ocupacion;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public boolean isConHistoriaClinica() {
		return conHistoriaClinica;
	}

	public void setConHistoriaClinica(boolean conHistoriaClinica) {
		this.conHistoriaClinica = conHistoriaClinica;
	}

	public String getIniciales() {
		return iniciales;
	}

	public void setIniciales(String iniciales) {
		this.iniciales = iniciales;
	}
	
	
	
}
