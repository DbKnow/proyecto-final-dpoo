package logica;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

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

	// ================= Departamentos =================

	public void agregarDepartamento(Departamento d) {
		if (d == null) {
			throw new IllegalArgumentException("El departamento no puede ser nulo.");
		}
		if (departamentos.contains(d)) {
			throw new IllegalArgumentException("El departamento ya est\u00e1 registrado.");
		}
		if (existeNombreDepartamento(d.getNombre(), null)) {
			throw new IllegalArgumentException("Ya existe un departamento con ese nombre.");
		}
		departamentos.add(d);
	}

	public void modificarDepartamento(Departamento d, String nombre) {
		if (d == null) {
			throw new IllegalArgumentException("El departamento no puede ser nulo.");
		}
		if (nombre != null && existeNombreDepartamento(nombre, d)) {
			throw new IllegalArgumentException("Ya existe un departamento con ese nombre.");
		}
		d.setNombre(nombre);
	}

	public void eliminarDepartamento(Departamento d) {
		if (d == null) {
			throw new IllegalArgumentException("El departamento no puede ser nulo.");
		}
		if (!d.getDocentes().isEmpty()) {
			throw new IllegalArgumentException("No se puede eliminar un departamento que tiene docentes.");
		}
		departamentos.remove(d);
	}

	// excluir sirve para no compararse consigo mismo al modificar
	private boolean existeNombreDepartamento(String nombre, Departamento excluir) {
		for (Departamento d : departamentos) {
			if (d != excluir && d.getNombre().equalsIgnoreCase(nombre.trim())) {
				return true;
			}
		}
		return false;
	}

	// ================= Docentes =================

	public void agregarDocente(Docente d, Departamento dep) {
		if (d == null) {
			throw new IllegalArgumentException("El docente no puede ser nulo.");
		}
		if (dep == null || !departamentos.contains(dep)) {
			throw new IllegalArgumentException("Debe seleccionar un departamento v\u00e1lido.");
		}
		if (buscarDepartamento(d) != null) {
			throw new IllegalArgumentException("El docente ya pertenece a un departamento.");
		}
		dep.agregarDocente(d);
	}

	// valida todos los datos antes de cambiar nada, asi no queda el docente a medias
	public void modificarDocente(Docente d, String nombre, CategoriaDocente categoriaDocente,
			CategoriaCientifica categoriaCientifica, Departamento nuevoDep) {
		if (d == null) {
			throw new IllegalArgumentException("El docente no puede ser nulo.");
		}
		if (nuevoDep == null || !departamentos.contains(nuevoDep)) {
			throw new IllegalArgumentException("Debe seleccionar un departamento v\u00e1lido.");
		}
		// se crea un docente temporal solo para validar nombre y categorias
		new Docente(d.getId(), nombre, categoriaDocente, categoriaCientifica);

		if (categoriaCientifica != CategoriaCientifica.DOCTOR) {
			for (CursoPosgrado c : cursos) {
				if (c.getResponsable() == d) {
					throw new IllegalArgumentException("El docente es responsable del curso \"" + c.getTema()
							+ "\" y debe seguir siendo Doctor.");
				}
			}
		}

		d.setNombre(nombre);
		d.setCategoriaDocente(categoriaDocente);
		d.setCategoriaCientifica(categoriaCientifica);

		Departamento viejo = buscarDepartamento(d);
		if (viejo != nuevoDep) {
			if (viejo != null) {
				viejo.eliminarDocente(d);
			}
			nuevoDep.agregarDocente(d);
		}
	}

	public void eliminarDocente(Docente d) {
		if (d == null) {
			throw new IllegalArgumentException("El docente no puede ser nulo.");
		}
		for (LineaInvestigacion l : lineas) {
			if (l.getResponsable() == d) {
				throw new IllegalArgumentException("El docente es responsable de la l\u00ednea \"" + l.getNombre()
						+ "\". Cambie el responsable antes de eliminarlo.");
			}
		}
		for (CursoPosgrado c : cursos) {
			if (c.getResponsable() == d) {
				throw new IllegalArgumentException("El docente es responsable del curso \"" + c.getTema()
						+ "\". Cambie el responsable antes de eliminarlo.");
			}
		}

		// se quita de todo lo que lo referencia
		for (CursoPosgrado c : cursos) {
			if (c.estaInscrito(d)) {
				c.darDeBaja(d);
			}
		}
		for (LineaInvestigacion l : lineas) {
			if (l.participa(d)) {
				l.eliminarParticipacion(d);
			}
		}
		for (PlanMaestria p : planes) {
			if (p.estaMatriculado(d)) {
				p.desmatricular(d);
			}
		}
		Departamento dep = buscarDepartamento(d);
		if (dep != null) {
			dep.eliminarDocente(d);
		}
	}

	// ================= Estudiantes =================

	public void agregarEstudiante(Estudiante e) {
		if (e == null) {
			throw new IllegalArgumentException("El estudiante no puede ser nulo.");
		}
		if (estudiantes.contains(e)) {
			throw new IllegalArgumentException("El estudiante ya est\u00e1 registrado.");
		}
		estudiantes.add(e);
	}

	public void eliminarEstudiante(Estudiante e) {
		if (e == null) {
			throw new IllegalArgumentException("El estudiante no puede ser nulo.");
		}
		for (LineaInvestigacion l : lineas) {
			if (l.participa(e)) {
				l.eliminarParticipacion(e);
			}
		}
		estudiantes.remove(e);
	}

	// ================= Lineas de investigacion =================

	public void agregarLinea(LineaInvestigacion l) {
		if (l == null) {
			throw new IllegalArgumentException("La l\u00ednea no puede ser nula.");
		}
		if (lineas.contains(l)) {
			throw new IllegalArgumentException("La l\u00ednea ya est\u00e1 registrada.");
		}
		if (existeNombreLinea(l.getNombre(), null)) {
			throw new IllegalArgumentException("Ya existe una l\u00ednea con ese nombre.");
		}
		lineas.add(l);
	}

	public void modificarLinea(LineaInvestigacion l, String nombre, Docente responsable) {
		if (l == null) {
			throw new IllegalArgumentException("La l\u00ednea no puede ser nula.");
		}
		if (responsable == null) {
			throw new IllegalArgumentException("El responsable no puede ser nulo.");
		}
		if (nombre != null && existeNombreLinea(nombre, l)) {
			throw new IllegalArgumentException("Ya existe una l\u00ednea con ese nombre.");
		}
		l.setNombre(nombre);
		l.setResponsable(responsable);
	}

	public void eliminarLinea(LineaInvestigacion l) {
		if (l == null) {
			throw new IllegalArgumentException("La l\u00ednea no puede ser nula.");
		}
		lineas.remove(l);
	}

	private boolean existeNombreLinea(String nombre, LineaInvestigacion excluir) {
		for (LineaInvestigacion l : lineas) {
			if (l != excluir && l.getNombre().equalsIgnoreCase(nombre.trim())) {
				return true;
			}
		}
		return false;
	}

	// ================= Cursos =================

	public void agregarCurso(CursoPosgrado c) {
		if (c == null) {
			throw new IllegalArgumentException("El curso no puede ser nulo.");
		}
		if (cursos.contains(c)) {
			throw new IllegalArgumentException("El curso ya est\u00e1 registrado.");
		}
		cursos.add(c);
	}

	// igual que con el docente: primero se valida todo y despues se cambia
	public void modificarCurso(CursoPosgrado c, String tema, String objetivos, int creditos, int anio,
			Docente responsable) {
		if (c == null) {
			throw new IllegalArgumentException("El curso no puede ser nulo.");
		}
		new CursoPosgrado(c.getId(), tema, objetivos, creditos, anio, responsable);
		if (c.estaInscrito(responsable)) {
			throw new IllegalArgumentException("El responsable no puede estar inscrito en su propio curso.");
		}
		c.setTema(tema);
		c.setObjetivos(objetivos);
		c.setCreditos(creditos);
		c.setAnio(anio);
		c.setResponsable(responsable);
	}

	public void eliminarCurso(CursoPosgrado c) {
		if (c == null) {
			throw new IllegalArgumentException("El curso no puede ser nulo.");
		}
		c.eliminarTodasLasInscripciones();
		for (PlanMaestria p : planes) {
			p.getCursos().remove(c);
		}
		cursos.remove(c);
	}

	// ================= Planes de maestria =================

	public void agregarPlan(PlanMaestria p) {
		if (p == null) {
			throw new IllegalArgumentException("El plan no puede ser nulo.");
		}
		if (planes.contains(p)) {
			throw new IllegalArgumentException("El plan ya est\u00e1 registrado.");
		}
		planes.add(p);
	}

	public void eliminarPlan(PlanMaestria p) {
		if (p == null) {
			throw new IllegalArgumentException("El plan no puede ser nulo.");
		}
		planes.remove(p);
	}

	// ================= Resultados =================

	public void agregarResultado(IPuntuable r) {
		if (r == null) {
			throw new IllegalArgumentException("El resultado no puede ser nulo.");
		}
		if (resultados.contains(r)) {
			throw new IllegalArgumentException("El resultado ya est\u00e1 registrado.");
		}
		resultados.add(r);
	}

	public void eliminarResultado(IPuntuable r) {
		if (r == null) {
			throw new IllegalArgumentException("El resultado no puede ser nulo.");
		}
		// se quita tambien de la lista de cada autor
		for (Investigador i : getInvestigadores()) {
			i.getResultados().remove(r);
		}
		resultados.remove(r);
	}

	// ================= Reportes =================

	// R1: actividad investigativa y de posgrado de cada departamento en un anio.
	// Devuelve una fila por departamento con este orden:
	// { nombre, puntaje, cursos impartidos, cursos recibidos, creditos obtenidos }
	public ArrayList<Object[]> reporteActividadDepartamentos(int anio) {
		int anioActual = java.time.Year.now().getValue();
		if (anio < 1900 || anio > anioActual) {
			throw new IllegalArgumentException("El a\u00f1o debe estar entre 1900 y " + anioActual + ".");
		}
		ArrayList<Object[]> filas = new ArrayList<Object[]>();
		for (Departamento d : departamentos) {
			filas.add(new Object[] { d.getNombre(), d.calcularPuntaje(anio), d.contarCursosImpartidos(anio, cursos),
					d.contarCursosRecibidos(anio), d.calcularCreditosObtenidos(anio) });
		}
		return filas;
	}

	// R2: docentes matriculados en un plan y si pueden defender la maestria.
	// Devuelve una fila por docente con este orden:
	// { nombre, creditos obtenidos, creditos del plan, creditos faltantes, estado }
	public ArrayList<Object[]> reporteHabilitadosDefensa(PlanMaestria plan) {
		if (plan == null) {
			throw new IllegalArgumentException("Debe seleccionar un plan de maestr\u00eda.");
		}
		ArrayList<Object[]> filas = new ArrayList<Object[]>();
		for (Docente d : plan.getMatriculados()) {
			String estado = "No habilitado";
			if (plan.puedeDefender(d)) {
				estado = "Habilitado";
			}
			filas.add(new Object[] { d.getNombre(), plan.calcularCreditosObtenidos(d), plan.calcularCreditosTotales(),
					plan.calcularCreditosFaltantes(d), estado });
		}
		return filas;
	}

	public ArrayList<Object[]> reporteRankingInvestigadores() {
		ArrayList<Investigador> lista = getInvestigadores();
		Collections.sort(lista, new Comparator<Investigador>() {
			public int compare(Investigador a, Investigador b) {
				return b.calcularPuntaje() - a.calcularPuntaje();
			}
		});
		ArrayList<Object[]> filas = new ArrayList<Object[]>();
		for (Investigador i : lista) {
			filas.add(new Object[] { i.getNombre(), i.contarArticulos(), i.contarCapitulos(), i.contarPonencias(),
					i.calcularPuntaje() });
		}
		return filas;
	}

	public Object[] reporteRendimientoCurso(CursoPosgrado curso) {
		if (curso == null) {
			throw new IllegalArgumentException("Debe seleccionar un curso.");
		}
		return new Object[] { curso.getInscripciones().size(), curso.calcularPromedioNotas(), curso.contarAprobados(),
				curso.calcularCreditosOtorgados() };
	}

	public ArrayList<Object[]> reporteResumenLinea(LineaInvestigacion linea) {
		if (linea == null) {
			throw new IllegalArgumentException("Debe seleccionar una l\u00ednea de investigaci\u00f3n.");
		}
		ArrayList<Object[]> filas = new ArrayList<Object[]>();
		Docente r = linea.getResponsable();
		filas.add(new Object[] { r.getNombre(), "Responsable", r.getResultados().size(), r.calcularPuntaje() });
		for (Participacion p : linea.getParticipaciones()) {
			Investigador i = p.getInvestigador();
			filas.add(new Object[] { i.getNombre(), p.getTema(), i.getResultados().size(), i.calcularPuntaje() });
		}
		filas.add(new Object[] { "TOTAL DE LA L\u00cdNEA", "", linea.contarProduccion(), linea.calcularPuntajeLinea() });
		return filas;
	}

	public int contarArticulos(int anio, GrupoImpacto grupo) {
		int total = 0;
		for (IPuntuable r : resultados) {
			if (r instanceof Articulo) {
				Articulo a = (Articulo) r;
				if (a.getAnioPublicacion() == anio && a.getGrupoImpacto() == grupo) {
					total++;
				}
			}
		}
		return total;
	}

	public int contarArticulos(int anio) {
		int total = 0;
		for (GrupoImpacto g : GrupoImpacto.values()) {
			total += contarArticulos(anio, g);
		}
		return total;
	}

	public ArrayList<Object[]> reporteProduccionPorGrupo(int desde, int hasta) {
		int anioActual = java.time.Year.now().getValue();
		if (desde < 1900 || hasta > anioActual) {
			throw new IllegalArgumentException("Los a\u00f1os deben estar entre 1900 y " + anioActual + ".");
		}
		if (desde > hasta) {
			throw new IllegalArgumentException("El a\u00f1o inicial no puede ser mayor que el final.");
		}
		int totalRango = 0;
		for (int anio = desde; anio <= hasta; anio++) {
			totalRango += contarArticulos(anio);
		}
		ArrayList<Object[]> filas = new ArrayList<Object[]>();
		for (int anio = desde; anio <= hasta; anio++) {
			double porciento = 0;
			if (totalRango > 0) {
				porciento = Math.round(contarArticulos(anio) * 10000.0 / totalRango) / 100.0;
			}
			filas.add(new Object[] { anio, contarArticulos(anio, GrupoImpacto.WOS),
					contarArticulos(anio, GrupoImpacto.GRUPO1), contarArticulos(anio, GrupoImpacto.GRUPO2),
					contarArticulos(anio, GrupoImpacto.GRUPO3), contarArticulos(anio, GrupoImpacto.GRUPO4),
					porciento + " %" });
		}
		return filas;
	}

	// ================= Consultas =================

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
