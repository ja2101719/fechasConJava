package libro.cap02.masClases;

public class TestFechaDetallada {

	public static void main(String[] args) {
		FechaDetallada f = new FechaDetallada();
		
		FechaDetallada f1 = new FechaDetallada(4,12,2008);
		
		FechaDetallada f2 = new FechaDetallada("4/12/2019");
		
		f.setDia(25);
		f.setMes(10);
		f.setAnio(2018);
		
		System.out.println(f);
		
		System.out.println(f1);
		
		System.out.println(f2);
		
	}

}
