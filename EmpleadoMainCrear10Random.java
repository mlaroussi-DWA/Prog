package exameen3;

import java.util.Random;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class EmpleadoMainCrear10Random {

	public static void main(String[] args) {
		// Conexión de la base de datos ///////////////////
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("objectdb:db/empleados.odb");
		EntityManager em = emf.createEntityManager();
		
		try {
			em.getTransaction().begin();

			// Limpiar la base de datos antes de crear los 10 nuevos/////////////////////////
			em.createQuery("DELETE FROM exameen3.Empleado").executeUpdate();

			Random rnd = new Random();
			String[] nombres = {"Ane", "Jon", "Miren", "Kepa", "Amaia", "Iker", "Gorka", "Nerea", "Mikel", "Maite"};

			for (int i = 0; i < 10; i++) {
				String dni = (10000000 + rnd.nextInt(90000000)) + "X";
				String nombre = nombres[i];
				String apellidos = "Apellido " + i;
				Fecha fn = new Fecha(rnd.nextInt(28)+1, rnd.nextInt(12)+1, 1980 + rnd.nextInt(25));
				int anti = rnd.nextInt(20) + 1;
				double sal = 1000 + (rnd.nextDouble() * 2000);
				int codDep = rnd.nextInt(4) + 1;

				Empleado emp = new Empleado(dni, nombre, apellidos, fn, anti, sal, codDep);
				em.persist(emp);
			}

			em.getTransaction().commit();
			System.out.println("Se han creado 10 empleados aleatorios en db/empleados.odb");

		} catch (Exception ex) {
			if (em.getTransaction().isActive()) em.getTransaction().rollback();
			ex.printStackTrace();
		} finally {
			em.close();
			emf.close();
		}
	}
}