package interfaz;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import logica.Articulo;
import logica.CapituloLibro;
import logica.GrupoImpacto;
import logica.IPuntuable;
import logica.Investigador;
import logica.Ponencia;
import logica.Vicedecanato;

/**
 * Ventana de los resultados investigativos (articulos, capitulos de libro y ponencias).
 * Segun el tipo elegido en el combo se muestra un panel con los campos de ese tipo.
 */
public class VentanaResultados extends JFrame {

	private JPanel contentPane;
	private JComboBox<String> cbTipo;

	// Un panel por cada tipo de resultado, todos en la misma posicion
	private JPanel panelArticulo;
	private JPanel panelCapitulo;
	private JPanel panelPonencia;

	// Campos del articulo
	private JTextField txtTituloArt;
	private JTextField txtVolumenArt;
	private JTextField txtNumeroArt;
	private JTextField txtPaginasArt;
	private JTextField txtAnioArt;
	private JComboBox<GrupoImpacto> cbGrupo;

	// Campos del capitulo de libro
	private JTextField txtTituloCap;
	private JTextField txtLibroCap;
	private JTextField txtEditorialCap;
	private JTextField txtIssnCap;
	private JTextField txtVolumenCap;
	private JTextField txtAnioCap;
	private JTextField txtEditoresCap;

	// Campos de la ponencia
	private JTextField txtNombrePon;
	private JTextField txtLugarPon;
	private JTextField txtFechaPon;
	private JTextField txtIsbnPon;

	private JComboBox<String> cbAutor;
	private JLabel lblAutores;
	private JTable tabla;
	private DefaultTableModel modelo;

	private Vicedecanato vicedecanato = Vicedecanato.getInstancia();
	// Resultados del tipo elegido, en el mismo orden que las filas de la tabla
	private ArrayList<IPuntuable> visibles = new ArrayList<IPuntuable>();
	private ArrayList<Investigador> investigadores;
	// Formato en que se escribe la fecha de la ponencia
	private SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");

	public VentanaResultados() {
		setTitle("Resultados investigativos");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 680, 600);
		setResizable(false);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel lblTipo = new JLabel("Tipo de resultado:");
		lblTipo.setBounds(10, 14, 120, 14);
		contentPane.add(lblTipo);

		cbTipo = new JComboBox<String>(new String[] { "Art\u00edculo", "Cap\u00edtulo de libro", "Ponencia" });
		// Al cambiar el tipo se muestra el panel correspondiente y se recarga la tabla
		cbTipo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarPanel();
				cargarTabla();
			}
		});
		cbTipo.setBounds(130, 11, 160, 20);
		contentPane.add(cbTipo);

		crearPanelArticulo();
		crearPanelCapitulo();
		crearPanelPonencia();

		// ---------- Autores ----------
		JLabel lblAutor = new JLabel("Autor:");
		lblAutor.setBounds(10, 165, 60, 14);
		contentPane.add(lblAutor);

		cbAutor = new JComboBox<String>();
		cbAutor.setBounds(70, 162, 220, 20);
		contentPane.add(cbAutor);

		JButton btnAgregarAutor = new JButton("Agregar autor");
		btnAgregarAutor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				IPuntuable r = resultadoSeleccionado();
				if (r == null || cbAutor.getSelectedIndex() == -1) {
					return;
				}
				try {
					investigadores.get(cbAutor.getSelectedIndex()).agregarResultado(r);
					mostrarAutores(r);
				} catch (IllegalArgumentException ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnAgregarAutor.setBounds(296, 161, 130, 23);
		contentPane.add(btnAgregarAutor);

		JButton btnQuitarAutor = new JButton("Quitar autor");
		btnQuitarAutor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				IPuntuable r = resultadoSeleccionado();
				if (r == null || cbAutor.getSelectedIndex() == -1) {
					return;
				}
				try {
					investigadores.get(cbAutor.getSelectedIndex()).eliminarResultado(r);
					mostrarAutores(r);
				} catch (IllegalArgumentException ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnQuitarAutor.setBounds(432, 161, 130, 23);
		contentPane.add(btnQuitarAutor);

		lblAutores = new JLabel("Autores: -");
		lblAutores.setBounds(10, 190, 644, 14);
		contentPane.add(lblAutores);

		// ---------- Botones ----------
		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					IPuntuable r;
					if (cbTipo.getSelectedIndex() == 0) {
						r = crearArticulo(vicedecanato.generarId());
					} else if (cbTipo.getSelectedIndex() == 1) {
						r = crearCapitulo(vicedecanato.generarId());
					} else {
						r = crearPonencia(vicedecanato.generarId());
					}
					vicedecanato.agregarResultado(r);
					cargarTabla();
				} catch (NumberFormatException ex) {
					// Se pone antes porque NumberFormatException tambien es IllegalArgumentException
					JOptionPane.showMessageDialog(null, "Revise los campos num\u00e9ricos.", "Error",
							JOptionPane.ERROR_MESSAGE);
				} catch (IllegalArgumentException ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				} catch (ParseException ex) {
					JOptionPane.showMessageDialog(null, "La fecha debe tener el formato dd/mm/aaaa.", "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnAgregar.setBounds(10, 212, 100, 23);
		contentPane.add(btnAgregar);

		JButton btnModificar = new JButton("Modificar");
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int fila = tabla.getSelectedRow();
				if (fila == -1) {
					JOptionPane.showMessageDialog(null, "Seleccione un resultado de la tabla.");
					return;
				}
				try {
					IPuntuable r = visibles.get(fila);
					// Primero se crea un objeto nuevo con los campos (asi se validan todos)
					// y solo si no hay errores se copian los datos al resultado de verdad.
					// Se usa instanceof para saber de que tipo es el resultado
					if (r instanceof Articulo) {
						Articulo a = (Articulo) r;
						Articulo nuevo = crearArticulo(a.getId());
						a.setTitulo(nuevo.getTitulo());
						a.setVolumen(nuevo.getVolumen());
						a.setNumero(nuevo.getNumero());
						a.setPaginas(nuevo.getPaginas());
						a.setAnioPublicacion(nuevo.getAnioPublicacion());
						a.setGrupoImpacto(nuevo.getGrupoImpacto());
					} else if (r instanceof CapituloLibro) {
						CapituloLibro c = (CapituloLibro) r;
						CapituloLibro nuevo = crearCapitulo(c.getId());
						c.setTitulo(nuevo.getTitulo());
						c.setNombreLibro(nuevo.getNombreLibro());
						c.setEditorial(nuevo.getEditorial());
						c.setIssn(nuevo.getIssn());
						c.setVolumen(nuevo.getVolumen());
						c.setAnio(nuevo.getAnio());
						c.setEditores(nuevo.getEditores());
					} else {
						Ponencia p = (Ponencia) r;
						Ponencia nuevo = crearPonencia(p.getId());
						p.setNombre(nuevo.getNombre());
						p.setLugar(nuevo.getLugar());
						p.setFecha(nuevo.getFecha());
						p.setIsbn(nuevo.getIsbn());
					}
					cargarTabla();
					tabla.setRowSelectionInterval(fila, fila);
					mostrarAutores(r);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Revise los campos num\u00e9ricos.", "Error",
							JOptionPane.ERROR_MESSAGE);
				} catch (IllegalArgumentException ex) {
					JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				} catch (ParseException ex) {
					JOptionPane.showMessageDialog(null, "La fecha debe tener el formato dd/mm/aaaa.", "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnModificar.setBounds(116, 212, 100, 23);
		contentPane.add(btnModificar);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int fila = tabla.getSelectedRow();
				if (fila == -1) {
					JOptionPane.showMessageDialog(null, "Seleccione un resultado de la tabla.");
					return;
				}
				int respuesta = JOptionPane.showConfirmDialog(null, "\u00bfDesea eliminar el resultado?",
						"Confirmar", JOptionPane.YES_NO_OPTION);
				if (respuesta == JOptionPane.YES_OPTION) {
					// la logica tambien lo quita de la lista de cada autor
					vicedecanato.eliminarResultado(visibles.get(fila));
					cargarTabla();
				}
			}
		});
		btnEliminar.setBounds(222, 212, 100, 23);
		contentPane.add(btnEliminar);

		// ---------- Tabla ----------
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 246, 644, 270);
		contentPane.add(scrollPane);

		modelo = new DefaultTableModel(new Object[][] {}, new String[] { "ID", "T\u00edtulo", "Detalle", "Puntos" }) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tabla = new JTable(modelo);
		tabla.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				int fila = tabla.getSelectedRow();
				if (fila != -1) {
					mostrarDatos(visibles.get(fila));
				}
			}
		});
		scrollPane.setViewportView(tabla);

		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnVolver.setBounds(554, 527, 100, 23);
		contentPane.add(btnVolver);

		investigadores = vicedecanato.getInvestigadores();
		for (Investigador i : investigadores) {
			cbAutor.addItem(i.getNombre());
		}
		mostrarPanel();
		cargarTabla();
	}

	// ---------- creacion de los tres paneles ----------

	private void crearPanelArticulo() {
		panelArticulo = new JPanel();
		panelArticulo.setLayout(null);
		panelArticulo.setBounds(10, 40, 644, 115);
		contentPane.add(panelArticulo);

		JLabel lblTitulo = new JLabel("T\u00edtulo:");
		lblTitulo.setBounds(0, 3, 60, 14);
		panelArticulo.add(lblTitulo);
		txtTituloArt = new JTextField();
		txtTituloArt.setBounds(60, 0, 380, 20);
		panelArticulo.add(txtTituloArt);

		JLabel lblVolumen = new JLabel("Volumen:");
		lblVolumen.setBounds(0, 31, 60, 14);
		panelArticulo.add(lblVolumen);
		txtVolumenArt = new JTextField();
		txtVolumenArt.setBounds(60, 28, 60, 20);
		panelArticulo.add(txtVolumenArt);

		JLabel lblNumero = new JLabel("N\u00famero:");
		lblNumero.setBounds(140, 31, 60, 14);
		panelArticulo.add(lblNumero);
		txtNumeroArt = new JTextField();
		txtNumeroArt.setBounds(200, 28, 60, 20);
		panelArticulo.add(txtNumeroArt);

		JLabel lblPaginas = new JLabel("P\u00e1ginas:");
		lblPaginas.setBounds(280, 31, 60, 14);
		panelArticulo.add(lblPaginas);
		txtPaginasArt = new JTextField();
		txtPaginasArt.setBounds(340, 28, 60, 20);
		panelArticulo.add(txtPaginasArt);

		JLabel lblAnio = new JLabel("A\u00f1o:");
		lblAnio.setBounds(0, 59, 60, 14);
		panelArticulo.add(lblAnio);
		txtAnioArt = new JTextField();
		txtAnioArt.setBounds(60, 56, 60, 20);
		panelArticulo.add(txtAnioArt);

		JLabel lblGrupo = new JLabel("Grupo:");
		lblGrupo.setBounds(140, 59, 60, 14);
		panelArticulo.add(lblGrupo);
		cbGrupo = new JComboBox<GrupoImpacto>(GrupoImpacto.values());
		cbGrupo.setBounds(200, 56, 100, 20);
		panelArticulo.add(cbGrupo);
	}

	private void crearPanelCapitulo() {
		panelCapitulo = new JPanel();
		panelCapitulo.setLayout(null);
		panelCapitulo.setBounds(10, 40, 644, 115);
		contentPane.add(panelCapitulo);

		JLabel lblTitulo = new JLabel("T\u00edtulo:");
		lblTitulo.setBounds(0, 3, 70, 14);
		panelCapitulo.add(lblTitulo);
		txtTituloCap = new JTextField();
		txtTituloCap.setBounds(70, 0, 250, 20);
		panelCapitulo.add(txtTituloCap);

		JLabel lblLibro = new JLabel("Libro:");
		lblLibro.setBounds(340, 3, 70, 14);
		panelCapitulo.add(lblLibro);
		txtLibroCap = new JTextField();
		txtLibroCap.setBounds(410, 0, 230, 20);
		panelCapitulo.add(txtLibroCap);

		JLabel lblEditorial = new JLabel("Editorial:");
		lblEditorial.setBounds(0, 31, 70, 14);
		panelCapitulo.add(lblEditorial);
		txtEditorialCap = new JTextField();
		txtEditorialCap.setBounds(70, 28, 250, 20);
		panelCapitulo.add(txtEditorialCap);

		JLabel lblIssn = new JLabel("ISSN:");
		lblIssn.setBounds(340, 31, 70, 14);
		panelCapitulo.add(lblIssn);
		txtIssnCap = new JTextField();
		txtIssnCap.setBounds(410, 28, 100, 20);
		panelCapitulo.add(txtIssnCap);

		JLabel lblVolumen = new JLabel("Volumen:");
		lblVolumen.setBounds(0, 59, 70, 14);
		panelCapitulo.add(lblVolumen);
		txtVolumenCap = new JTextField();
		txtVolumenCap.setBounds(70, 56, 60, 20);
		panelCapitulo.add(txtVolumenCap);

		JLabel lblAnioCap = new JLabel("A\u00f1o:");
		lblAnioCap.setBounds(150, 59, 40, 14);
		panelCapitulo.add(lblAnioCap);
		txtAnioCap = new JTextField();
		txtAnioCap.setBounds(190, 56, 60, 20);
		panelCapitulo.add(txtAnioCap);

		JLabel lblEditores = new JLabel("Editores (separados por coma):");
		lblEditores.setBounds(0, 87, 190, 14);
		panelCapitulo.add(lblEditores);
		txtEditoresCap = new JTextField();
		txtEditoresCap.setBounds(190, 84, 320, 20);
		panelCapitulo.add(txtEditoresCap);
	}

	private void crearPanelPonencia() {
		panelPonencia = new JPanel();
		panelPonencia.setLayout(null);
		panelPonencia.setBounds(10, 40, 644, 115);
		contentPane.add(panelPonencia);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(0, 3, 110, 14);
		panelPonencia.add(lblNombre);
		txtNombrePon = new JTextField();
		txtNombrePon.setBounds(110, 0, 330, 20);
		panelPonencia.add(txtNombrePon);

		JLabel lblLugar = new JLabel("Lugar:");
		lblLugar.setBounds(0, 31, 110, 14);
		panelPonencia.add(lblLugar);
		txtLugarPon = new JTextField();
		txtLugarPon.setBounds(110, 28, 200, 20);
		panelPonencia.add(txtLugarPon);

		JLabel lblFecha = new JLabel("Fecha (dd/mm/aaaa):");
		lblFecha.setBounds(0, 59, 110, 14);
		panelPonencia.add(lblFecha);
		txtFechaPon = new JTextField();
		txtFechaPon.setBounds(110, 56, 100, 20);
		panelPonencia.add(txtFechaPon);

		JLabel lblIsbn = new JLabel("ISBN:");
		lblIsbn.setBounds(0, 87, 110, 14);
		panelPonencia.add(lblIsbn);
		txtIsbnPon = new JTextField();
		txtIsbnPon.setBounds(110, 84, 150, 20);
		panelPonencia.add(txtIsbnPon);
	}

	// Muestra solo el panel del tipo elegido en el combo
	private void mostrarPanel() {
		panelArticulo.setVisible(cbTipo.getSelectedIndex() == 0);
		panelCapitulo.setVisible(cbTipo.getSelectedIndex() == 1);
		panelPonencia.setVisible(cbTipo.getSelectedIndex() == 2);
	}

	// ---------- crear un objeto con los datos de los campos ----------
	// Los constructores de la logica validan cada dato y lanzan IllegalArgumentException

	private Articulo crearArticulo(int id) {
		return new Articulo(id, txtTituloArt.getText(), Integer.parseInt(txtVolumenArt.getText().trim()),
				Integer.parseInt(txtNumeroArt.getText().trim()), Integer.parseInt(txtPaginasArt.getText().trim()),
				Integer.parseInt(txtAnioArt.getText().trim()), (GrupoImpacto) cbGrupo.getSelectedItem());
	}

	private CapituloLibro crearCapitulo(int id) {
		// Los editores se escriben separados por coma y se convierten en una lista
		ArrayList<String> editores = new ArrayList<String>();
		String[] partes = txtEditoresCap.getText().split(",");
		for (String parte : partes) {
			if (!parte.trim().isEmpty()) {
				editores.add(parte.trim());
			}
		}
		return new CapituloLibro(id, txtTituloCap.getText(), txtLibroCap.getText(), txtEditorialCap.getText(),
				txtIssnCap.getText(), Integer.parseInt(txtVolumenCap.getText().trim()),
				Integer.parseInt(txtAnioCap.getText().trim()), editores);
	}

	private Ponencia crearPonencia(int id) throws ParseException {
		formatoFecha.setLenient(false); // no acepta fechas como 31/02/2025
		Date fecha = formatoFecha.parse(txtFechaPon.getText().trim());
		return new Ponencia(id, txtNombrePon.getText(), txtLugarPon.getText(), fecha, txtIsbnPon.getText());
	}

	// ---------- pasar los datos del objeto a los campos ----------

	private void mostrarDatos(IPuntuable r) {
		if (r instanceof Articulo) {
			Articulo a = (Articulo) r;
			txtTituloArt.setText(a.getTitulo());
			txtVolumenArt.setText(String.valueOf(a.getVolumen()));
			txtNumeroArt.setText(String.valueOf(a.getNumero()));
			txtPaginasArt.setText(String.valueOf(a.getPaginas()));
			txtAnioArt.setText(String.valueOf(a.getAnioPublicacion()));
			cbGrupo.setSelectedItem(a.getGrupoImpacto());
		} else if (r instanceof CapituloLibro) {
			CapituloLibro c = (CapituloLibro) r;
			txtTituloCap.setText(c.getTitulo());
			txtLibroCap.setText(c.getNombreLibro());
			txtEditorialCap.setText(c.getEditorial());
			txtIssnCap.setText(c.getIssn());
			txtVolumenCap.setText(String.valueOf(c.getVolumen()));
			txtAnioCap.setText(String.valueOf(c.getAnio()));
			String editores = "";
			for (int i = 0; i < c.getEditores().size(); i++) {
				if (i > 0) {
					editores += ", ";
				}
				editores += c.getEditores().get(i);
			}
			txtEditoresCap.setText(editores);
		} else {
			Ponencia p = (Ponencia) r;
			txtNombrePon.setText(p.getNombre());
			txtLugarPon.setText(p.getLugar());
			txtFechaPon.setText(formatoFecha.format(p.getFecha()));
			txtIsbnPon.setText(p.getIsbn());
		}

		mostrarAutores(r);
	}

	// Los autores son los investigadores que tienen este resultado en su lista
	private void mostrarAutores(IPuntuable r) {
		String autores = "";
		for (Investigador i : vicedecanato.buscarAutores(r)) {
			if (!autores.isEmpty()) {
				autores += ", ";
			}
			autores += i.getNombre();
		}
		if (autores.isEmpty()) {
			autores = "-";
		}
		lblAutores.setText("Autores: " + autores);
	}

	// Devuelve el resultado marcado en la tabla, o avisa si no hay ninguno
	private IPuntuable resultadoSeleccionado() {
		int fila = tabla.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(null, "Seleccione un resultado de la tabla.");
			return null;
		}
		return visibles.get(fila);
	}

	// Llena la tabla solo con los resultados del tipo elegido
	private void cargarTabla() {
		modelo.setRowCount(0);
		visibles.clear();
		for (IPuntuable r : vicedecanato.getResultados()) {
			if (cbTipo.getSelectedIndex() == 0 && r instanceof Articulo) {
				Articulo a = (Articulo) r;
				visibles.add(r);
				modelo.addRow(new Object[] { a.getId(), a.getTitulo(),
						a.getGrupoImpacto() + ", " + a.getAnioPublicacion(), a.calcularPuntos() });
			} else if (cbTipo.getSelectedIndex() == 1 && r instanceof CapituloLibro) {
				CapituloLibro c = (CapituloLibro) r;
				visibles.add(r);
				modelo.addRow(new Object[] { c.getId(), c.getTitulo(), c.getNombreLibro() + ", " + c.getAnio(),
						c.calcularPuntos() });
			} else if (cbTipo.getSelectedIndex() == 2 && r instanceof Ponencia) {
				Ponencia p = (Ponencia) r;
				visibles.add(r);
				modelo.addRow(new Object[] { p.getId(), p.getNombre(), p.getLugar(), p.calcularPuntos() });
			}
		}
		lblAutores.setText("Autores: -");
	}
}
