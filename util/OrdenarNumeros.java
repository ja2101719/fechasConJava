package libro.cap02.util;

import java.util.Comparator;

public class OrdenarNumeros {

	public static void main(String[] args) {
		Integer [] x = {2, 5, 3, 9, 7, 1, 6};
		
		// ordenamos de menor a mayor
		Comparator<Integer> c1 = (a, b) -> {return a - b;};
		Util.ordenar(x, c1);
		Util.imprimir(x);
		
		System.out.println("");
		// ordenamos de mayor a menor
		Comparator<Integer> c2 = (a, b) -> {return b - a;};
		Util.ordenar(x, c2);
		Util.imprimir(x);

	}

}
