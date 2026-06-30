package modelo.dao;

import jakarta.persistence.EntityManager;
import modelo.entities.Empleado;
import modelo.util.My8JPAConnection;
import java.util.List;

public class EmpleadoDaoImplMy8Jpa implements EmpleadoDao {
	
	private EntityManager em;

	public EmpleadoDaoImplMy8Jpa() {
	    My8JPAConnection conexion = new My8JPAConnection();
	    em = conexion.getEntityManager();
	}
	
	

	@Override
	public void insertar(Empleado empleado) {
	    try { 
	        em.getTransaction().begin(); 
	        em.persist(empleado); 
	        em.getTransaction().commit(); 
	        
	    } catch (Exception e) { 
	        em.getTransaction().rollback(); 
	        e.printStackTrace(); 
	    }
		
	}

	@Override
	public Empleado buscar(int id_empl) {
		Empleado empleado = null; 
		
		try {
			empleado = em.find(Empleado.class, id_empl);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return empleado;

	}

	@Override
	public void actualizar(Empleado empleado) {
		try {
			em.getTransaction().begin();
			em.merge(empleado);
			em.getTransaction().commit();
			
		} catch (Exception e) {
			em.getTransaction().rollback();
			e.printStackTrace();
		}
		
	}

	@Override
	public void eliminar(int id_empl) {
		try {
			em.getTransaction().begin();
			Empleado empleado = em.find(Empleado.class, id_empl);
			if (empleado != null) {
				em.remove(empleado);
			}
			
			em.getTransaction().commit();
		} catch (Exception e) {
			em.getTransaction().rollback();
			e.printStackTrace();
		}
		
		
	}

	@Override
	public List<Empleado> findAll() {
		List<Empleado> lista = null;
		
	    try {
	        lista = em.createQuery("SELECT e FROM Empleado e", Empleado.class)
	        	
	                  .getResultList();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		
		return lista;

	}
	

	@Override
	public List<Empleado> empleadosByDepartamento(int idDepar) {
		
	    List<Empleado> lista = null;
	    try {
	        lista = em.createQuery( // Todos los metodos personalizados de EM que no tengan su semejante en CRUD (ej: persist() -> Insert, van a ir con createQuery + JPQL)
	            "SELECT e FROM Empleado e WHERE e.departamento.id_departamento = :idDepar", // -> parámetro en JPQL :xxx + indicacion de qué tabla (clase) debe sacar los datos + setParameter 
	            Empleado.class)
	            .setParameter("idDepar", idDepar) // "idDepar" es el nombre del parametro que hemos definido antes en JPQL e idDepar es el valor que le pasamos (el int) 
	            .getResultList();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return lista;

	}

	@Override
	public List<Empleado> empleadosByGenero(char sexo) {
		
		List<Empleado> lista = null; 
		try {
			lista = em.createQuery(
					"SELECT e FROM Empleado e WHERE e.genero = :sexo",Empleado.class)
					.setParameter("sexo", sexo)
					.getResultList();

		} catch (Exception e){
			e.printStackTrace();
			
		}
		return lista;
	}

	@Override
	public List<Empleado> empleadosByApellido(String subcadena) {
		
		List<Empleado> lista = null; 
		try {
			lista = em.createQuery(
					"SELECT e FROM Empleado e WHERE e.apellidos LIKE :subcadena", Empleado.class)
					.setParameter("subcadena","%" + subcadena + "%") // El LIKE siempre tiene % que le indica "cualquier cosa asi antes o despues" por ejemplo si buscas "Perez" el resultado 
					//Dará "Perez" "Perez Garcia" "Perez Fernandez"... 
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		return lista;
	}

	@Override
	public double salarioTotal() {
		
		double total = 0; 
		try {
			total = (Double) em.createQuery(
					"SELECT SUM(e.salario) FROM Empleado e")
					.getSingleResult(); // Hay que especificar que es un (Double) antes de crear la Query porque si no, al ser un singleResult no sabe qué dato devolver. A diferencia de getResultList que sabe que tiene que devolver UNA LISTA
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return total;
	}

	@Override
	public double salarioTotal(int idDepar) {
		
		double total = 0; 
		try {
			total = (Double) em.createQuery(
					"SELECT SUM(e.salario) FROM Empleado e WHERE e.departamento.id_departamento = :idDepar") // Aqui no va empleado.class porque no estoy devolviendo un objeto de la clase Empleado sino un double. 
					.setParameter("idDepar", idDepar)
					.getSingleResult();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return total;
	}
	
	

}
