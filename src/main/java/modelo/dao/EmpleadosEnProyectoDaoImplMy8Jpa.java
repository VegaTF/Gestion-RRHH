package modelo.dao;

import java.util.Collections;
import java.util.List;

import jakarta.persistence.EntityManager;
import modelo.entities.Empleado;
import modelo.entities.EmpleadoEnProyecto;
import modelo.util.My8JPAConnection;

public class EmpleadosEnProyectoDaoImplMy8Jpa implements EmpleadosEnProyectoDao {

	private EntityManager em;

	public EmpleadosEnProyectoDaoImplMy8Jpa() {
		My8JPAConnection conexion = new My8JPAConnection();
		em = conexion.getEntityManager();
	}

	@Override
	public List<Empleado> empleadosByProyecto(String codigoProyecto) {
		List<Empleado> lista = Collections.emptyList();
		try {
			lista = em.createQuery(
					"SELECT eep.empleado FROM EmpleadoEnProyecto eep WHERE eep.proyecto.id_proyecto = :codigo",
					Empleado.class)
					.setParameter("codigo", codigoProyecto)
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}

	@Override
	public int asignarEmpleadosAProyecto(List<EmpleadoEnProyecto> empleados) {
		int insertados = 0;
		try {
			em.getTransaction().begin();
			for (EmpleadoEnProyecto eep : empleados) {
				em.persist(eep);
				insertados++;
			}
			em.getTransaction().commit();
		} catch (Exception e) {
			em.getTransaction().rollback();
			e.printStackTrace();
			insertados = 0;
		}
		return insertados;
	}

	@Override
	public int horasAsignadasAProyecto(String codigoProyecto) {
		int total = 0;
		try {
			Long resultado = (Long) em.createQuery(
					"SELECT SUM(eep.horas_asignadas) FROM EmpleadoEnProyecto eep WHERE eep.proyecto.id_proyecto = :codigo")
					.setParameter("codigo", codigoProyecto)
					.getSingleResult();
			if (resultado != null) total = resultado.intValue();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return total;
	}

	@Override
	public double costeActualDeEmpleadosEnProyecto(String codigoProyecto) {
		double total = 0;
		try {
			Double resultado = (Double) em.createQuery(
					"SELECT SUM(eep.horas_asignadas * eep.empleado.perfil.tasa_standard) FROM EmpleadoEnProyecto eep WHERE eep.proyecto.id_proyecto = :codigo")
					.setParameter("codigo", codigoProyecto)
					.getSingleResult();
			if (resultado != null) total = resultado;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return total;
	}
}
