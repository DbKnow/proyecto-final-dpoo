package logica;

// Una fila del reporte R1: actividad de un departamento en un anio
public class ReporteDepartamento {

	private Departamento departamento;
	private int puntaje;
	private int cursosImpartidos;
	private int cursosRecibidos;
	private int creditosObtenidos;


	public ReporteDepartamento(Departamento departamento, int puntaje, int cursosImpartidos,
			int cursosRecibidos, int creditosObtenidos) {
		if (departamento == null) {
			throw new IllegalArgumentException("El departamento no puede ser nulo.");
		}
		this.departamento = departamento;
		this.puntaje = puntaje;
		this.cursosImpartidos = cursosImpartidos;
		this.cursosRecibidos = cursosRecibidos;
		this.creditosObtenidos = creditosObtenidos;
	}


	public Departamento getDepartamento() {
		return departamento;
	}

	public int getPuntaje() {
		return puntaje;
	}

	public int getCursosImpartidos() {
		return cursosImpartidos;
	}

	public int getCursosRecibidos() {
		return cursosRecibidos;
	}

	public int getCreditosObtenidos() {
		return creditosObtenidos;
	}
}
