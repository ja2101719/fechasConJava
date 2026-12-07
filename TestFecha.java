package libro.cap02;

import java.util.Scanner;

import libro.cap02.util.Fecha;

public class TestFecha {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Ingrese fecha (dd/mm/aa): ");
		String sFecha = scanner.next();
		
		Fecha f = new Fecha(sFecha);
		System.out.println("La fecha ingresada es: " + f);
		
		System.out.println("Ingrese días a sumar: ");
		int diasSum = scanner.nextInt();
		
		f.addDias(diasSum);
		System.out.println("Fecha restulante: " + f);
		
		Fecha f1 = new Fecha(4,7,2008);
		
		Fecha f2 = new Fecha();
		
		Fecha f3 = new Fecha("25/1/2018");
		
		f2.setDia(04);
		f2.setMes(06);
		f2.setAnio(2008);
		
		System.out.println("Primera fecha " + f1);
		
		System.out.println("Segunda fecha " + f2);
		
		System.out.println("Tercera fecha " + f3);
		
		if(f1.equals(f2) ) {
			System.out.println("las primera y segunda son iguales...");
		} else {
			System.out.println("las primera y segunda son diferentes...");
		}
		
		scanner.close();
	

	}

}
