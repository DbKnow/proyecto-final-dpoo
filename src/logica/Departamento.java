package logica;

import java.util.ArrayList;
import java.util.List;

public class Departamento {

    private int id;
    private String nombre;
    private ArrayList<Docente> docentes = new ArrayList<>();


    public Departamento(int id, String nombre) {
        setId(id);
        setNombre(nombre);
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


    // ---------- nombre ----------
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo ni vac\u00edo.");
        }
        if (nombre.trim().length() > 100) {
            throw new IllegalArgumentException("El nombre no puede superar los 100 caracteres.");
        }
        this.nombre = nombre.trim();
    }


    // ---------- docentes ----------
    public List<Docente> getDocentes() {
        return docentes;
    }

    public void setDocentes(List<Docente> docentes) {
        if (docentes == null) {
            throw new IllegalArgumentException("La lista de docentes no puede ser nula.");
        }
        if (docentes.contains(null)) {
            throw new IllegalArgumentException("La lista de docentes no puede contener elementos nulos.");
        }
        this.docentes = new ArrayList<>(docentes);
    }


    public void agregarDocente(Docente docente) {
        if (docente == null) {
            throw new IllegalArgumentException("El docente no puede ser nulo.");
        }

        boolean existe = false;

        for (Docente d : docentes) {
            if (d.getId() == docente.getId()) {
                existe = true;
            }
        }

        if (existe) {
            throw new IllegalArgumentException("El docente ya pertenece a este departamento.");
        }

        docentes.add(docente);
    }


    public void eliminarDocente(Docente docente) {
        if (docente == null) {
            throw new IllegalArgumentException("El docente no puede ser nulo.");
        }

        boolean eliminado = false;

        for (int i = 0; i < docentes.size(); i++) {
            if (docentes.get(i).getId() == docente.getId()) {
                docentes.remove(i);
                eliminado = true;
                break;
            }
        }

        if (!eliminado) {
            throw new IllegalArgumentException("El docente no pertenece a este departamento.");
        }
    }


    // puntaje del departamento en un anio: suma de los puntajes de sus docentes
    public int calcularPuntaje(int anio) {
        int total = 0;
        for (Docente d : docentes) {
            total += d.calcularPuntaje(anio);
        }
        return total;
    }


    // cursos de ese anio cuyo responsable es un docente del departamento
    public int contarCursosImpartidos(int anio, List<CursoPosgrado> cursos) {
        int total = 0;
        for (CursoPosgrado c : cursos) {
            if (c.getAnio() == anio && docentes.contains(c.getResponsable())) {
                total++;
            }
        }
        return total;
    }


    // inscripciones de los docentes del departamento en cursos de ese anio
    public int contarCursosRecibidos(int anio) {
        int total = 0;
        for (Docente d : docentes) {
            for (InscripcionCurso i : d.getInscripciones()) {
                if (i.getCurso().getAnio() == anio) {
                    total++;
                }
            }
        }
        return total;
    }


    public int calcularCreditosObtenidos(int anio) {
        int total = 0;
        for (Docente d : docentes) {
            total += d.getCreditosObtenidos(anio);
        }
        return total;
    }
}
