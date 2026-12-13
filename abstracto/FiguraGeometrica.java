package libro.cap02.abstracto;

public abstract class FiguraGeometrica {
	private String nombre;
	
	// método abstracto
	public abstract double area();
	
	// método estático de cálculo promedio de las áreas
	public static double prom(FiguraGeometrica arr[]) {
		int sum = 0;
		
		for(int i = 0; i < arr.length; i++) {
			sum += arr[i].area();
		}
		
		return sum/arr.length;
	}
	
	// constructor
	public FiguraGeometrica(String nom) {
		nombre = nom;
	}
	
	// redefinición del método toString
	public String toString() {
		return nombre + " (área = " + area() + ")";
	}

	// getters, setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	

}
