package com.cargosyabonos.domain;

import java.math.BigDecimal;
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
@Table(name = "movimiento")
public class MovimientoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_movimiento")
	private int idMovimiento;

	@Column(name = "fecha", columnDefinition = "TIMESTAMP")
	@Temporal(TemporalType.TIMESTAMP)
	@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
	private Date fecha;
	
	@Column(name = "monto")
	private BigDecimal monto;
	
	@Column(name = "descripcion")
	private String descripcion;

	@JoinColumn(name = "id_paciente", nullable = false)
	@ManyToOne(fetch = FetchType.EAGER)
	private PacienteEntity paciente;
	
	@JoinColumn(name = "id_tipo_movimiento", nullable = false)
	@ManyToOne(fetch = FetchType.EAGER)
	private TipoMovimientoEntity tipoMovimiento;

	@JoinColumn(name = "id_metodo_pago", nullable = false)
	@ManyToOne(fetch = FetchType.EAGER)
	private MetodoPagoEntity metodoPago;
	
	@Column(name = "folio")
	private String folio;
	
	
	public int getIdMovimiento() {
		return idMovimiento;
	}

	public void setIdMovimiento(int idMovimiento) {
		this.idMovimiento = idMovimiento;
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

	public TipoMovimientoEntity getTipoMovimiento() {
		return tipoMovimiento;
	}

	public void setTipoMovimiento(TipoMovimientoEntity tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
	}

	public BigDecimal getMonto() {
		return monto;
	}

	public void setMonto(BigDecimal monto) {
		this.monto = monto;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	public MetodoPagoEntity getMetodoPago() {
		return metodoPago;
	}

	public void setMetodoPago(MetodoPagoEntity metodoPago) {
		this.metodoPago = metodoPago;
	}

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

}
