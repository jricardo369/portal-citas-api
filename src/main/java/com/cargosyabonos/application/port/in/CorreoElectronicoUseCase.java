package com.cargosyabonos.application.port.in;

public interface CorreoElectronicoUseCase {

	public void enviarCorreoRecuperacion(String usuario);
	public void enviarCorreoMovimiento(int idCliente);
	public void enviarSaldoVencido(String usuario);
	
}
