package libro.cap02.abstracto;

public class Circulo extends FiguraGeometrica {
	private double radio;
	
	public Circulo(double r) {
		super("Circulo");
		radio = r;
	}
	
	public double area() {
		return Math.PI * Math.pow(radio, 2);
	}

	public double getRadio() {
		return radio;
	}

	public void setRadio(double radio) {
		this.radio = radio;
	}
	
	
	
}
