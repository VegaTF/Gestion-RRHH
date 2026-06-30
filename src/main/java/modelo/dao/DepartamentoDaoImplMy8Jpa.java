package modelo.dao;


import jakarta.persistence.EntityManager;
import modelo.entities.Departamento;
import modelo.util.My8JPAConnection;
import java.util.List;

	public class DepartamentoDaoImplMy8Jpa implements DepartamentoDao {

	    private EntityManager em;

	    public DepartamentoDaoImplMy8Jpa() {
	        My8JPAConnection conexion = new My8JPAConnection();
	        em = conexion.getEntityManager();
	    }

		@Override
		public void insertar(Departamento departamento) {
		    try { //Try: "Hey java, intenta ejecutar esto primero y si no funciona haz lo otro (catch) 
		        em.getTransaction().begin(); //Transaction().begin() avisa a la BD que se van a empezar a modificar los datos
		        em.persist(departamento); // JPA convierte esto en INSERT INTO. persist() == insertar 
		        em.getTransaction().commit(); // confirma los datos y guarda los cambios, PASO NECESARIO SIEMPRE!!! 
		        
		    } catch (Exception e) { // "Todos los errores (exception) van a pasar a llamarse e 
		        em.getTransaction().rollback(); // Si algo falla y la transacción quedó a medias el rollback lo deshace todo y deja la BD como estaba 
		        e.printStackTrace(); // e es el objeto de error y printStackTrace() es un metodo que imprime el error por consola. 
		    }
			
		}

		@Override
		public Departamento buscar(int id_depar) {
			Departamento departamento = null; 
			
			try {
				departamento = em.find(Departamento.class, id_depar);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			return departamento;
		}

		@Override
		public void actualizar(Departamento departamento) {
			try {
				em.getTransaction().begin();
				em.merge(departamento);
				em.getTransaction().commit();
				
			} catch (Exception e) {
				em.getTransaction().rollback();
				e.printStackTrace();
			}
			
		}

		@Override
		public void eliminar(int id_depar) {
			try {
				em.getTransaction().begin();
				Departamento departamento = em.find(Departamento.class, id_depar);
				if (departamento != null) {
					em.remove(departamento);
				}
				
				em.getTransaction().commit();
			} catch (Exception e) {
				em.getTransaction().rollback();
				e.printStackTrace();
			}
			
			/* En la clase Departamento en la instancia departamento buscamos en la clase departamento (en la BD) un 
			 departamento por id_depar (es decir que no debe ser null, que debe existir). 
			 Y por ese departamento encontrado por el id le indicamos que lo borre.*/
			
		}

		@Override
		public List<Departamento> findAll() {
			List<Departamento> lista = null;
			
		    try {
		        lista = em.createQuery("SELECT d FROM Departamento d", Departamento.class) // createQuery es un metodo de EntityManager que siempre se va a ejecutar en JPQL ya que JPA lo traduce directamente a SQL: SELECT * FROM DEPARTAMENTO
		        		//Necesitamos pasar Departamento.class le dice a JPA qué tipo de objeto debe devolver. 
		                  .getResultList();
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
			
			return lista;
		}

}
