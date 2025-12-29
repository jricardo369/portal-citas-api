package com.cargosyabonos.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Table(name = "adjunto")
public class AdjuntoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int idAdjunto;

	@Column(name = "ruta", length = 200)
	private String ruta;
	
	@ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_historial", nullable =  false)
	@JsonIgnore
    private HistorialEntity historial;

	public int getIdAdjunto() {
		return idAdjunto;
	}

	public void setIdAdjunto(int idAdjunto) {
		this.idAdjunto = idAdjunto;
	}

	public String getRuta() {
		return ruta;
	}

	public void setRuta(String ruta) {
		this.ruta = ruta;
	}

	public HistorialEntity getHistorial() {
		return historial;
	}

	public void setHistorial(HistorialEntity historial) {
		this.historial = historial;
	}
	
	

}
