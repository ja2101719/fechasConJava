package libro.cap02.masClases;

import libro.cap02.util.Fecha;

public class FechaDetallada extends Fecha {
	private static String meses[] = {
			"Enero",
			"Febrero",
			"Marzo",
			"Abril",
			"Mayo",
			"Junio",
			"Julio",
			"Agosto",
			"Septiembre",
			"Octubre",
			"Noviembre",
			"Diciembre"
	};
	
	// constructores
	public FechaDetallada() {}
	
	public FechaDetallada(int d, int m, int a) {
		setDia(d);
		setMes(m);
		setAnio(a);
	}
	
	//public FechaDetallada(String f) {}
	
	public FechaDetallada(String f) {
		super(f);
	}	
	
	// métodos
	public String toString() {
		int m = getMes() - 1;
		return getDia() + " de " + meses[m] + " de " + getAnio();
	}

}
