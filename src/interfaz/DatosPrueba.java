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
		informatica.agregarDocente(ana);
		informatica.agregarDocente(carlos);
		matematica.agregarDocente(lidia);
		fisica.agregarDocente(roberto);

		
		Estudiante daniela = new Estudiante("Daniela R\u00edos Acosta");
		daniela.setId(v.generarId());
		Estudiante kevin = new Estudiante("Kevin Morales Pe\u00f1a");
		kevin.setId(v.generarId());
		v.agregarEstudiante(daniela);
		v.agregarEstudiante(kevin);

		
		LineaInvestigacion ia = new LineaInvestigacion(v.generarId(),"Inteligencia artificial aplicada",ana);
		ia.agregarParticipacion(carlos, "Redes neuronales para diagn\u00f3stico");
		ia.agregarParticipacion(daniela, "Clasificaci\u00f3n de im\u00e1genes m\u00e9dicas");
		v.agregarLinea(ia);

		LineaInvestigacion modelacion = new LineaInvestigacion(v.generarId(),"Modelaci\u00f3n matem\u00e1tica",lidia);
		v.agregarLinea(modelacion);

		Articulo articulo = new Articulo();
		articulo.setId(v.generarId());
		articulo.setTitulo("Detecci\u00f3n temprana con redes convolucionales");
		articulo.setVolumen(19);
		articulo.setNumero(2);
		articulo.setPaginas(14);
		articulo.setAnioPublicacion(2025);
		articulo.setGrupoImpacto(GrupoImpacto.GRUPO2);
		v.agregarResultado(articulo);

		CapituloLibro capitulo = new CapituloLibro();
		capitulo.setId(v.generarId());
		capitulo.setTitulo("M\u00e9todos num\u00e9ricos en la ingenier\u00eda");
		capitulo.setNombreLibro("Avances en matem\u00e1tica aplicada");
		capitulo.setEditorial("Editorial Universitaria");
		capitulo.setIssn("0317-8471");
		capitulo.setVolumen(3);
		ArrayList<String> editores = new ArrayList<String>();
		editores.add("Pedro \u00c1lvarez");
		capitulo.setEditores(editores);
		v.agregarResultado(capitulo);

		Ponencia ponencia = new Ponencia();
		ponencia.setId(v.generarId());
		ponencia.setNombre("Aplicaciones de la IA en la agricultura");
		ponencia.setLugar("La Habana");
		ponencia.setFecha(new GregorianCalendar(2025, 2, 15).getTime()); 
		ponencia.setIsbn("978-0-306-40615-7");
		v.agregarResultado(ponencia);

		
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
