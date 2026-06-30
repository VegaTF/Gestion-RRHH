package modelo.dao;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.List;

import jakarta.persistence.EntityManager;
import modelo.entities.Proyecto;
import modelo.entities.ProyectoConProductos;
import modelo.util.My8JPAConnection;

public class ProyectoDaoImplMy8Jpa implements ProyectoDao {

	private EntityManager em;

	public ProyectoDaoImplMy8Jpa() {
		My8JPAConnection conexion = new My8JPAConnection();
		em = conexion.getEntityManager();
	}

	@Override
	public void insertar(Proyecto proyecto) {
		try {
			em.getTransaction().begin();
			em.persist(proyecto);
			em.getTransaction().commit();
		} catch (Exception e) {
			em.getTransaction().rollback();
			e.printStackTrace();
		}
	}

	@Override
	public Proyecto buscar(String id_proyecto) {
		Proyecto proyecto = null;
		try {
			proyecto = em.find(Proyecto.class, id_proyecto);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return proyecto;
	}

	@Override
	public void actualizar(Proyecto proyecto) {
		try {
			em.getTransaction().begin();
			em.merge(proyecto);
			em.getTransaction().commit();
		} catch (Exception e) {
			em.getTransaction().rollback();
			e.printStackTrace();
		}
	}

	@Override
	public void eliminar(String id_proyecto) {
		try {
			em.getTransaction().begin();
			Proyecto proyecto = em.find(Proyecto.class, id_proyecto);
			if (proyecto != null) {
				em.remove(proyecto);
			}
			em.getTransaction().commit();
		} catch (Exception e) {
			em.getTransaction().rollback();
			e.printStackTrace();
		}
	}

	@Override
	public List<Proyecto> findAll() {
		List<Proyecto> lista = Collections.emptyList();
		try {
			lista = em.createQuery("SELECT p FROM Proyecto p", Proyecto.class)
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}

	@Override
	public List<Proyecto> proyectosByEstado(String estado) {
		List<Proyecto> lista = Collections.emptyList();
		try {
			lista = em.createQuery(
					"SELECT p FROM Proyecto p WHERE p.estado = :estado", Proyecto.class)
					.setParameter("estado", estado)
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}

	@Override
	public List<Proyecto> proyectosByCliente(String cif) {
		List<Proyecto> lista = Collections.emptyList();
		try {
			lista = em.createQuery(
					"SELECT p FROM Proyecto p WHERE p.cif = :cif", Proyecto.class)
					.setParameter("cif", cif)
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}

	@Override
	public List<Proyecto> proyectosByJefeProyectoAndEstado(int jefeProyecto, String estado) {
		List<Proyecto> lista = Collections.emptyList();
		try {
			lista = em.createQuery(
					"SELECT p FROM Proyecto p WHERE p.jefe_proyecto = :jefe AND p.estado = :estado",
					Proyecto.class)
					.setParameter("jefe", jefeProyecto)
					.setParameter("estado", estado)
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}

	@Override
	public double importesVentaProyectosTerminados() {
		double total = 0;
		try {
			Double resultado = (Double) em.createQuery(
					"SELECT SUM(p.venta_previsto) FROM Proyecto p WHERE p.estado = 'TERMINADO'")
					.getSingleResult();
			if (resultado != null) total = resultado;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return total;
	}

	@Override
	public double margenBrutoProyectosTerminados() {
		double total = 0;
		try {
			Double resultado = (Double) em.createQuery(
					"SELECT SUM(p.venta_previsto - p.coste_real) FROM Proyecto p WHERE p.estado = 'TERMINADO'")
					.getSingleResult();
			if (resultado != null) total = resultado;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return total;
	}

	@Override
	public double prorcentageMargenBrutoProyectosTerminados() {
		double ventas = importesVentaProyectosTerminados();
		if (ventas == 0) return 0;
		return (margenBrutoProyectosTerminados() / ventas) * 100;
	}

	@Override
	public int diasATerminoProyectoActivo(String codigoProyecto) {
		try {
			Proyecto proyecto = em.find(Proyecto.class, codigoProyecto);
			if (proyecto == null || proyecto.getFecha_fin_previsto() == null) return 0;
			return (int) ChronoUnit.DAYS.between(LocalDate.now(), proyecto.getFecha_fin_previsto());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}

	@Override
	public List<ProyectoConProductos> productosByProyecto(String codigoProyecto) {
		List<ProyectoConProductos> lista = Collections.emptyList();
		try {
			lista = em.createQuery(
					"SELECT pp FROM ProyectoConProductos pp WHERE pp.proyecto.id_proyecto = :codigo",
					ProyectoConProductos.class)
					.setParameter("codigo", codigoProyecto)
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}

	@Override
	public void actualizarCosteReal(String codigoProyecto, double costeReal) {
		try {
			em.getTransaction().begin();
			Proyecto proyecto = em.find(Proyecto.class, codigoProyecto);
			if (proyecto != null) {
				proyecto.setCoste_real(costeReal);
				em.merge(proyecto);
			}
			em.getTransaction().commit();
		} catch (Exception e) {
			em.getTransaction().rollback();
			e.printStackTrace();
		}
	}
}
