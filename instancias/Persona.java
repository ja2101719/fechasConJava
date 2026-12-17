package libro.cap02.instancias;

import libro.cap02.util.*;

public class Persona {
	private String nombre;
	private String dni;
	private Fecha fechaNacimiento;
	private int cont = 0;
	
	// constructor
	public Persona(String nombre, String dni, Fecha fecNac) {
		this.nombre = nombre;
		this.dni = dni;
		this.fechaNacimiento = fecNac;
	}
	
	// métodos
	public String toString() {
		cont++;
		String ret = "";
		ret += nombre + ", ";
		ret += "DNI: " + dni + " ";
		ret += "nacido el: " + fechaNacimiento + " ";
		ret += "(" + cont + ")";
		
		return ret;
	}

	// getters, setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public Fecha getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(Fecha fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public int getCont() {
		return cont;
	}

	public void setCont(int cont) {
		this.cont = cont;
	}	

}
