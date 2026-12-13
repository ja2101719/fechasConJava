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
	public FechaDetallada() {
		//super();
		this(1, 1, 1970);
	}
	
	public FechaDetallada(int dia, int mes, int anio) {
		super(dia, mes, anio);
	}
	
	//public FechaDetallada(String f) {}
	
	public FechaDetallada(String s) {
		super(s);
	}	
	
	// métodos
	@Override
	public String toString() {
		//int m = getMes() - 1;
		//return getDia() + " de " + meses[m] + " de " + getAnio();
		return super.toString() + ", agregamos esto!!!";
	}

}
