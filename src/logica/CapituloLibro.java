package logica;

import java.time.Year;
import java.util.ArrayList;

public class CapituloLibro implements IPuntuable{
	private int id;
	private String titulo;
	private ArrayList<String> editores = new ArrayList<>();
	private String editorial;
	private String issn;
	private String nombreLibro;
	private int volumen;
	private int anio;
	
	
	public CapituloLibro(int id, String titulo, String nombreLibro, String editorial, String issn, int volumen,
			int anio, ArrayList<String> editores) {
		setId(id);
		setTitulo(titulo);
		setNombreLibro(nombreLibro);
		setEditorial(editorial);
		setIssn(issn);
		setVolumen(volumen);
		setAnio(anio);
		setEditores(editores);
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
	 
		
		public String getTitulo() {
			return titulo;
		}
	 
		public void setTitulo(String titulo) {
			if (titulo == null || titulo.trim().isEmpty()) {
				throw new IllegalArgumentException("El t\u00edtulo no puede ser nulo ni vac\u00edo.");
			}
			if (titulo.trim().length() > 150) {
				throw new IllegalArgumentException("El t\u00edtulo no puede superar los 150 caracteres.");
			}
			this.titulo = titulo.trim();
		}
	 
		
		public ArrayList<String> getEditores() {
			return editores;
		}
	 
		public void setEditores(ArrayList<String> editores) {
			if (editores == null) {
				throw new IllegalArgumentException("La lista de editores no puede ser nula.");
			}
			ArrayList<String> copia = new ArrayList<>();
			for (String editor : editores) {
				if (editor == null || editor.trim().isEmpty()) {
					throw new IllegalArgumentException("Los editores no pueden ser nulos ni vac\u00edos.");
				}
				copia.add(editor.trim());
			}
			if (copia.isEmpty()) {
				throw new IllegalArgumentException("El cap\u00edtulo debe tener al menos un editor.");
			}
			this.editores = copia;
		}
	 
		
		public String getEditorial() {
			return editorial;
		}
	 
		public void setEditorial(String editorial) {
			if (editorial == null || editorial.trim().isEmpty()) {
				throw new IllegalArgumentException("La editorial no puede ser nula ni vac\u00eda.");
			}
			if (editorial.trim().length() > 100) {
				throw new IllegalArgumentException("La editorial no puede superar los 100 caracteres.");
			}
			this.editorial = editorial.trim();
		}
	 
		
		public String getIssn() {
			return issn;
		}
	 
		public void setIssn(String issn) {
			if (issn == null || issn.trim().isEmpty()) {
				throw new IllegalArgumentException("El ISSN no puede ser nulo ni vac\u00edo.");
			}
			String limpio = issn.replaceAll("[-\\s]", "").toUpperCase();
			if (!limpio.matches("\\d{7}[\\dX]")) {
				throw new IllegalArgumentException("El ISSN debe tener 8 caracteres: 7 d\u00edgitos y un d\u00edgito de control (0-9 o X).");
			}
			if (!esIssnValido(limpio)) {
				throw new IllegalArgumentException("El d\u00edgito de control del ISSN no es v\u00e1lido.");
			}
			this.issn = limpio.substring(0, 4) + "-" + limpio.substring(4);
		}
	 
		
		public String getNombreLibro() {
			return nombreLibro;
		}
	 
		public void setNombreLibro(String nombreLibro) {
			if (nombreLibro == null || nombreLibro.trim().isEmpty()) {
				throw new IllegalArgumentException("El nombre del libro no puede ser nulo ni vac\u00edo.");
			}
			if (nombreLibro.trim().length() > 150) {
				throw new IllegalArgumentException("El nombre del libro no puede superar los 150 caracteres.");
			}
			this.nombreLibro = nombreLibro.trim();
		}
	 
		
		public int getVolumen() {
			return volumen;
		}
	 
		public void setVolumen(int volumen) {
			if (volumen <= 0) {
				throw new IllegalArgumentException("El volumen debe ser un entero positivo.");
			}
			this.volumen = volumen;
		}
	 
		
		@Override
		public int getAnio() {
			return anio;
		}
	 
		public void setAnio(int anio) {
			int anioActual = Year.now().getValue();
			if (anio < 1900 || anio > anioActual) {
				throw new IllegalArgumentException("El a\u00f1o debe estar entre 1900 y " + anioActual + ".");
			}
			this.anio = anio;
		}
	 
		
		private boolean esIssnValido(String s) {
			int suma = 0;
			for (int i = 0; i < 7; i++) {
				suma += (s.charAt(i) - '0') * (8 - i);
			}
			int resto = suma % 11;
			int control = (resto == 0) ? 0 : 11 - resto;
			char esperado = (control == 10) ? 'X' : (char) ('0' + control);
			return s.charAt(7) == esperado;
		}
	
	
	@Override
	public int calcularPuntos() {
		return 3;
	}

	
}
