package logica;

import java.util.ArrayList;
import java.util.List;

public class CursoPosgrado {

    private int id;
    private String tema;
    private String objetivos;
    private int creditos;
    private int anio;
    private Docente responsable;
    private ArrayList<InscripcionCurso> inscripciones = new ArrayList<>();


    public CursoPosgrado(int id, String tema, String objetivos, int creditos, int anio, Docente responsable) {
        setId(id);
        setTema(tema);
        setObjetivos(objetivos);
        setCreditos(creditos);
        setAnio(anio);
        setResponsable(responsable);
    }


    // ---------- id ----------
    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El id debe ser un entero positivo.");
        }
        this.id = id;
    }


    // ---------- tema ----------
    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        if (tema == null || tema.trim().isEmpty()) {
            throw new IllegalArgumentException("El tema no puede ser nulo ni vac\u00edo.");
        }
        if (tema.trim().length() > 150) {
            throw new IllegalArgumentException("El tema no puede superar los 150 caracteres.");
        }
        this.tema = tema.trim();
    }


    // ---------- objetivos ----------
    public String getObjetivos() {
        return objetivos;
    }

    public void setObjetivos(String objetivos) {
        if (objetivos == null || objetivos.trim().isEmpty()) {
            throw new IllegalArgumentException("Los objetivos no pueden ser nulos ni vac\u00edos.");
        }
        if (objetivos.trim().length() > 500) {
            throw new IllegalArgumentException("Los objetivos no pueden superar los 500 caracteres.");
        }
        this.objetivos = objetivos.trim();
    }


    // ---------- creditos ----------
    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        if (creditos <= 0) {
            throw new IllegalArgumentException("Los cr\u00e9ditos deben ser un entero positivo.");
        }
        this.creditos = creditos;
    }


    // ---------- anio ----------
    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        int anioActual = java.time.Year.now().getValue();
        if (anio < 1900 || anio > anioActual) {
            throw new IllegalArgumentException("El a\u00f1o debe estar entre 1900 y " + anioActual + ".");
        }
        this.anio = anio;
    }


    // ---------- responsable ----------
    public Docente getResponsable() {
        return responsable;
    }

    public void setResponsable(Docente responsable) {
        if (responsable == null) {
            throw new IllegalArgumentException("El responsable no puede ser nulo.");
        }

        if (!responsable.esDoctor()) {
            throw new IllegalArgumentException("El responsable debe ser Doctor.");
        }

        if (estaInscrito(responsable)) {
            throw new IllegalArgumentException("El responsable no puede estar inscrito en su propio curso.");
        }

        this.responsable = responsable;
    }


    // ---------- inscripciones ----------
    public List<InscripcionCurso> getInscripciones() {
        return inscripciones;
    }

    public void setInscripciones(InscripcionCurso inscripcion) {
        if (inscripcion == null) {
            throw new IllegalArgumentException("La inscripci\u00f3n no puede ser nula.");
        }

        if (inscripcion.getCurso() != this) {
            throw new IllegalArgumentException("La inscripci\u00f3n pertenece a otro curso.");
        }

        if (estaInscrito(inscripcion.getParticipante())) {
            throw new IllegalArgumentException("El docente ya est\u00e1 inscrito en este curso.");
        }

        inscripciones.add(inscripcion);
    }


    public void inscribir(Docente docente) {
        if (docente == null) {
            throw new IllegalArgumentException("El docente no puede ser nulo.");
        }

        if (docente == responsable) {
            throw new IllegalArgumentException("El responsable no puede inscribirse en su propio curso.");
        }

        if (estaInscrito(docente)) {
            throw new IllegalArgumentException("El docente ya est\u00e1 inscrito en este curso.");
        }

        // el id se genera en el vicedecanato para que no se repita al dar bajas
        InscripcionCurso inscripcion = new InscripcionCurso(
            Vicedecanato.getInstancia().generarId(), docente, 0, this
        );

        inscripciones.add(inscripcion);
        docente.agregarInscripcion(inscripcion);
    }

    
    public void darDeBaja(Docente docente) {
        if (docente == null) {
            throw new IllegalArgumentException("El docente no puede ser nulo.");
        }

        InscripcionCurso inscripcionEliminar = null;

        for (InscripcionCurso inscripcion : inscripciones) {
            if (inscripcion.getParticipante().getId() == docente.getId()) {
                inscripcionEliminar = inscripcion;
                break;
            }
        }

        if (inscripcionEliminar == null) {
            throw new IllegalArgumentException("El docente no est\u00e1 inscrito en este curso.");
        }

        inscripciones.remove(inscripcionEliminar);
        docente.eliminarInscripcion(inscripcionEliminar);
    }

    
    public void asignarNota(Docente docente, double nota) {
        if (docente == null) {
            throw new IllegalArgumentException("El docente no puede ser nulo.");
        }

        if (Double.isNaN(nota) || Double.isInfinite(nota) || nota < 0 || nota > 5) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 5.");
        }

        boolean encontrado = false;

        for (InscripcionCurso inscripcion : inscripciones) {
            if (inscripcion.getParticipante().getId() == docente.getId()) {
                inscripcion.setNota(nota);
                encontrado = true;
            }
        }

        if (!encontrado) {
            throw new IllegalArgumentException("El docente no est\u00e1 inscrito en este curso.");
        }
    }


    public double calcularPromedioNotas() {
        if (inscripciones.isEmpty()) {
            return 0;
        }
        double suma = 0;
        for (InscripcionCurso inscripcion : inscripciones) {
            suma += inscripcion.getNota();
        }
        return Math.round(suma / inscripciones.size() * 100) / 100.0;
    }


    public int contarAprobados() {
        int total = 0;
        for (InscripcionCurso inscripcion : inscripciones) {
            if (inscripcion.estaAprobada()) {
                total++;
            }
        }
        return total;
    }


    public int calcularCreditosOtorgados() {
        int total = 0;
        for (InscripcionCurso inscripcion : inscripciones) {
            total += inscripcion.getCreditosObtenidos();
        }
        return total;
    }


    public boolean estaInscrito(Docente docente) {
        if (docente == null) {
            return false;
        }
        for (InscripcionCurso inscripcion : inscripciones) {
            if (inscripcion.getParticipante().getId() == docente.getId()) {
                return true;
            }
        }
        return false;
    }


    // se usa al eliminar el curso: quita las inscripciones de cada docente
    public void eliminarTodasLasInscripciones() {
        for (InscripcionCurso inscripcion : inscripciones) {
            inscripcion.getParticipante().getInscripciones().remove(inscripcion);
        }
        inscripciones.clear();
    }
}
