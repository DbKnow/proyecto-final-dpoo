package logica;

// Una fila del reporte R2: situacion de un docente matriculado frente a su plan
public class ReporteDefensa {

	private Docente docente;
	private int creditosObtenidos;
	private int creditosExigidos;
	private int creditosFaltantes;
	private boolean habilitado;


	public ReporteDefensa(Docente docente, int creditosObtenidos, int creditosExigidos,
			int creditosFaltantes, boolean habilitado) {
		if (docente == null) {
			throw new IllegalArgumentException("El docente no puede ser nulo.");
		}
		this.docente = docente;
		this.creditosObtenidos = creditosObtenidos;
		this.creditosExigidos = creditosExigidos;
		this.creditosFaltantes = creditosFaltantes;
		this.habilitado = habilitado;
	}


	public Docente getDocente() {
		return docente;
	}

	public int getCreditosObtenidos() {
		return creditosObtenidos;
	}

	public int getCreditosExigidos() {
		return creditosExigidos;
	}

	public int getCreditosFaltantes() {
		return creditosFaltantes;
	}

	public boolean isHabilitado() {
		return habilitado;
	}
}
