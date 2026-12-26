package libro.cap02.util;

import java.util.Comparator;

public class CriterioAlumnoNombre implements Comparator<Alumno> {
	public int comparar (Alumno a, Alumno b) {
		return a.getNombre().compareTo(b.getNombre());
	}

	@Override
	public int compare(Alumno arg0, Alumno arg1) {
		// TODO Auto-generated method stub
		return 0;
	}

}
