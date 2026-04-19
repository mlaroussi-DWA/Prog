package exameen3;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Objects;
import javax.persistence.Embeddable;

@Embeddable
public class Fecha implements Serializable, Comparable<Fecha> {

	private static final long serialVersionUID = 202504292L;
	private int dia;
	private int mes;
	private int año;

	public Fecha() {
		this.dia = 1;
		this.mes = 1;
		this.año = 2023;
	}

	public Fecha(Fecha f) {
		this.dia = f.dia;
		this.mes = f.mes;
		this.año = f.año;
	}

	public Fecha(int d, int m, int a) {
		if (d >= 1 && d <= 31)
			this.dia = d;
		if (m >= 1 && m <= 12)
			this.mes = m;
		if (a != 0)
			this.año = a;
	}

	// Constructor a partir de String "d/M/yyyy"
	public Fecha(String cadena) {
	    try {
	        LocalDate fecha = LocalDate.parse(cadena, DateTimeFormatter.ofPattern("d/M/yyyy"));
	        this.dia = fecha.getDayOfMonth();
	        this.mes = fecha.getMonthValue();
	        this.año = fecha.getYear();
	    } catch (DateTimeParseException e) {
	        // Valores por defecto en caso de error para evitar objetos vacíos
	        this.dia = 1; this.mes = 1; this.año = 2023;
	        System.out.println("Formato de fecha incorrecto");
	    }
	}

	public int getDia() {
		return dia;
	}

	public void setDia(int dia) {
		if (dia >= 1 && dia <= 31)
			this.dia = dia;
	}

	public int getMes() {
		return mes;
	}

	public void setMes(int mes) {
		if (mes >= 1 && mes <= 12)
			this.mes = mes;
	}

	public int getAño() {
		return año;
	}

	public void setAño(int año) {
		if (año != 0)
			this.año = año;
	}

	@Override
	public String toString() {
		return (dia + "/" + mes + "/" + año);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Fecha other = (Fecha) obj;
		return año == other.año && dia == other.dia && mes == other.mes;
	}

	@Override
	public int compareTo(Fecha other) {
		if (this.año != other.año)
			return Integer.compare(this.año, other.año);
		if (this.mes != other.mes)
			return Integer.compare(this.mes, other.mes);
		return Integer.compare(this.dia, other.dia);
	}
}