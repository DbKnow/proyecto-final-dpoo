package logica;

import java.util.ArrayList;

public class Vicedecanato {

	private static Vicedecanato instancia;

	private ArrayList<Departamento> departamentos;
	private ArrayList<LineaInvestigacion> lineas;
	private ArrayList<CursoPosgrado> cursos;
	private ArrayList<PlanMaestria> planes;

	private ArrayList<Estudiante> estudiantes;
	private ArrayList<IPuntuable> resultados;

	private int ultimoId;


	private Vicedecanato() {
		departamentos = new ArrayList<Departamento>();
		lineas = new ArrayList<LineaInvestigacion>();
		cursos = new ArrayList<CursoPosgrado>();
		planes = new ArrayList<PlanMaestria>();
		estudiantes = new ArrayList<Estudiante>();
		resultados = new ArrayList<IPuntuable>();
		ultimoId = 0;
	}


	public static Vicedecanato getInstancia() {
		if (instancia == null) {
			instancia = new Vicedecanato();
		}
		return instancia;
	}

	public int generarId() {
		ultimoId++;
		return ultimoId;
	}

	public ArrayList<Departamento> getDepartamentos() {
		return departamentos;
	}

	public ArrayList<LineaInvestigacion> getLineas() {
		return lineas;
	}

	public ArrayList<CursoPosgrado> getCursos() {
		return cursos;
	}

	public ArrayList<PlanMaestria> getPlanes() {
		return planes;
	}

	public ArrayList<Estudiante> getEstudiantes() {
		return estudiantes;
	}

	public ArrayList<IPuntuable> getResultados() {
		return resultados;
	}

	public void agregarDepartamento(Departamento d) {
		if (d == null) {
			throw new IllegalArgumentException("El departamento no puede ser nulo.");
		}
		departamentos.add(d);
	}

	public void agregarLinea(LineaInvestigacion l) {
		if (l == null) {
			throw new IllegalArgumentException("La l\u00ednea no puede ser nula.");
		}
		lineas.add(l);
	}

	public void agregarCurso(CursoPosgrado c) {
		if (c == null) {
			throw new IllegalArgumentException("El curso no puede ser nulo.");
		}
		cursos.add(c);
	}

	public void agregarPlan(PlanMaestria p) {
		if (p == null) {
			throw new IllegalArgumentException("El plan no puede ser nulo.");
		}
		planes.add(p);
	}

	public void agregarEstudiante(Estudiante e) {
		if (e == null) {
			throw new IllegalArgumentException("El estudiante no puede ser nulo.");
		}
		estudiantes.add(e);
	}

	public void agregarResultado(IPuntuable r) {
		if (r == null) {
			throw new IllegalArgumentException("El resultado no puede ser nulo.");
		}
		resultados.add(r);
	}


	public void eliminarDepartamento(Departamento d) {
		if (!d.getDocentes().isEmpty()) {
			throw new IllegalArgumentException("No se puede eliminar un departamento que tiene docentes.");
		}
		departamentos.remove(d);
	}

	public void eliminarLinea(LineaInvestigacion l) {
		lineas.remove(l);
	}

	public void eliminarCurso(CursoPosgrado c) {
		for (PlanMaestria p : planes) {
			p.getCursos().remove(c);
		}
		cursos.remove(c);
	}

	public void eliminarPlan(PlanMaestria p) {
		planes.remove(p);
	}

	public void eliminarEstudiante(Estudiante e) {
		estudiantes.remove(e);
	}

	public void eliminarResultado(IPuntuable r) {
		resultados.remove(r);
	}

	public ArrayList<Docente> getDocentes() {
		ArrayList<Docente> lista = new ArrayList<Docente>();
		for (Departamento d : departamentos) {
			lista.addAll(d.getDocentes());
		}
		return lista;
	}

	public ArrayList<Docente> getDoctores() {
		ArrayList<Docente> lista = new ArrayList<Docente>();
		for (Docente d : getDocentes()) {
			if (d.esDoctor()) {
				lista.add(d);
			}
		}
		return lista;
	}

	public ArrayList<Investigador> getInvestigadores() {
		ArrayList<Investigador> lista = new ArrayList<Investigador>();
		lista.addAll(getDocentes());
		lista.addAll(estudiantes);
		return lista;
	}

	public Departamento buscarDepartamento(Docente docente) {
		for (Departamento d : departamentos) {
			if (d.getDocentes().contains(docente)) {
				return d;
			}
		}
		return null;
	}

	public ArrayList<Investigador> buscarAutores(IPuntuable resultado) {
		ArrayList<Investigador> lista = new ArrayList<Investigador>();
		for (Investigador i : getInvestigadores()) {
			if (i.getResultados().contains(resultado)) {
				lista.add(i);
			}
		}
		return lista;
	}
}
