package com.cargosyabonos;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Properties;
import java.util.StringTokenizer;

import org.springframework.security.crypto.codec.Hex;

import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;

public class UtilidadesAdapter {

	public static String currencyFormat(BigDecimal n) {
		NumberFormat.getInstance(new Locale("es", "MX"));
	    return NumberFormat.getCurrencyInstance().format(n);
	}
	
	public static String formatearFecha(Date fecha) {

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd", new Locale("es", "MX"));
		String strFecha = "";
		if (fecha != null) {
			strFecha = formatter.format(fecha);
		} else {
			return strFecha;
		}
		return strFecha;
	}

	public static String formatearFechaConHora(Date fecha) {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", new Locale("es", "MX"));
		String strFecha = formatter.format(fecha);
		return strFecha;
	}

	public static String formatearHora(Date fecha) {
		SimpleDateFormat formatter = new SimpleDateFormat("HH:mm", new Locale("es", "MX"));
		String strFecha = formatter.format(fecha);
		return strFecha;
	}

	public static String horaActual(Date fecha) {
		SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss z");
		String strFecha = formatter.format(fecha);
		return strFecha;
	}

	public static Date cadenaAFecha(String fecha) throws ParseException {
		Date date = new SimpleDateFormat("yyyy-MM-dd").parse(fecha);
		return date;
	}

	public static String formatNumber(Object number) {
		Locale currentLocale = Locale.getDefault();
		NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(currentLocale);
		return currencyFormatter.format(number);
	}

	public static String tomarAnioActual() {
		return String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
	}

	public static String tomarFechaYHora() {
		DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
		Date date = new Date();
		System.out.print(dateFormat.format(date));
		return dateFormat.format(date);
	}

	public static Properties readPropertiesFile(String fileName) throws IOException {
		File f = new File(fileName);
		FileInputStream fis = null;
		Properties prop = null;

		try {
			fis = new FileInputStream(f);
			prop = new Properties();
			prop.load(fis);
		} catch (FileNotFoundException fnfe) {
			fnfe.printStackTrace();
		} catch (IOException ioe) {
			ioe.printStackTrace();
		} finally {
			fis.close();
		}

		return prop;
	}

	public static Date sumarDiasAFecha(Date fecha, int dias) {
		if (dias == 0)
			return fecha;
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(fecha);
		calendar.add(Calendar.DAY_OF_YEAR, dias);
		return calendar.getTime();
	}

	public static String sha256(String usuario, String cont) {
		String contranenia = usuario + cont;
		MessageDigest digest;
		String sha256hex = "";
		try {
			digest = MessageDigest.getInstance("SHA-256");
			byte[] hash = digest.digest(contranenia.getBytes(StandardCharsets.UTF_8));
			sha256hex = new String(Hex.encode(hash));
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		}

		return sha256hex;
	}

	public static String isJSONValid(String json) {

		try {

			JsonParser parser = new JsonParser();
			if (!parser.parse(json).isJsonObject())
				return "No es un fromato JSON correcto";

		} catch (JsonSyntaxException jse) {
			return jse.getMessage();
		}

		return "";
	}

	public static String generarRutaArchivo(int idHistorial) {
		return "/" + Calendar.getInstance().get(Calendar.YEAR) + "/" + idHistorial;
	}

	public static String fechaEnLetra(Date d) {
		String fecha = UtilidadesAdapter.formatearFecha(d);
		System.out.println("Fecha:" + fecha);
		String salida = "";
		String mesLetra = "";
		int mes = 0;
		int diaFecha = 0;
		String dia = "";
		int anio = 0;

		try {
			String pattern = "YYYY-MM-dd";
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, new Locale("es", "MX"));
			Calendar c = Calendar.getInstance();
			c.setTime(simpleDateFormat.parse(fecha));

			mes = Integer.valueOf(fecha.substring(5, 7));
			diaFecha = c.get(Calendar.DAY_OF_WEEK);
			dia = fecha.substring(8, 10);
			anio = Integer.valueOf(fecha.substring(0, 4));

			System.out.println("Día fecha:" + diaFecha);
			System.out.println("Día:" + dia);
			System.out.println("Mes:" + mes);
			System.out.println("Anio:" + anio);

			if (diaFecha == 2) {
				salida = "Lunes";
			}
			if (diaFecha == 3) {
				salida = "Martes";
			}
			if (diaFecha == 4) {
				salida = "Miercoles";
			}
			if (diaFecha == 5) {
				salida = "Jueves";
			}
			if (diaFecha == 6) {
				salida = "Viernes";
			}
			if (diaFecha == 7) {
				salida = "Sabado";
			}
			if (diaFecha == 1) {
				salida = "Domingo";
			}

			switch (mes) {
			case 1:
				mesLetra = "Enero";
				break;
			case 2:
				mesLetra = "Febrero";
				break;
			case 3:
				mesLetra = "Marzo";
				break;
			case 4:
				mesLetra = "Abril";
				break;
			case 5:
				mesLetra = "Mayo";
				break;
			case 6:
				mesLetra = "Junio";
				break;
			case 7:
				mesLetra = "Julio";
				break;
			case 8:
				mesLetra = "Agosto";
				break;
			case 9:
				mesLetra = "Septiembre";
				break;
			case 10:
				mesLetra = "Octubre";
				break;
			case 11:
				mesLetra = "Noviembre";
				break;
			case 12:
				mesLetra = "Diciembre";
				break;
			default:
				break;
			}

		} catch (ParseException e) {
			e.printStackTrace();
		}

		return salida + " " + dia + " de " + mesLetra + " del " + anio;
	}
	
	public static String inicialesNombre(String nombre){
		String sTexto = nombre;
		String sPalabra = "";
		String salida = "";
		StringBuilder sb = new StringBuilder();
		
		StringTokenizer stPalabras = new StringTokenizer(sTexto);
		while (stPalabras.hasMoreTokens()) {
			  sPalabra = stPalabras.nextToken();
			  //System.out.println(sPalabra.substring(0,1));
			  sb.append(sPalabra.substring(0,1));
			}
		if(sb.length() > 2){
			salida =  sb.toString().substring(0,2).toUpperCase();
		}else{
			salida = sb.toString().toUpperCase();
		}
		//System.out.println("Salida:"+salida);
		return salida;
	}

	public static void main(String args[]) {

		System.out.println("");
	}

}
