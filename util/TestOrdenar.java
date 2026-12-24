package libro.cap02.util;

public class TestOrdenar {

	public static void main(String[] args) {
		// Declaramos un array de alumnos
		Alumno arr1[] = {
				new Alumno("Juan", 20, 8.5),
				new Alumno("Pedro", 18, 5.3),
				new Alumno("Alberto", 19, 4.6)
		};
		
		// lo ordenamos
		Util.ordenar(arr1);
		muestraArray(arr1);
		
		// lo mostramos ordenado
		//for(int i = 0; i < arr.length; i++) {
		//	System.out.println(arr[i]);
		//}
		
		// ordenamos y mostramos un String[]
		String[] arr2 = {"Pablo", "Andrés", "Marcelo"};
		Util.ordenar(arr2);
		muestraArray(arr2);
		
		// declaramos y mostramos un Integer[]
		Integer arr3[] = {3, 1, 2};
		Util.ordenar(arr3);
		muestraArray(arr3);
		
		}
	
	private static <T> void muestraArray(T arr[]) {
		for(int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}


	}

}
