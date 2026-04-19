package exameen3;

import java.util.Objects;

public class Departamento implements Comparable<Departamento> {

	private int codigoDepartamento;
	private String nombreDepartamento;
	private int fundacion;
	private double gastosAnuales;

	// constructor por defecto
	public Departamento() {
		this.codigoDepartamento = 0;
		this.nombreDepartamento = "Departamento 0";
		this.fundacion = 2025;
		this.gastosAnuales = 0.0;
	}

	// constructores personalizados
	public Departamento(int codigoDepartamento, String nombreDepartamento, int fundacion, double gastosAnuales) {
		this.codigoDepartamento = codigoDepartamento;
		this.nombreDepartamento = nombreDepartamento;
		this.fundacion = fundacion;
		this.gastosAnuales = gastosAnuales;
	}

	// constructor copia
	public Departamento(Departamento d) {
		this.codigoDepartamento = d.codigoDepartamento;
		this.nombreDepartamento = d.nombreDepartamento;
		this.fundacion = d.fundacion;
		this.gastosAnuales = d.gastosAnuales;
	}

	// Getters and Setters
	public int getCodigoDepartamento() {
		return codigoDepartamento;
	}

	public void setCodigoDepartamento(int codigoDepartamento) {
		this.codigoDepartamento = codigoDepartamento;
	}

	public String getNombreDepartamento() {
		return nombreDepartamento;
	}

	public void setNombreDepartamento(String nombreDepartamento) {
		this.nombreDepartamento = nombreDepartamento;
	}

	public int getFundacion() {
		return fundacion;
	}

	public void setFundacion(int fundacion) {
		this.fundacion = fundacion;
	}

	public double getGastosAnuales() {
		return gastosAnuales;
	}

	public void setGastosAnuales(double gastosAnuales) {
		this.gastosAnuales = gastosAnuales;
	}

	// toString
	@Override
	public String toString() {
		return nombreDepartamento + " - Fundado en " + fundacion + " - Gastos Anuales: " + gastosAnuales + "€";
	}

	// hashCode
	@Override
	public int hashCode() {
		return Objects.hash(codigoDepartamento, fundacion, gastosAnuales, nombreDepartamento);
	}

	// equals
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Departamento other = (Departamento) obj;
		return (codigoDepartamento == other.codigoDepartamento);
	}

	@Override
	public int compareTo(Departamento o) {
		if (this.gastosAnuales > o.gastosAnuales)
			return -1;
		if (this.gastosAnuales < o.gastosAnuales)
			return 1;

		if (this.fundacion != o.fundacion) {
			return Integer.compare(this.fundacion, o.fundacion);
		}

		return this.nombreDepartamento.compareTo(o.nombreDepartamento);
	}
}