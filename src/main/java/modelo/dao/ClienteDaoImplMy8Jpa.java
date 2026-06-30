package modelo.dao;

import jakarta.persistence.*;
import java.util.List;
import modelo.entities.Cliente;

public class ClienteDaoImplMy8Jpa implements ClienteDao {

    private EntityManagerFactory emf;

    public ClienteDaoImplMy8Jpa() {
        emf = Persistence.createEntityManagerFactory("GRUPOXX-actividad_grupal");
    }
    
    @Override
    public void insertar(Cliente cliente) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(cliente);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    
    @Override
    public Cliente buscar(String cif) {
        EntityManager em = emf.createEntityManager();
        Cliente cliente = null;

        try {
            cliente = em.find(Cliente.class, cif);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }

        return cliente;
    }
    
    @Override
    public List<Cliente> findAll() {
        EntityManager em = emf.createEntityManager();
        List<Cliente> lista = null;

        try {
            lista = em.createQuery("SELECT c FROM Cliente c", Cliente.class)
                      .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }

        return lista;
    }
    
    @Override
    public void eliminar(String cif) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Cliente cliente = em.find(Cliente.class, cif);
            if (cliente != null) {
                em.remove(cliente);
            }

            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    
    @Override
    public void actualizar(Cliente cliente) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();
            em.merge(cliente);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}