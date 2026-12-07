package libro.cap02.util;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Fecha {
	private int dia;
	private int mes;
	private int anio;
	
	// constructores
	public Fecha() {}
	
	public Fecha(int d, int m, int a) {
		dia = d;
		mes = m;
		anio = a;
	}
	
	// métodos
	public Fecha(String s) {
		int pos1 = s.indexOf('/');
		int pos2 = s.lastIndexOf('/');
		
		String sDia = s.substring(0, pos1);
		dia = Integer.parseInt(sDia);
		
		String sMes = s.substring(pos1 + 1, pos2);
		mes = Integer.parseInt(sMes);
		
		String sAnio = s.substring(pos2 + 1);
		anio = Integer.parseInt(sAnio);
	}
	
	public void addDias(int n) {
		GregorianCalendar gc = new GregorianCalendar();
		gc.set(Calendar.YEAR, anio);
		gc.set(Calendar.MONTH, mes - 1);
		gc.set(Calendar.DAY_OF_MONTH, dia);
		
		gc.add(Calendar.DAY_OF_MONTH, n);
		
		anio = gc.get(Calendar.YEAR);
		mes = gc.get(Calendar.MONTH);
		dia = gc.get(Calendar.DAY_OF_MONTH);
	}
	
	/*private int toDias() {
		return anio * 360 + (mes - 1) * 30 + dia;
	}
	
	private void toFecha(int dias) {
		anio = dias/360;
		int resto = dias%360;
		mes = (resto/30) + 1;
		dia = resto%30;
	}*/
	
	// getters y setters
	public int getDia() {
		return dia;
	}
	
	public void setDia(int dia) {
		this.dia = dia;
	}
	
	public int getMes() {
		return mes;
	}
	
	public void setMes(int mes) {
		this.mes = mes;
	}
	
	public int getAnio() {
		return anio;
	}
	
	public void setAnio(int anio) {
		this.anio = anio;
	}
	
	// sobreescritura de métodos	
	@Override
	public String toString() {
		return dia + "/" + mes + "/" + anio;
	}
	
	@Override
	public boolean equals(Object o) {
		Fecha otraFecha = (Fecha)o;
		
		return (dia == otraFecha.dia)
				&& (mes == otraFecha.mes)
				&& (anio == otraFecha.anio);
	}


}
