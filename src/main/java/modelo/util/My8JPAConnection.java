package modelo.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class My8JPAConnection {

	private static EntityManagerFactory emf;
	private static EntityManager em;
	
	public My8JPAConnection() {
		if (emf == null || !emf.isOpen()) {
			emf = Persistence.createEntityManagerFactory("GRUPOXX-actividad_grupal");
			em = emf.createEntityManager();
		}
	}

	public EntityManager getEntityManager() {
		return em;
	}

	public void close() {
		
		if (em != null && em.isOpen()) {
			em.close();			
		}
		if (emf != null && emf.isOpen()) {			
			emf.close();
		}
	}
}