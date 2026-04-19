package exameen3;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

@MappedSuperclass
public class Persona implements Serializable, Comparable<Persona> {

	private static final long serialVersionUID = 202504291L;

	@Id
	protected String dni;
	protected String nombre;
	protected String apellidos;
	protected Fecha fechanacimiento;

	public Persona() {
		this.dni = "";
		this.nombre = "";
		this.apellidos = "";
		this.fechanacimiento = new Fecha();
	}

	// Este constructor es el que necesita Empleado para no dar error
	public Persona(String dni, String nombre, String apellidos) {
		this.dni = dni;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.fechanacimiento = new Fecha();
	}

	public Persona(String dni, String nombre, String apellidos, Fecha fechanacimiento) {
		this.dni = dni;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.fechanacimiento = new Fecha(fechanacimiento);
	}

	public Persona(Persona p) {
		this.dni = p.dni;
		this.nombre = p.nombre;
		this.apellidos = p.apellidos;
		this.fechanacimiento = new Fecha(p.fechanacimiento);
	}

	// Getters y Setters
	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public Fecha getFechanacimiento() {
		return fechanacimiento;
	}

	public void setFechanacimiento(Fecha fechanacimiento) {
		this.fechanacimiento = new Fecha(fechanacimiento);
	}

	@Override
	public String toString() {
		return (dni + " " + nombre + " " + apellidos + " " + fechanacimiento);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return Objects.equals(dni, other.dni);
	}

	@Override
	public int compareTo(Persona o) {
		return this.dni.compareTo(o.dni);
	}
}