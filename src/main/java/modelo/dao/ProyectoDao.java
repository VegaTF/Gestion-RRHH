package modelo.dao;

import java.util.List;
import modelo.entities.Proyecto;
import modelo.entities.ProyectoConProductos;

public interface ProyectoDao {

	void insertar(Proyecto proyecto);
	Proyecto buscar(String id_proyecto);
	void actualizar(Proyecto proyecto);
	void eliminar(String id_proyecto);
	List<Proyecto> findAll();

	List<Proyecto> proyectosByEstado(String estado);
	List<Proyecto> proyectosByCliente(String cif);
	List<Proyecto> proyectosByJefeProyectoAndEstado(int jefeProyecto, String estado);
	double importesVentaProyectosTerminados();
	double margenBrutoProyectosTerminados();
	double prorcentageMargenBrutoProyectosTerminados();
	int diasATerminoProyectoActivo(String codigoProyecto);

	// Métodos auxiliares para el informe de gastos
	List<ProyectoConProductos> productosByProyecto(String codigoProyecto);
	void actualizarCosteReal(String codigoProyecto, double costeReal);
}
