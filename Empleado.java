package exameen3;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "empleados")
public class Empleado extends Persona {
	
	private static final long serialVersionUID = 202504293L;

	private int antiguedad;
	private double salario;
	private int codigoDepartamento;

	// constructor por defecto
	public Empleado() {
		super();
		this.antiguedad = 0;
		this.salario = 0.0;
		this.codigoDepartamento = 0;
	}
    
	// Constructores personalizados
	public Empleado(String dni, String nombre, String apellidos, Fecha fn, int antiguedad, double salario, int codigoDepartamento) {
		super(dni, nombre, apellidos, fn);
		this.antiguedad = antiguedad;
		this.salario = salario;
		this.codigoDepartamento = codigoDepartamento;
	}
	
	public Empleado(String dni, String nombre, String apellidos, int antiguedad, double salario) {
		// Se usa el constructor de Persona(String, String, String)
		super(dni, nombre, apellidos); 
		this.antiguedad = antiguedad;
		this.salario = salario;
	}
	
	public Empleado(Persona p, int antiguedad, double salario, int codigoDepartamento) {
		super(p);
		this.antiguedad = antiguedad;
		this.salario = salario;
		this.codigoDepartamento = codigoDepartamento;
	}
	
	// constructor copia
	public Empleado(Empleado e) {
		super(e);
		this.antiguedad = e.antiguedad;
		this.salario = e.salario;
		this.codigoDepartamento = e.codigoDepartamento;
	}

	// Getters and Setters
	public int getAntiguedad() {
		return antiguedad;
	}

	public void setAntiguedad(int antiguedad) {
		this.antiguedad = antiguedad;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	public int getCodigoDepartamento() {
		return codigoDepartamento;
	}

	public void setCodigoDepartamento(int codigoDepartamento) {
		this.codigoDepartamento = codigoDepartamento;
	}

	// 0.1 Calcula salario final: 1% extra por cada año de antigüedad
	public double calcularSalarioFinal() {
		return this.salario + (this.salario * this.antiguedad / 100.0);
	}

	// toString
	@Override
	public String toString() {
		return (nombre + " " + apellidos + " - Antigüedad: "+ antiguedad + " años - Salario : " + salario + "€ - Salario Final: " + calcularSalarioFinal() + "€");
	}

	// 0.1 compareTo: Antigüedad (desc), Salario (desc), DNI (desc)
	@Override
	public int compareTo(Persona o) {
		if (!(o instanceof Empleado)) {
			return super.compareTo(o);
		}
		Empleado e = (Empleado) o;
		
		// Antigüedad descendente
		if (this.antiguedad != e.antiguedad) {
			return Integer.compare(e.antiguedad, this.antiguedad);
		}
		
		// Salario descendente
		if (this.salario != e.salario) {
			return Double.compare(e.salario, this.salario);
		}
		
		// DNI descendente
		return e.dni.compareTo(this.dni);
	}
}