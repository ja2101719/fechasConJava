package libro.cap02.util;

public class CriterioAlumnoNombre implements Criterio<Alumno> {
	public int comparar (Alumno a, Alumno b) {
		return a.getNombre().compareTo(b.getNombre());
	}

}
