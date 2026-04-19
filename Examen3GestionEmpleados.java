package exameen3;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.util.List;
import java.util.Vector;

/* * EXPLICACIÓN: Esta clase gestiona la base de datos orientada a objetos (ObjectDB). 
 * A diferencia de MySQL, aquí no usamos SQL puro, sino JPQL y objetos directos.
 */
public class Examen3GestionEmpleados extends JFrame implements ActionListener {

	private static final long serialVersionUID = 202504296L;
	private JPanel contenedor;
	private JButton btnSalir;
	private JButton btnBorrar;
	private JLabel lblMensaje;
	private DefaultTableModel dtmTabla;
	private JTable tabla;
	private JScrollPane scrollPane;
	private Vector<String> columnas;

	// Labels dial l-resumen teht
	private JLabel lblNumeroEmpleados;
	private JLabel lblNumeroEmpleadosValor;
	private JLabel lblTotalSalariosFinales;
	private JLabel lblTotalSalariosFinalesValor;
	private JLabel lblMedia;
	private JLabel lblMediaValor;

	/* * EXPLICACIÓN TÉCNICA (ObjectDB):
	 * emf: Es la fábrica que abre el archivo de base de datos (.odb).
	 * em: Es el manejador (como el "Statement" en MySQL) que permite borrar y buscar.
	 */
	private EntityManagerFactory emf;
	private EntityManager em;

	public Examen3GestionEmpleados() {
		/* PUNTO 2.1: El título debe incluir tu nombre [cite: 95] */
		setTitle("Examen3GestionEmpleados - Maha Laroussi");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 950, 600); 
		
		contenedor = new JPanel();
		contenedor.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contenedor);
		contenedor.setLayout(null);

		lblMensaje = new JLabel("Listado de Empleados");
		lblMensaje.setForeground(new Color(255, 140, 0)); 
		lblMensaje.setFont(new Font("Arial", Font.BOLD, 28));
		lblMensaje.setBounds(20, 20, 400, 40);
		contenedor.add(lblMensaje);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setForeground(new Color(0, 0, 128)); 
		btnBorrar.setFont(new Font("Arial", Font.BOLD, 22));
		btnBorrar.setBounds(650, 20, 130, 45);
		btnBorrar.addActionListener(this);
		contenedor.add(btnBorrar);

		btnSalir = new JButton("Salir");
		btnSalir.setForeground(new Color(0, 0, 128));
		btnSalir.setFont(new Font("Arial", Font.BOLD, 22));
		btnSalir.setBounds(790, 20, 130, 45);
		btnSalir.addActionListener(this);
		contenedor.add(btnSalir);

		columnas = new Vector<String>();
		columnas.add("DNI"); columnas.add("Nombre"); columnas.add("Apellidos");
		columnas.add("Fecha nacimiento"); columnas.add("Antigüedad"); 
		columnas.add("Salario"); columnas.add("Codigo Departam..."); columnas.add("Salario Final");

		dtmTabla = new DefaultTableModel(columnas, 0);
		tabla = new JTable(dtmTabla);
		tabla.setFont(new Font("Arial", Font.BOLD, 16)); 
		tabla.setForeground(new Color(0, 0, 128));
		tabla.setRowHeight(25);
		tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		
		scrollPane = new JScrollPane(tabla);
		scrollPane.setBounds(20, 80, 900, 400);
		contenedor.add(scrollPane);

		/* Etiquetas de resumen según PUNTO 2.3 y 2.4 del examen [cite: 194, 196, 198] */
		lblNumeroEmpleados = new JLabel("Empleados:");
		lblNumeroEmpleados.setForeground(new Color(0, 0, 128));
		lblNumeroEmpleados.setFont(new Font("Arial", Font.BOLD, 22));
		lblNumeroEmpleados.setBounds(20, 500, 130, 40);
		contenedor.add(lblNumeroEmpleados);

		lblNumeroEmpleadosValor = new JLabel("0");
		lblNumeroEmpleadosValor.setForeground(new Color(255, 140, 0));
		lblNumeroEmpleadosValor.setFont(new Font("Arial", Font.BOLD, 22));
		lblNumeroEmpleadosValor.setBounds(155, 500, 40, 40);
		contenedor.add(lblNumeroEmpleadosValor);

		lblTotalSalariosFinales = new JLabel("Total Salarios Finales:");
		lblTotalSalariosFinales.setForeground(new Color(0, 0, 128));
		lblTotalSalariosFinales.setFont(new Font("Arial", Font.BOLD, 22));
		lblTotalSalariosFinales.setBounds(210, 500, 240, 40);
		contenedor.add(lblTotalSalariosFinales);

		lblTotalSalariosFinalesValor = new JLabel("0.0");
		lblTotalSalariosFinalesValor.setForeground(new Color(255, 140, 0));
		lblTotalSalariosFinalesValor.setFont(new Font("Arial", Font.BOLD, 22));
		lblTotalSalariosFinalesValor.setBounds(455, 500, 120, 40);
		contenedor.add(lblTotalSalariosFinalesValor);

		lblMedia = new JLabel("Media Salarios Finales:");
		lblMedia.setForeground(new Color(0, 0, 128));
		lblMedia.setFont(new Font("Arial", Font.BOLD, 22));
		lblMedia.setBounds(590, 500, 250, 40);
		contenedor.add(lblMedia);

		lblMediaValor = new JLabel("0.0");
		lblMediaValor.setForeground(new Color(255, 140, 0));
		lblMediaValor.setFont(new Font("Arial", Font.BOLD, 22));
		lblMediaValor.setBounds(845, 500, 100, 40);
		contenedor.add(lblMediaValor);

		conectarYRefrescar();
	}

	/* * EXPLICACIÓN: Inicia la conexión con el archivo .odb. 
	 * Equivale al DriverManager en MySQL.
	 */
	private void conectarYRefrescar() {////////////////////
		try {
			emf = Persistence.createEntityManagerFactory("objectdb:db/empleados.odb");
			em = emf.createEntityManager();
			actualizarTabla();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error ObjectDB: " + e.getMessage());
		}
	}

	/* * PUNTO 2.3: Método obligatorio para actualizar totales  */
	public void cambiarTotales(List<Empleado> lista) {
	    // --- PUNTO 2.1: Actualización dinámica del mensaje de la interfaz ---
	    // Verificamos si la lista está vacía para informar al usuario de forma coherente
	    if (lista.isEmpty()) {
	        lblMensaje.setText("No hay Empleados"); 
	    } else {
	        lblMensaje.setText("Listado de Empleados"); 
	    }

	    // --- Cálculo de acumulados ---
	    double sumaTotal = 0;
	    
	    // Recorremos la lista de empleados (foreach) para sumar sus salarios individuales
	    for (Empleado e : lista) {
	        // Se utiliza el método propio de la clase Empleado para obtener el salario neto/final
	        sumaTotal += e.calcularSalarioFinal(); 
	    }

	    // --- Actualización de etiquetas (Labels) de resultados ---
	    // Muestra la cantidad total de elementos en la lista
	    lblNumeroEmpleadosValor.setText(String.valueOf(lista.size()));
	    
	    // Muestra la suma de todos los salarios con formato de un decimal
	    lblTotalSalariosFinalesValor.setText(String.format("%.1f", sumaTotal)); 
	    
	    // --- Cálculo y visualización de la media aritmética ---
	    // Usamos un operador ternario para evitar la división por cero si la lista está vacía
	    double media = (lista.size() > 0) ? (sumaTotal / lista.size()) : 0.0; 
	    
	    // Reflejamos el promedio en la interfaz, también con formato de un decimal
	    lblMediaValor.setText(String.format("%.1f", media));
	}

	/* * PUNTO 2.1 y 2.2: Carga los datos y los ordena.  */
	private void actualizarTabla() {
		// --- HAD L-STER HOA LLI KHESSEK Bach tchof d-datos l-jdad ---
		/* EXPLICACIÓN: evictAll y clear sirven para limpiar la caché de ObjectDB 
		 * y que los datos se lean frescos del disco. */
		if (em != null) em.getEntityManagerFactory().getCache().evictAll(); 
		if (em != null) em.clear(); 

		dtmTabla.setRowCount(0);
		
		/* JPQL: SELECT e FROM Empleado e (Trae objetos Empleado completos)  */
		TypedQuery<Empleado> query = em.createQuery("SELECT e FROM Empleado e", Empleado.class);
		List<Empleado> lista = query.getResultList();
		
		/* PUNTO 2.2: Ordenación obligatoria (antigüedad desc, salario desc, dni desc) */
		java.util.Collections.sort(lista);

		for (Empleado e : lista) {
			/* Lógica de negocio: Salario con trienios  */
			double sFinal = e.calcularSalarioFinal(); 
			Object[] fila = { e.getDni(), e.getNombre(), e.getApellidos(), 
					e.getFechanacimiento().toString(), e.getAntiguedad(), 
					e.getSalario(), e.getCodigoDepartamento(), sFinal };
			dtmTabla.addRow(fila);
		}

		/* LLAMADA OBLIGATORIA AL MÉTODO DE TOTALES  */
		cambiarTotales(lista);
	}

	@Override
	public void actionPerformed(ActionEvent ev) {//////////////logica de los botones 
		/* PUNTO 1.5: Botón Salir con cierre de fábrica de persistencia */
		if (ev.getSource() == btnSalir) {
			if (em != null) em.close();
			if (emf != null) emf.close();
			dispose();
		} 
		/* PUNTO 2.2: Borrado en Base de Datos de Objetos  */////////////////////////
		else if (ev.getSource() == btnBorrar) {
			int filaSeleccionada = tabla.getSelectedRow();
			/* Control de error: si no hay selección   */////////////////
			if (filaSeleccionada == -1) {
				JOptionPane.showMessageDialog(this, "Error. Debe seleccionar una fila para Borrar"); 
				return;
			}
			
			String dni = dtmTabla.getValueAt(filaSeleccionada, 0).toString();
			try {
				/* IMPORTANTE: En ObjectDB las modificaciones SIEMPRE van en una Transacción */////////////////////
				em.getTransaction().begin();
				
				Query q = em.createQuery("DELETE FROM Empleado e WHERE e.dni = :dni");
				q.setParameter("dni", dni);
				int borrados = q.executeUpdate();
				
				em.getTransaction().commit(); // Guardar cambios permanentemente////////////////////////////////
				
				if (borrados > 0) {////////////////////////////////
					JOptionPane.showMessageDialog(this, "Empleado eliminado.");
					actualizarTabla(); // Refrescar visualmente y recalcular totales////////////////////
				}
			} catch (Exception e) {
				/* Si algo falla, deshacemos los cambios para no corromper la BD *////////////////////////////
				if (em.getTransaction().isActive()) em.getTransaction().rollback();
				JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
			}
		}
	}

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				new Examen3GestionEmpleados().setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}
}