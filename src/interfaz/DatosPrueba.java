package interfaz;

import java.util.ArrayList;
import java.util.GregorianCalendar;

import logica.Articulo;
import logica.CapituloLibro;
import logica.CategoriaCientifica;
import logica.CategoriaDocente;
import logica.CursoPosgrado;
import logica.Departamento;
import logica.Docente;
import logica.Estudiante;
import logica.GrupoImpacto;
import logica.LineaInvestigacion;
import logica.PlanMaestria;
import logica.Ponencia;
import logica.Vicedecanato;

// Datos de ejemplo para probar el programa.
// Hay resultados y cursos en los anios 2023, 2024, 2025 y 2026
// para que el reporte R1 muestre valores distintos en cada anio.
public class DatosPrueba {

	public static void cargar() {
		Vicedecanato v = Vicedecanato.getInstancia();

		// ---------- Departamentos ----------
		Departamento informatica = new Departamento(v.generarId(), "Ingenier\u00eda Inform\u00e1tica");
		Departamento matematica = new Departamento(v.generarId(), "Matem\u00e1tica");
		Departamento fisica = new Departamento(v.generarId(), "F\u00edsica");
		v.agregarDepartamento(informatica);
		v.agregarDepartamento(matematica);
		v.agregarDepartamento(fisica);

		// ---------- Docentes ----------
		Docente ana = new Docente(v.generarId(), "Ana Mar\u00eda P\u00e9rez D\u00edaz",
				CategoriaDocente.PROFESOR_TITULAR, CategoriaCientifica.DOCTOR);
		Docente carlos = new Docente(v.generarId(), "Carlos Hern\u00e1ndez Ruiz",
				CategoriaDocente.PROFESOR_AUXILIAR, CategoriaCientifica.MASTER);
		Docente lidia = new Docente(v.generarId(), "Lidia G\u00f3mez Vald\u00e9s",
				CategoriaDocente.ASISTENTE, null);
		Docente mario = new Docente(v.generarId(), "Mario Quintana R\u00edos",
				CategoriaDocente.PROFESOR_AUXILIAR, CategoriaCientifica.DOCTOR);
		Docente roberto = new Docente(v.generarId(), "Roberto Fern\u00e1ndez Soto",
				CategoriaDocente.PROFESOR_TITULAR, CategoriaCientifica.DOCTOR);
		Docente elena = new Docente(v.generarId(), "Elena Castro Lima",
				CategoriaDocente.INSTRUCTOR, CategoriaCientifica.MASTER);
		v.agregarDocente(ana, informatica);
		v.agregarDocente(carlos, informatica);
		v.agregarDocente(lidia, matematica);
		v.agregarDocente(mario, matematica);
		v.agregarDocente(roberto, fisica);
		v.agregarDocente(elena, fisica);

		// ---------- Estudiantes ----------
		Estudiante daniela = new Estudiante(v.generarId(), "Daniela R\u00edos Acosta");
		Estudiante kevin = new Estudiante(v.generarId(), "Kevin Morales Pe\u00f1a");
		Estudiante laura = new Estudiante(v.generarId(), "Laura Vega Torres");
		v.agregarEstudiante(daniela);
		v.agregarEstudiante(kevin);
		v.agregarEstudiante(laura);

		// ---------- Lineas de investigacion ----------
		LineaInvestigacion ia = new LineaInvestigacion(v.generarId(), "Inteligencia artificial aplicada", ana);
		ia.agregarParticipacion(carlos, "Redes neuronales para diagn\u00f3stico");
		ia.agregarParticipacion(daniela, "Clasificaci\u00f3n de im\u00e1genes m\u00e9dicas");
		v.agregarLinea(ia);

		LineaInvestigacion modelacion = new LineaInvestigacion(v.generarId(), "Modelaci\u00f3n matem\u00e1tica", lidia);
		modelacion.agregarParticipacion(mario, "Ecuaciones diferenciales en epidemiolog\u00eda");
		modelacion.agregarParticipacion(kevin, "Simulaci\u00f3n de colas");
		v.agregarLinea(modelacion);

		LineaInvestigacion materiales = new LineaInvestigacion(v.generarId(), "F\u00edsica de materiales", roberto);
		materiales.agregarParticipacion(elena, "Pel\u00edculas delgadas");
		materiales.agregarParticipacion(laura, "Caracterizaci\u00f3n de semiconductores");
		v.agregarLinea(materiales);

		// ---------- Resultados 2023 ----------
		Articulo art2023 = new Articulo(v.generarId(), "Propiedades \u00f3pticas de capas de \u00f3xido de zinc",
				12, 4, 10, 2023, GrupoImpacto.WOS);
		v.agregarResultado(art2023);
		roberto.agregarResultado(art2023);

		ArrayList<String> editores2023 = new ArrayList<String>();
		editores2023.add("Rosa Mart\u00ednez");
		CapituloLibro cap2023 = new CapituloLibro(v.generarId(), "Modelos de crecimiento poblacional",
				"Matem\u00e1tica aplicada a la biolog\u00eda", "Editorial F\u00e9lix Varela", "2049-3630", 1, 2023,
				editores2023);
		v.agregarResultado(cap2023);
		mario.agregarResultado(cap2023);

		Ponencia pon2023 = new Ponencia(v.generarId(), "Ense\u00f1anza de la estad\u00edstica con software libre",
				"Santa Clara", new GregorianCalendar(2023, 9, 20).getTime(), "978-3-16-148410-0");
		v.agregarResultado(pon2023);
		lidia.agregarResultado(pon2023);

		// ---------- Resultados 2024 ----------
		Articulo art2024a = new Articulo(v.generarId(), "Aprendizaje profundo para series temporales",
				20, 1, 16, 2024, GrupoImpacto.GRUPO1);
		v.agregarResultado(art2024a);
		ana.agregarResultado(art2024a);
		mario.agregarResultado(art2024a);

		Articulo art2024b = new Articulo(v.generarId(), "Sistemas de recomendaci\u00f3n para bibliotecas",
				8, 3, 9, 2024, GrupoImpacto.GRUPO3);
		v.agregarResultado(art2024b);
		carlos.agregarResultado(art2024b);

		Ponencia pon2024 = new Ponencia(v.generarId(), "Sensores de bajo costo para laboratorios docentes",
				"Santiago de Cuba", new GregorianCalendar(2024, 5, 12).getTime(), "978-1-4028-9462-6");
		v.agregarResultado(pon2024);
		elena.agregarResultado(pon2024);
		kevin.agregarResultado(pon2024);

		// ---------- Resultados 2025 ----------
		Articulo articulo = new Articulo(v.generarId(), "Detecci\u00f3n temprana con redes convolucionales",
				19, 2, 14, 2025, GrupoImpacto.GRUPO2);
		v.agregarResultado(articulo);
		ana.agregarResultado(articulo);
		carlos.agregarResultado(articulo);

		ArrayList<String> editores = new ArrayList<String>();
		editores.add("Pedro \u00c1lvarez");
		CapituloLibro capitulo = new CapituloLibro(v.generarId(), "M\u00e9todos num\u00e9ricos en la ingenier\u00eda",
				"Avances en matem\u00e1tica aplicada", "Editorial Universitaria", "0317-8471", 3, 2025, editores);
		v.agregarResultado(capitulo);
		lidia.agregarResultado(capitulo);

		Articulo art2025b = new Articulo(v.generarId(), "Difusi\u00f3n t\u00e9rmica en aleaciones ligeras",
				5, 2, 7, 2025, GrupoImpacto.GRUPO4);
		v.agregarResultado(art2025b);
		elena.agregarResultado(art2025b);

		Ponencia ponencia = new Ponencia(v.generarId(), "Aplicaciones de la IA en la agricultura", "La Habana",
				new GregorianCalendar(2025, 2, 15).getTime(), "978-0-306-40615-7");
		v.agregarResultado(ponencia);
		daniela.agregarResultado(ponencia);

		// ---------- Resultados 2026 ----------
		Articulo art2026 = new Articulo(v.generarId(), "Espectroscop\u00eda de materiales nanoestructurados",
				31, 1, 12, 2026, GrupoImpacto.GRUPO2);
		v.agregarResultado(art2026);
		roberto.agregarResultado(art2026);

		Ponencia pon2026 = new Ponencia(v.generarId(), "Chatbots educativos en la universidad", "Matanzas",
				new GregorianCalendar(2026, 4, 10).getTime(), "978-0-596-52068-7");
		v.agregarResultado(pon2026);
		ana.agregarResultado(pon2026);

		// ---------- Cursos de posgrado ----------
		CursoPosgrado redaccion = new CursoPosgrado(v.generarId(), "Redacci\u00f3n cient\u00edfica",
				"Escribir art\u00edculos para revistas cient\u00edficas.", 2, 2023, mario);
		CursoPosgrado programacion = new CursoPosgrado(v.generarId(), "Programaci\u00f3n avanzada",
				"Dise\u00f1ar programas grandes con buenas pr\u00e1cticas.", 3, 2024, ana);
		CursoPosgrado fisicaComp = new CursoPosgrado(v.generarId(), "F\u00edsica computacional",
				"Resolver problemas de f\u00edsica con m\u00e9todos num\u00e9ricos.", 3, 2024, roberto);
		CursoPosgrado metodologia = new CursoPosgrado(v.generarId(), "Metodolog\u00eda de la investigaci\u00f3n",
				"Formar habilidades para el dise\u00f1o de proyectos de investigaci\u00f3n.", 4, 2025, ana);
		CursoPosgrado estadistica = new CursoPosgrado(v.generarId(), "Estad\u00edstica aplicada",
				"Aplicar m\u00e9todos estad\u00edsticos al an\u00e1lisis de datos.", 3, 2025, roberto);
		CursoPosgrado numerico = new CursoPosgrado(v.generarId(), "An\u00e1lisis num\u00e9rico",
				"Estudiar m\u00e9todos de aproximaci\u00f3n y su error.", 4, 2026, mario);
		v.agregarCurso(redaccion);
		v.agregarCurso(programacion);
		v.agregarCurso(fisicaComp);
		v.agregarCurso(metodologia);
		v.agregarCurso(estadistica);
		v.agregarCurso(numerico);

		// 2023
		redaccion.inscribir(carlos);
		redaccion.inscribir(lidia);
		redaccion.inscribir(elena);
		redaccion.asignarNota(carlos, 4);
		redaccion.asignarNota(lidia, 3);
		redaccion.asignarNota(elena, 5);

		// 2024
		programacion.inscribir(mario);
		programacion.inscribir(elena);
		programacion.inscribir(carlos);
		programacion.asignarNota(mario, 4);
		programacion.asignarNota(elena, 2);
		programacion.asignarNota(carlos, 3);

		fisicaComp.inscribir(lidia);
		fisicaComp.inscribir(ana);
		fisicaComp.asignarNota(lidia, 5);
		fisicaComp.asignarNota(ana, 4);

		// 2025
		metodologia.inscribir(carlos);
		metodologia.inscribir(lidia);
		metodologia.asignarNota(carlos, 5);
		metodologia.asignarNota(lidia, 2);

		estadistica.inscribir(carlos);
		estadistica.inscribir(elena);
		estadistica.asignarNota(carlos, 4);
		estadistica.asignarNota(elena, 3);

		// 2026 (Carlos todavia no tiene nota, asi que no aprueba)
		numerico.inscribir(lidia);
		numerico.inscribir(carlos);
		numerico.asignarNota(lidia, 4);

		// ---------- Planes de maestria ----------
		PlanMaestria plan = new PlanMaestria(v.generarId());
		plan.agregarCurso(metodologia);
		plan.agregarCurso(estadistica);
		plan.matricular(carlos);
		plan.matricular(lidia);
		v.agregarPlan(plan);

		PlanMaestria plan2 = new PlanMaestria(v.generarId());
		plan2.agregarCurso(redaccion);
		plan2.agregarCurso(programacion);
		plan2.matricular(carlos);
		plan2.matricular(elena);
		plan2.matricular(lidia);
		v.agregarPlan(plan2);
	}
}
