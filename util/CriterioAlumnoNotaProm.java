package libro.cap02.util;

import java.util.Comparator;

public class CriterioAlumnoNotaProm implements Comparator<Alumno> {

	public int comparar(Alumno a, Alumno b) {
		double diff = a.getNotaPromedio() - b.getNotaPromedio();
	
		return diff > 0 ? 1 : diff < 0 ? -1 : 0;
	}

	@Override
	public int compare(Alumno arg0, Alumno arg1) {
		// TODO Auto-generated method stub
		return 0;
	}

}
