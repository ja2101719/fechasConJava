package libro.cap02.abstracto;

public class Triangulo extends FiguraGeometrica {
	
	private double base;
	private double altura;

	public Triangulo(double b, double h) {
		super("Triángulo");
		base = b;
		altura = h;
	}
	
	public double area() {
		return base * altura / 2;
	}

	public double getBase() {
		return base;
	}

	public void setBase(double base) {
		this.base = base;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

}
