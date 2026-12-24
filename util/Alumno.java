package libro.cap02.util;

public class Alumno implements Comparable<Alumno> {
	private String nombre;
	private int edad;
	private double notaPromedio;
	
	// constructor
	public Alumno(String nom, int e, double np) {
		this.nombre = nom;
		this.edad = e;
		this.notaPromedio = np;
	}
	
	// método heredado de la interface Comparable
	@Override
	public int compareTo(Alumno otroAlumno) {
		return this.edad - otroAlumno.edad;
	}
	
	@Override
	public String toString() {
		return nombre + ", " + edad + ", " + notaPromedio;
	}

	// getters, setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public double getNotaPromedio() {
		return notaPromedio;
	}

	public void setNotaPromedio(double notaPromedio) {
		this.notaPromedio = notaPromedio;
	}
	
	

}
