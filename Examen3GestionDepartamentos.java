package exameen3;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Vector;

public class Examen3GestionDepartamentos extends JFrame implements ActionListener {

	private static final long serialVersionUID = 202504295L;

	private JPanel contenedor;
	private JButton btnSalir;
	private JButton btnInsertar;
	private JButton btnBorrar;

	private JLabel lblDNI;
	private JLabel lblNombre;
	private JLabel lblFechaNacimiento;
	private JLabel lblAntiguedad;
	private JTextField txtDNI;
	private JTextField txtNombre;

	private JTextField txtAntiguedad;
	private JLabel lblDepartamento;

	private DefaultTableModel dtmTabla;
	private JTable tabla;

	private JScrollPane scrollPane;
	private JComboBox<String> cmbDepartamentoNombre;

	private Vector<String> columnas;
	private Vector<Vector<String>> datosTabla;

	private JLabel lblTotalSalariosFinales;
	private JLabel lblBalanceValor;

	private JLabel lblComboDepartamentos;

	private JLabel lblBalance;
	private JTextField txtSalario;

	private JLabel lblSalario;
	private JLabel lblNumeroEmpleados;
	private JLabel lblNumeroEmpleadosValor;
	private JLabel lblTotalSalariosFinalesValor;

	private JTextField txtDia;
	private JTextField txtMes;
	private JTextField txtAño;
	private JLabel lblApellidos;
	private JTextField txtApellidos;

	private ArrayList<Departamento> lstDepartamentos = new ArrayList<Departamento>();
	private ArrayList<Empleado> lstEmpleados = new ArrayList<Empleado>();
	private TableRowSorter<TableModel> metodoOrdenacion;
	private Connection conexion = null;
	private Statement st = null;
	private ResultSet rs = null, rs2 = null;
	private String consulta = "";///////////////////////////

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Examen3GestionDepartamentos frame = new Examen3GestionDepartamentos();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Examen3GestionDepartamentos() {
		setForeground(new Color(0, 0, 128));
		setFont(new Font("Arial", Font.BOLD, 20));
		setResizable(false);
		setTitle("Examen3GestionDepartamentos - Maha Laroussi");

		setBounds(100, 100, 797, 688);
		contenedor = new JPanel();
		contenedor.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contenedor);
		contenedor.setLayout(null);

		lblDNI = new JLabel("DNI:");
		lblDNI.setForeground(new Color(0, 0, 128));
		lblDNI.setFont(new Font("Arial", Font.BOLD, 24));
		lblDNI.setBounds(43, 112, 128, 40);
		contenedor.add(lblDNI);

		txtDNI = new JTextField();
		txtDNI.setColumns(10);
		txtDNI.setForeground(new Color(0, 0, 128));
		txtDNI.setFont(new Font("Arial", Font.BOLD, 24));
		txtDNI.setSize(400, 40);
		txtDNI.setLocation(177, 114);
		contenedor.add(txtDNI);

		lblNombre = new JLabel("Nombre:");
		lblNombre.setForeground(new Color(0, 0, 128));
		lblNombre.setFont(new Font("Arial", Font.BOLD, 24));
		lblNombre.setLocation(43, 162);
		lblNombre.setSize(115, 40);
		contenedor.add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setForeground(new Color(0, 0, 128));
		txtNombre.setFont(new Font("Arial", Font.BOLD, 24));
		txtNombre.setLocation(177, 165);
		txtNombre.setSize(400, 40);
		contenedor.add(txtNombre);
		txtNombre.setColumns(10);

		lblApellidos = new JLabel("Apellidos:");
		lblApellidos.setForeground(new Color(0, 0, 128));
		lblApellidos.setFont(new Font("Arial", Font.BOLD, 24));
		lblApellidos.setBounds(43, 213, 128, 40);
		contenedor.add(lblApellidos);

		txtApellidos = new JTextField();
		txtApellidos.setForeground(new Color(0, 0, 128));
		txtApellidos.setFont(new Font("Arial", Font.BOLD, 24));
		txtApellidos.setColumns(10);
		txtApellidos.setBounds(177, 216, 400, 40);
		contenedor.add(txtApellidos);

		lblFechaNacimiento = new JLabel("Fecha Nacimiento:");
		lblFechaNacimiento.setForeground(new Color(0, 0, 128));
		lblFechaNacimiento.setFont(new Font("Arial", Font.BOLD, 24));
		lblFechaNacimiento.setBounds(43, 267, 265, 40);
		contenedor.add(lblFechaNacimiento);

		txtDia = new JTextField();
		txtDia.setForeground(new Color(0, 0, 128));
		txtDia.setFont(new Font("Arial", Font.BOLD, 24));
		txtDia.setText("1");
		txtDia.setHorizontalAlignment(SwingConstants.RIGHT);
		txtDia.setColumns(2);
		txtDia.setBounds(349, 267, 39, 40);
		contenedor.add(txtDia);

		JLabel lbl1 = new JLabel("/");
		lbl1.setForeground(new Color(0, 0, 128));
		lbl1.setFont(new Font("Arial", Font.BOLD, 24));
		lbl1.setBounds(409, 267, 16, 40);
		contenedor.add(lbl1);

		txtMes = new JTextField();
		txtMes.setForeground(new Color(0, 0, 128));
		txtMes.setFont(new Font("Arial", Font.BOLD, 24));
		txtMes.setText("1");
		txtMes.setHorizontalAlignment(SwingConstants.RIGHT);
		txtMes.setColumns(2);
		txtMes.setBounds(435, 267, 36, 40);
		contenedor.add(txtMes);

		JLabel lbl2 = new JLabel("/");
		lbl2.setForeground(new Color(0, 0, 128));
		lbl2.setFont(new Font("Arial", Font.BOLD, 24));
		lbl2.setBounds(481, 267, 16, 40);
		contenedor.add(lbl2);

		txtAño = new JTextField();
		txtAño.setForeground(new Color(0, 0, 128));
		txtAño.setFont(new Font("Arial", Font.BOLD, 24));
		txtAño.setText("2025");
		txtAño.setHorizontalAlignment(SwingConstants.RIGHT);
		txtAño.setColumns(4);
		txtAño.setBounds(508, 267, 69, 40);
		contenedor.add(txtAño);

		lblAntiguedad = new JLabel("Antigüedad (en años):");
		lblAntiguedad.setForeground(new Color(0, 0, 128));
		lblAntiguedad.setFont(new Font("Arial", Font.BOLD, 24));
		lblAntiguedad.setLocation(44, 326);
		lblAntiguedad.setSize(265, 40);
		contenedor.add(lblAntiguedad);

		txtAntiguedad = new JTextField();
		txtAntiguedad.setHorizontalAlignment(SwingConstants.RIGHT);
		txtAntiguedad.setText("0");
		txtAntiguedad.setForeground(new Color(0, 0, 128));
		txtAntiguedad.setFont(new Font("Arial", Font.BOLD, 24));
		txtAntiguedad.setLocation(349, 326);
		txtAntiguedad.setSize(69, 40);
		contenedor.add(txtAntiguedad);
		txtAntiguedad.setColumns(10);

		lblSalario = new JLabel("Salario Base:");
		lblSalario.setForeground(new Color(0, 0, 128));
		lblSalario.setFont(new Font("Arial", Font.BOLD, 24));
		lblSalario.setBounds(44, 374, 195, 40);
		contenedor.add(lblSalario);

		txtSalario = new JTextField();
		txtSalario.setHorizontalAlignment(SwingConstants.RIGHT);
		txtSalario.setText("0.0");
		txtSalario.setForeground(new Color(0, 0, 128));
		txtSalario.setFont(new Font("Arial", Font.BOLD, 24));
		txtSalario.setColumns(10);
		txtSalario.setBounds(349, 377, 128, 40);
		contenedor.add(txtSalario);

		btnInsertar = new JButton("Insertar");
		btnInsertar.setForeground(new Color(0, 0, 128));
		btnInsertar.setFont(new Font("Arial", Font.BOLD, 24));
		btnInsertar.setSize(128, 40);
		btnInsertar.setLocation(600, 112);
		btnInsertar.addActionListener(this);///////////////////////////
		contenedor.add(btnInsertar);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setForeground(new Color(0, 0, 128));
		btnBorrar.setFont(new Font("Arial", Font.BOLD, 24));
		btnBorrar.setLocation(600, 163);
		btnBorrar.setSize(128, 40);
		btnBorrar.addActionListener(this);////////////////////////////
		contenedor.add(btnBorrar);

		btnSalir = new JButton("Salir");
		btnSalir.setForeground(new Color(0, 0, 128));
		btnSalir.setFont(new Font("Arial", Font.BOLD, 24));
		btnSalir.setLocation(600, 261);
		btnSalir.setSize(128, 40);
		btnSalir.addActionListener(this);//////////////
		contenedor.add(btnSalir);

		lblDepartamento = new JLabel("No hay un Departamento Seleccionado");
		lblDepartamento.setForeground(new Color(0, 128, 128));
		lblDepartamento.setFont(new Font("Arial", Font.BOLD, 24));
		lblDepartamento.setHorizontalAlignment(SwingConstants.CENTER);
		lblDepartamento.setLocation(10, 61);
		lblDepartamento.setSize(761, 40);
		contenedor.add(lblDepartamento);

		lblComboDepartamentos = new JLabel("Departamento:");
		lblComboDepartamentos.setForeground(new Color(0, 0, 128));
		lblComboDepartamentos.setFont(new Font("Arial", Font.BOLD, 24));
		lblComboDepartamentos.setBounds(43, 11, 187, 40);
		contenedor.add(lblComboDepartamentos);

		lblBalanceValor = new JLabel("0.0");
		lblBalanceValor.setHorizontalAlignment(SwingConstants.RIGHT);
		lblBalanceValor.setForeground(new Color(255, 128, 0));
		lblBalanceValor.setFont(new Font("Arial", Font.BOLD, 24));
		lblBalanceValor.setBounds(651, 605, 120, 40);
		contenedor.add(lblBalanceValor);

		lblBalance = new JLabel("Balance:");
		lblBalance.setHorizontalAlignment(SwingConstants.RIGHT);
		lblBalance.setForeground(new Color(0, 0, 128));
		lblBalance.setFont(new Font("Arial", Font.BOLD, 24));
		lblBalance.setBounds(537, 605, 98, 40);
		contenedor.add(lblBalance);

		cmbDepartamentoNombre = new JComboBox<String>();
		cmbDepartamentoNombre.setForeground(new Color(0, 0, 128));
		cmbDepartamentoNombre.setFont(new Font("Arial", Font.BOLD, 20));
		cmbDepartamentoNombre.setBounds(240, 15, 337, 38);
		cmbDepartamentoNombre.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				if (tabla != null)
					tabla.clearSelection();
				actualizarTotales();
			}
		});
		contenedor.add(cmbDepartamentoNombre);

		lblNumeroEmpleados = new JLabel("Empleados:");
		lblNumeroEmpleados.setHorizontalAlignment(SwingConstants.LEFT);
		lblNumeroEmpleados.setForeground(new Color(0, 0, 128));
		lblNumeroEmpleados.setFont(new Font("Arial", Font.BOLD, 24));
		lblNumeroEmpleados.setBounds(10, 605, 139, 40);
		contenedor.add(lblNumeroEmpleados);

		lblNumeroEmpleadosValor = new JLabel("0");
		lblNumeroEmpleadosValor.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNumeroEmpleadosValor.setForeground(new Color(255, 128, 0));
		lblNumeroEmpleadosValor.setFont(new Font("Arial", Font.BOLD, 24));
		lblNumeroEmpleadosValor.setBounds(140, 605, 47, 40);
		contenedor.add(lblNumeroEmpleadosValor);

		lblTotalSalariosFinales = new JLabel("Total Salarios Finales:");
		lblTotalSalariosFinales.setHorizontalAlignment(SwingConstants.LEFT);
		lblTotalSalariosFinales.setForeground(new Color(0, 0, 128));
		lblTotalSalariosFinales.setFont(new Font("Arial", Font.BOLD, 22));
		lblTotalSalariosFinales.setBounds(199, 605, 226, 40);
		contenedor.add(lblTotalSalariosFinales);

		lblTotalSalariosFinalesValor = new JLabel("0.0");
		lblTotalSalariosFinalesValor.setHorizontalAlignment(SwingConstants.RIGHT);
		lblTotalSalariosFinalesValor.setForeground(new Color(255, 128, 0));
		lblTotalSalariosFinalesValor.setFont(new Font("Arial", Font.BOLD, 24));
		lblTotalSalariosFinalesValor.setBounds(429, 605, 98, 40);
		contenedor.add(lblTotalSalariosFinalesValor);

		columnas = new Vector<String>();
		columnas.add("Dni");
		columnas.add("Nombre");
		columnas.add("Apellidos");
		columnas.add("Fecha Nacimiento");
		columnas.add("Antigüedad");
		columnas.add("Salario Base");
		columnas.add("Codigo Departamento");
		columnas.add("Salario Final");

		datosTabla = new Vector<Vector<String>>();

		dtmTabla = new DefaultTableModel(datosTabla, columnas) {

			private static final long serialVersionUID = -750435852980059791L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tabla = new JTable(dtmTabla);
		tabla.setFont(new Font("Arial", Font.BOLD, 20));
		tabla.setForeground(new Color(0, 0, 128));
		tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tabla.setRowHeight(30);

		ListSelectionModel selectionModel = tabla.getSelectionModel();
		selectionModel.addListSelectionListener(new ListSelectionListener() {

			public void valueChanged(ListSelectionEvent e) {
				// Al seleccionar una fila en la tabla, rellenamos los JTextfields con los datos
				// correspondientes
				if (tabla.getSelectedRow() != -1) {
					int fila = tabla.getSelectedRow();
					txtDNI.setText("" + tabla.getValueAt(fila, 0));
					txtNombre.setText("" + tabla.getValueAt(fila, 1));
					txtApellidos.setText("" + tabla.getValueAt(fila, 2));
					String[] fechaPartes = tabla.getValueAt(fila, 3).toString().split("/");
					txtDia.setText(fechaPartes[0]);
					txtMes.setText(fechaPartes[1]);
					txtAño.setText(fechaPartes[2]);
					txtAntiguedad.setText("" + tabla.getValueAt(fila, 4));
					txtSalario.setText("" + tabla.getValueAt(fila, 5));
				}
			}
		});

		metodoOrdenacion = new TableRowSorter<TableModel>(dtmTabla);
		tabla.setRowSorter(metodoOrdenacion);

		scrollPane = new JScrollPane(tabla);
		scrollPane.setBounds(10, 425, 761, 169);
		contenedor.add(scrollPane);

		cargarDatos();/////////////////////////
	}

	public void actualizarTotales() {
		// Este método refresca la tabla según el departamento y recalcula las estadísticas de la barra inferior
		int contador = 0;
		double sueldosFinales = 0.0;
		double balance = 0.0;
		Departamento d = lstDepartamentos.get(cmbDepartamentoNombre.getSelectedIndex());

		lblDepartamento
				.setText(d.getNombreDepartamento() + " (" + d.getFundacion() + ") - " + d.getGastosAnuales() + "€");
		dtmTabla.setRowCount(0); // Borramos filas actuales de la tabla////////////////////////////////////////////////////

		// Iteramos la lista de empleados para buscar los que pertenecen al departamento seleccionado
		for (Empleado e : lstEmpleados) {
			if (d.getCodigoDepartamento() == e.getCodigoDepartamento()) {
				dtmTabla.addRow(new Object[] { e.getDni(), e.getNombre(), e.getApellidos(),
						e.getFechanacimiento().toString(), e.getAntiguedad(), e.getSalario(), e.getCodigoDepartamento(),
						e.calcularSalarioFinal() });
				contador++;
				sueldosFinales += e.calcularSalarioFinal();
			}
		}
		// Realizamos el cálculo matemático del balance restando el total de salarios
		// finales calculados al presupuesto (gastos anuales) del departamento.
		balance = d.getGastosAnuales() - sueldosFinales;
		// Actualizamos los JLabels con formato de moneda (dos decimales).
		lblNumeroEmpleadosValor.setText("" + contador);
		lblTotalSalariosFinalesValor.setText(String.format("%.2f", sueldosFinales));
		lblBalanceValor.setText(String.format("%.2f", balance));
	}

	public void cargarDatos() {
		// Inicializamos la conexión a MySQL y cargamos los datos iniciales de la base de datos
		try { /////////////////////////////////////////////////////////////////////////////////////////////
			conexion = DriverManager.getConnection("jdbc:mysql://localhost/examen3basedatos", "root", "");///////////////////////////////
			// Creamos un Statement con propiedades específicas:
				// ResultSet.TYPE_SCROLL_INSENSITIVE: Permite mover el cursor del ResultSet en ambas direcciones (atrás y adelante) 
				//y no es sensible a los cambios realizados en la base de datos por otros.
				// ResultSet.CONCUR_READ_ONLY: Indica que el ResultSet es de solo lectura; no se pueden modificar datos a través de él.
			st = conexion.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);

			// Primero cargamos los departamentos para popular el ComboBox///////////////////////////////////////////////////////////
			rs = st.executeQuery("SELECT * FROM departamentos;");
			while (rs.next()) {
				Departamento d = new Departamento(rs.getInt("codigoDepartamento"), rs.getString("nombreDepartamento"),
						rs.getInt("fundacion"), rs.getDouble("gastosAnuales"));
				lstDepartamentos.add(d);
				cmbDepartamentoNombre.addItem(d.getNombreDepartamento());
			}
			rs.close();

			// Luego cargamos los empleados y los guardamos en nuestra lista local////////////////////////////////////////////////////////////////////
			rs2 = st.executeQuery("SELECT * FROM empleados;");
			while (rs2.next()) {
				Empleado e = new Empleado(rs2.getString("dni"), rs2.getString("nombre"), rs2.getString("apellidos"),
						new Fecha(rs2.getString("fechanacimiento")), rs2.getInt("antiguedad"), rs2.getDouble("salario"),
						rs2.getInt("codigoDepartamento"));
				lstEmpleados.add(e);
			}
			rs2.close();
			actualizarTotales(); // Refrescamos la vista tras cargar los datos/////////////////////////////
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void actionPerformed(ActionEvent ae) {
		Object o = ae.getSource();

		// Bloque de inserción: gestiona la entrada de datos, validación y persistencia
		if (o == btnInsertar) {
			try {
				String dni = txtDNI.getText();
				String nombre = txtNombre.getText();
				String apellido = txtApellidos.getText();

				// Creamos objeto Fecha a partir de los JTextfields de día, mes y año////////////////////////////////////////
				Fecha fn = new Fecha(Integer.parseInt(txtDia.getText()), Integer.parseInt(txtMes.getText()),
						Integer.parseInt(txtAño.getText()));
				int anti = Integer.parseInt(txtAntiguedad.getText());
				double salario = Double.parseDouble(txtSalario.getText());
				int id = lstDepartamentos.get(cmbDepartamentoNombre.getSelectedIndex()).getCodigoDepartamento();

				// Comprobamos si el DNI ya existe en nuestra lista local para evitar duplicados
				boolean existe = false;
				for (Empleado e : lstEmpleados) {
					if (e.getDni().equals(dni)) {
						existe = true;
						break;
					}
				}

				if (existe) {////////////////////////////////////////////
					JOptionPane.showMessageDialog(this, "Error Clave Duplicada. Ya existe un registro con esa clave.");
				} else {
					// Realizamos el insert en MySQL y actualizamos la lista local//////////////////////////////////////////////
					consulta = "INSERT INTO empleados VALUES ('" + dni + "', '" + nombre + "', '" + apellido + "', '"
							+ fn.toString() + "', " + anti + ", " + salario + ", " + id + ");";
					st.executeUpdate(consulta);
					lstEmpleados.add(new Empleado(dni, nombre, apellido, fn, anti, salario, id));
					actualizarTotales();////
					JOptionPane.showMessageDialog(this, "Empleado Insertado correctamente.");//////////////////////////////////
				}
			} catch (NumberFormatException nfe) {
				// Controlamos errores al introducir datos que no son numéricos
				JOptionPane.showMessageDialog(this, "Error: Formato de número inválido.");
			} catch (SQLException e) {
				// Manejamos errores específicos de la base de datos (por ejemplo,clave duplicada 1062)
				if (e.getErrorCode() == 1062)///////////////////////////////////////////////////////
					JOptionPane.showMessageDialog(this, "Error Clave Duplicada. Ya existe un registro con esa clave.");
				else
					JOptionPane.showMessageDialog(this, "Error SQL: " + e.getMessage());
			}

		}
		// Bloque de borrado: elimina el registro seleccionado tanto en base de datos como en la lista de memoria
		else if (o == btnBorrar) {
			int fila = tabla.getSelectedRow();
			if (fila != -1) {
				try {
					String dni = (String) tabla.getValueAt(fila, 0);
					st.executeUpdate("DELETE FROM empleados WHERE dni = '" + dni + "';");
					lstEmpleados.removeIf(e -> e.getDni().equals(dni));
					actualizarTotales();
					JOptionPane.showMessageDialog(this, "Empleado eliminado.");
				} catch (SQLException e) {
					JOptionPane.showMessageDialog(this, "Error al borrar en la BD: " + e.getMessage());
				}
			} else {
				// Aviso si el usuario intenta borrar sin seleccionar una fila
				JOptionPane.showMessageDialog(this, "Error. Debe seleccionar una fila para Borrar");
			}

		}
		// Bloque de salida: cierra la conexión a la base de datos antes de finalizar la
		// aplicación
		else if (o == btnSalir) {
			try {
				if (conexion != null)
					conexion.close();
			} catch (SQLException e) {
			}
			System.exit(0);
		}
	}
}