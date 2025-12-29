package com.cargosyabonos.domain;

import java.math.BigDecimal;
import java.sql.Date;

public class Paciente {

	private int idPaciente;
	private String nombre;
	private String direccion;
	private String telefono;
	private String ciudad;
	private String correoElectronico;
	private int idSociedad;
	private Date fechaCreacion;
	private String estatus;
	private Date fechaModificacion;
	private String sexo;
	private int edad;
	private String ocupacion;
	private String iniciales;
	private boolean conHistoriaClinica;
	private Date fechaUltimaCita;
	private BigDecimal pagoPendiente;
	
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
	public int getIdSociedad() {
		return idSociedad;
	}
	public void setIdSociedad(int idSociedad) {
		this.idSociedad = idSociedad;
	}
	public Date getFechaCreacion() {
		return fechaCreacion;
	}
	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	public String getSexo() {
		return sexo;
	}
	public void setSexo(String sexo) {
		this.sexo = sexo;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public String getOcupacion() {
		return ocupacion;
	}
	public void setOcupacion(String ocupacion) {
		this.ocupacion = ocupacion;
	}
	public String getIniciales() {
		return iniciales;
	}
	public void setIniciales(String iniciales) {
		this.iniciales = iniciales;
	}
	public Date getFechaUltimaCita() {
		return fechaUltimaCita;
	}
	public void setFechaUltimaCita(Date fechaUltimaCita) {
		this.fechaUltimaCita = fechaUltimaCita;
	}
	public BigDecimal getPagoPendiente() {
		return pagoPendiente;
	}
	public void setPagoPendiente(BigDecimal pagoPendiente) {
		this.pagoPendiente = pagoPendiente;
	}
	public boolean isConHistoriaClinica() {
		return conHistoriaClinica;
	}
	public void setConHistoriaClinica(boolean conHistoriaClinica) {
		this.conHistoriaClinica = conHistoriaClinica;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public Date getFechaModificacion() {
		return fechaModificacion;
	}
	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}
	
	
}
