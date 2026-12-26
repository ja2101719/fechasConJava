package libro.cap02.util;

import java.util.Comparator;

public class TestCriterio {

	public static void main(String[] args) {
		Alumno arr[] = {
				new Alumno("Carlos", 23, 7.3),
				new Alumno("Martín", 25, 4.5),
				new Alumno("Anastasio", 20, 9.8)
		};
		
		
		Util.ordenar(arr, new CriterioAlumnoNombre());
		Util.imprimir(arr);
		
		System.out.println("");
		
		
		Util.ordenar(arr, new CriterioAlumnoNotaProm());
		Util.imprimir(arr);
		
		System.out.println("");
		System.out.println("con expresiones lambda");
		
		// determinamos un orden alfabético ascendente
		Comparator<Alumno> c1 = (a, b) -> a.getNombre().compareTo(b.getNombre());
		Util.ordenar(arr, c1);
		Util.imprimir(arr);
		
		System.out.println("");
		// determinamos un orden ascendente por nota promedio
		Comparator<Alumno> c2 = (a, b) -> {
			double diff = a.getNotaPromedio() - b.getNotaPromedio();
			return diff > 0 ? 1 : diff < 0 ? -1 : 0;
		};
		Util.ordenar(arr, c2);
		Util.imprimir(arr);

	}

}
