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

public class DatosPrueba {

	public static void cargar() {
		Vicedecanato v = Vicedecanato.getInstancia();

		
		Departamento informatica = new Departamento(v.generarId(), "Ingenier\u00eda Inform\u00e1tica");
		Departamento matematica = new Departamento(v.generarId(), "Matem\u00e1tica");
		Departamento fisica = new Departamento(v.generarId(), "F\u00edsica");
		v.agregarDepartamento(informatica);
		v.agregarDepartamento(matematica);
		v.agregarDepartamento(fisica);
                             
		
		Docente ana = new Docente(v.generarId(), "Ana Mar\u00eda P\u00e9rez D\u00edaz",
				CategoriaDocente.PROFESOR_TITULAR, CategoriaCientifica.DOCTOR);
		Docente carlos = new Docente(v.generarId(), "Carlos Hern\u00e1ndez Ruiz",
				CategoriaDocente.PROFESOR_AUXILIAR, CategoriaCientifica.MASTER);
		Docente lidia = new Docente(v.generarId(), "Lidia G\u00f3mez Vald\u00e9s",
				CategoriaDocente.ASISTENTE, null); 
		Docente roberto = new Docente(v.generarId(), "Roberto Fern\u00e1ndez Soto",
				CategoriaDocente.PROFESOR_TITULAR, CategoriaCientifica.DOCTOR);
		v.agregarDocente(ana, informatica);
		v.agregarDocente(carlos, informatica);
		v.agregarDocente(lidia, matematica);
		v.agregarDocente(roberto, fisica);

		
		Estudiante daniela = new Estudiante(v.generarId(), "Daniela R\u00edos Acosta");
		Estudiante kevin = new Estudiante(v.generarId(), "Kevin Morales Pe\u00f1a");
		v.agregarEstudiante(daniela);
		v.agregarEstudiante(kevin);

		
		LineaInvestigacion ia = new LineaInvestigacion(v.generarId(),"Inteligencia artificial aplicada",ana);
		ia.agregarParticipacion(carlos, "Redes neuronales para diagn\u00f3stico");
		ia.agregarParticipacion(daniela, "Clasificaci\u00f3n de im\u00e1genes m\u00e9dicas");
		v.agregarLinea(ia);

		LineaInvestigacion modelacion = new LineaInvestigacion(v.generarId(),"Modelaci\u00f3n matem\u00e1tica",lidia);
		v.agregarLinea(modelacion);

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

		Ponencia ponencia = new Ponencia(v.generarId(), "Aplicaciones de la IA en la agricultura", "La Habana",
				new GregorianCalendar(2025, 2, 15).getTime(), "978-0-306-40615-7");
		v.agregarResultado(ponencia);
		daniela.agregarResultado(ponencia);

		
		CursoPosgrado metodologia = new CursoPosgrado(v.generarId(), "Metodolog\u00eda de la investigaci\u00f3n",
				"Formar habilidades para el dise\u00f1o de proyectos de investigaci\u00f3n.", 4, 2025, ana);
		CursoPosgrado estadistica = new CursoPosgrado(v.generarId(), "Estad\u00edstica aplicada",
				"Aplicar m\u00e9todos estad\u00edsticos al an\u00e1lisis de datos.", 3, 2025, roberto);
		v.agregarCurso(metodologia);
		v.agregarCurso(estadistica);

		metodologia.inscribir(carlos);
		metodologia.inscribir(lidia);
		metodologia.asignarNota(carlos, 5);
		metodologia.asignarNota(lidia, 2);
		estadistica.inscribir(carlos);
		estadistica.asignarNota(carlos, 4);

		
		PlanMaestria plan = new PlanMaestria(v.generarId());
		plan.agregarCurso(metodologia);
		plan.agregarCurso(estadistica);
		plan.matricular(carlos);
		plan.matricular(lidia);
		v.agregarPlan(plan);
	}
}
