/*
 * Hibernate abiarazten du (persistence.xml-ko "iraunkortasuna" unitatea) eta
 * EntityManager-ak ematen ditu datu-basearekin lan egiteko.
 */
package eredua;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

	// Faktoria behin bakarrik sortzen da (garestia da: datu-basera konektatu eta
	// taulak sortu/eguneratzen ditu). Eragiketa bakoitzak EntityManager berri bat eskatzen du.
	private static final EntityManagerFactory entityManagerFactory = buildEntityManagerFactory();

	private static EntityManagerFactory buildEntityManagerFactory() {
		try {
			return Persistence.createEntityManagerFactory("iraunkortasuna");
		} catch (Throwable ex) {
			System.err.println("EntityManagerFactory creation failed." + ex);
			throw new ExceptionInInitializerError(ex);
		}
	}

	public static EntityManager getEntityManager() {
		return entityManagerFactory.createEntityManager();
	}
}
