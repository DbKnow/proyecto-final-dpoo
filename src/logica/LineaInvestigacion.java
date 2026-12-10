package logica;

import java.util.ArrayList;

public class LineaInvestigacion {
	private int id;
	private String nombre;
	private Docente responsable;
	private ArrayList<Participacion> participaciones= new ArrayList<>();
	
	
	public LineaInvestigacion(int id, String nombre, Docente responsable) {
	    setId(id);
	    setNombre(nombre);
	    setResponsable(responsable);
	}
	
	
		public int getId() {
			return id;
		}
	 
		public void setId(int id) {
			if (id <= 0) {
				throw new IllegalArgumentException("El id debe ser un entero positivo.");
			}
			this.id = id;
		}
	 
		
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
	 
		
		public Docente getResponsable() {
			return responsable;
		}
	 
		public void setResponsable(Docente responsable) {
			if (responsable == null) {
				throw new IllegalArgumentException("El responsable no puede ser nulo.");
			}
			this.responsable = responsable;
		}
	 
		
		public ArrayList<Participacion> getParticipaciones() {
			return participaciones;
		}
	 
		public void setParticipaciones(ArrayList<Participacion> participaciones) {
			if (participaciones == null) {
				throw new IllegalArgumentException("La lista de participaciones no puede ser nula.");
			}
			if (participaciones.contains(null)) {
				throw new IllegalArgumentException("La lista de participaciones no puede contener elementos nulos.");
			}
			this.participaciones = new ArrayList<>(participaciones);
		}
	
	
		public void agregarParticipacion(Investigador i, String tema) {
		    if (i == null) {
		        throw new IllegalArgumentException("El investigador no puede ser nulo.");
		    }

		    if (tema == null || tema.trim().isEmpty()) {
		        throw new IllegalArgumentException("El tema no puede ser nulo ni vac\u00edo.");
		    }

		    for (Participacion participacion : participaciones) {
		        if (participacion.getInvestigador().getId() == i.getId()) {
		            throw new IllegalArgumentException("El investigador ya participa en esta l\u00ednea.");
		        }
		    }

		    Participacion participacion = new Participacion(
		        Vicedecanato.getInstancia().generarId(), i, tema
		    );

		    participaciones.add(participacion);
		}
	
		public void eliminarParticipacion(Investigador i) {
		    if (i == null) {
		        throw new IllegalArgumentException("El investigador no puede ser nulo.");
		    }

		    Participacion participacionEliminar = null;

		    for (Participacion participacion : participaciones) {
		        if (participacion.getInvestigador().getId() == i.getId()) {
		            participacionEliminar = participacion;
		            break;
		        }
		    }

		    if (participacionEliminar == null) {
		        throw new IllegalArgumentException("El investigador no participa en esta l\u00ednea.");
		    }

		    participaciones.remove(participacionEliminar);
		}
		
		
		public void modificarTema(Investigador i, String tema) {
		    Participacion p = buscarParticipacion(i);
		    if (p == null) {
		        throw new IllegalArgumentException("El investigador no participa en esta l\u00ednea.");
		    }
		    p.setTema(tema);
		}
		
		
		public Participacion buscarParticipacion(Investigador i) {
		    if (i == null) {
		        return null;
		    }
		    for (Participacion participacion : participaciones) {
		        if (participacion.getInvestigador().getId() == i.getId()) {
		            return participacion;
		        }
		    }
		    return null;
		}
		
		
		public boolean participa(Investigador i) {
		    return buscarParticipacion(i) != null;
		}
	
	
		public ArrayList<IPuntuable> obtenerResultados() {
		    ArrayList<IPuntuable> lista = new ArrayList<IPuntuable>();
		    for (IPuntuable r : responsable.getResultados()) {
		        if (!lista.contains(r)) {
		            lista.add(r);
		        }
		    }
		    for (Participacion p : participaciones) {
		        for (IPuntuable r : p.getInvestigador().getResultados()) {
		            if (!lista.contains(r)) {
		                lista.add(r);
		            }
		        }
		    }
		    return lista;
		}


		public int contarProduccion() {
		    return obtenerResultados().size();
		}


		public int calcularPuntajeLinea() {
		    int total = 0;
		    for (IPuntuable r : obtenerResultados()) {
		        total += r.calcularPuntos();
		    }
		public int calcularPuntajeLinea(){
		    ArrayList<IPuntuable> contados = new ArrayList<IPuntuable>();
		    int total = 0;

		    for (IPuntuable r : responsable.getResultados()) {
		        contados.add(r);
		        total += r.calcularPuntos();
		    }

		    for (Participacion p : participaciones) {
		        for (IPuntuable r : p.getInvestigador().getResultados()) {
		            if (!contados.contains(r)) {
		                contados.add(r);
		                total += r.calcularPuntos();
		            }
		        }
		    }

		    return total;
		}
}
