package com.cargosyabonos.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "historia_clinica")
public class HistoriaClinicaEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_historia_clinica")
	private int idHistoriaClinica;

	@Column(name = "id_paciente")
	private int idPaciente;

	@Column(name = "ha_sido_hospitalizado", length = 1)
	private boolean haSidoHospitalizado;

	@Column(name = "tratamiento_medico", length = 1)
	private boolean tratamientoMedico;

	@Column(name = "tratamiento_medico_esp", length = 45)
	private String tratamientoMedicoEsp;

	@Column(name = "tomando_medicamento", length = 1)
	private boolean tomandoMedicamento;

	@Column(name = "tomando_medicamento_esp", length = 45)
	private String tomandoMedicamentoEsp;

	@Column(name = "alergico", length = 1)
	private boolean alergico;

	@Column(name = "alergico_esp", length = 45)
	private String alergicoEsp;

	@Column(name = "hemorragias_trat_especial", length = 1)
	private boolean hemorragiasTratEspecial;

	@Column(name = "compl_anestecia_local", length = 1)
	private boolean complAnesteciaLocal;

	@Column(name = "sangra_excesivamente", length = 1)
	private boolean sangraExcesivamente;

	@Column(name = "prob_presion_arterial", length = 1)
	private boolean probPresionArterial;

	@Column(name = "prob_presion_arterial_esp", length = 45)
	private String probPresionArterialEsp;

	@Column(name = "recibido_transfusion_sanguinea", length = 1)
	private boolean recibidoTransfusionSanguinea;

	@Column(name = "embarazada", length = 1)
	private boolean embarazada;

	@Column(name = "tomando_pastillas_anticonceptivas", length = 1)
	private boolean tomandoPastillasAnticonceptivas;

	@Column(name = "padece_enfermedades", length = 250)
	private String padeceEnfermedades;

	@Column(name = "fecha_ultima_visita", length = 20)
	private String fechaUltimaVisita;

	@Column(name = "dias_al_dia_cepillado", length = 20)
	private String diasAlDiaCepillado;

	@Column(name = "utiliza_hilo_dental", length = 1)
	private boolean utilizaHiloDental;

	@Column(name = "accesorio_extra_higiene", length = 1)
	private boolean accesorioExtraHigiene;

	@Column(name = "tratamiento_dental", length = 1)
	private boolean tratamientoDental;

	@Column(name = "limitacion_abrir_boca", length = 1)
	private boolean limitacionAbrirBoca;

	@Column(name = "fuma", length = 1)
	private boolean fuma;

	@Column(name = "muerde_unas", length = 1)
	private boolean muerdeUnas;

	@Column(name = "aprieta_dientes", length = 1)
	private boolean aprietaDientes;

	@Column(name = "respira_por_la_boca", length = 1)
	private boolean respiraPorLaBoca;

	@Column(name = "sangra_encias", length = 1)
	private boolean sangraEncias;
	
	@Column(name = "observaciones", length = 200)
	private String observaciones;

	public int getIdHistoriaClinica() {
		return idHistoriaClinica;
	}

	public void setIdHistoriaClinica(int idHistoriaClinica) {
		this.idHistoriaClinica = idHistoriaClinica;
	}

	public int getIdPaciente() {
		return idPaciente;
	}

	public void setIdPaciente(int idPaciente) {
		this.idPaciente = idPaciente;
	}

	public boolean getHaSidoHospitalizado() {
		return haSidoHospitalizado;
	}

	public void setHaSidoHospitalizado(boolean haSidoHospitalizado) {
		this.haSidoHospitalizado = haSidoHospitalizado;
	}

	public boolean getTratamientoMedico() {
		return tratamientoMedico;
	}

	public void setTratamientoMedico(boolean tratamientoMedico) {
		this.tratamientoMedico = tratamientoMedico;
	}

	public String getTratamientoMedicoEsp() {
		return tratamientoMedicoEsp;
	}

	public void setTratamientoMedicoEsp(String tratamientoMedicoEsp) {
		this.tratamientoMedicoEsp = tratamientoMedicoEsp;
	}

	public boolean getTomandoMedicamento() {
		return tomandoMedicamento;
	}

	public void setTomandoMedicamento(boolean tomandoMedicamento) {
		this.tomandoMedicamento = tomandoMedicamento;
	}

	public String getTomandoMedicamentoEsp() {
		return tomandoMedicamentoEsp;
	}

	public void setTomandoMedicamentoEsp(String tomandoMedicamentoEsp) {
		this.tomandoMedicamentoEsp = tomandoMedicamentoEsp;
	}

	public boolean getAlergico() {
		return alergico;
	}

	public void setAlergico(boolean alergico) {
		this.alergico = alergico;
	}

	public String getAlergicoEsp() {
		return alergicoEsp;
	}

	public void setAlergicoEsp(String alergicoEsp) {
		this.alergicoEsp = alergicoEsp;
	}

	public boolean isHemorragiasTratEspecial() {
		return hemorragiasTratEspecial;
	}

	public void setHemorragiasTratEspecial(boolean hemorragiasTratEspecial) {
		this.hemorragiasTratEspecial = hemorragiasTratEspecial;
	}

	public boolean isComplAnesteciaLocal() {
		return complAnesteciaLocal;
	}

	public void setComplAnesteciaLocal(boolean complAnesteciaLocal) {
		this.complAnesteciaLocal = complAnesteciaLocal;
	}

	public boolean getSangraExcesivamente() {
		return sangraExcesivamente;
	}

	public void setSangraExcesivamente(boolean sangraExcesivamente) {
		this.sangraExcesivamente = sangraExcesivamente;
	}

	public boolean getProbPresionArterial() {
		return probPresionArterial;
	}

	public void setProbPresionArterial(boolean probPresionArterial) {
		this.probPresionArterial = probPresionArterial;
	}

	public String getProbPresionArterialEsp() {
		return probPresionArterialEsp;
	}

	public void setProbPresionArterialEsp(String probPresionArterialEsp) {
		this.probPresionArterialEsp = probPresionArterialEsp;
	}

	public boolean getRecibidoTransfusionSanguinea() {
		return recibidoTransfusionSanguinea;
	}

	public void setRecibidoTransfusionSanguinea(boolean recibidoTransfusionSanguinea) {
		this.recibidoTransfusionSanguinea = recibidoTransfusionSanguinea;
	}

	public boolean getEmbarazada() {
		return embarazada;
	}

	public void setEmbarazada(boolean embarazada) {
		this.embarazada = embarazada;
	}

	public boolean gettomandoPastillasAnticonceptivas() {
		return tomandoPastillasAnticonceptivas;
	}

	public void setTomandoPastillasAnticonceptivas(boolean tomandoPastillasAnticonceptivas) {
		this.tomandoPastillasAnticonceptivas = tomandoPastillasAnticonceptivas;
	}

	public String getPadeceEnfermedades() {
		return padeceEnfermedades;
	}

	public void setPadeceEnfermedades(String padeceEnfermedades) {
		this.padeceEnfermedades = padeceEnfermedades;
	}

	public String getFechaUltimaVisita() {
		return fechaUltimaVisita;
	}

	public void setFechaUltimaVisita(String fechaUltimaVisita) {
		this.fechaUltimaVisita = fechaUltimaVisita;
	}

	public String getDiasAlDiaCepillado() {
		return diasAlDiaCepillado;
	}

	public void setDiasAlDiaCepillado(String diasAlDiaCepillado) {
		this.diasAlDiaCepillado = diasAlDiaCepillado;
	}

	public boolean getUtilizaHiloDental() {
		return utilizaHiloDental;
	}

	public void setUtilizaHiloDental(boolean utilizaHiloDental) {
		this.utilizaHiloDental = utilizaHiloDental;
	}

	public boolean getAccesorioExtraHigiene() {
		return accesorioExtraHigiene;
	}

	public void setAccesorio_extra_higiene(boolean accesorioExtraHigiene) {
		this.accesorioExtraHigiene = accesorioExtraHigiene;
	}

	public boolean getTratamientoDental() {
		return tratamientoDental;
	}

	public void setTratamientoDental(boolean tratamientoDental) {
		this.tratamientoDental = tratamientoDental;
	}

	public boolean getLimitacionAbrirBoca() {
		return limitacionAbrirBoca;
	}

	public void setLimitacionAbrirBoca(boolean limitacionAbrirBoca) {
		this.limitacionAbrirBoca = limitacionAbrirBoca;
	}

	public boolean getFuma() {
		return fuma;
	}

	public void setFuma(boolean fuma) {
		this.fuma = fuma;
	}

	public boolean getMuerdeUnas() {
		return muerdeUnas;
	}

	public void setMuerde_unas(boolean muerdeUnas) {
		this.muerdeUnas = muerdeUnas;
	}

	public boolean getAprietaDientes() {
		return aprietaDientes;
	}

	public void setAprietaDientes(boolean aprietaDientes) {
		this.aprietaDientes = aprietaDientes;
	}

	public boolean getRespiraPorLaBoca() {
		return respiraPorLaBoca;
	}

	public void setRespiraPorLaBoca(boolean respiraPorLaBoca) {
		this.respiraPorLaBoca = respiraPorLaBoca;
	}

	public boolean getSangraEncias() {
		return sangraEncias;
	}

	public void setSangra_encias(boolean sangraEncias) {
		this.sangraEncias = sangraEncias;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

}
