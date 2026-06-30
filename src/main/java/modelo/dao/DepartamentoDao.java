package modelo.dao;

import java.util.List;

import modelo.entities.Departamento;

public interface DepartamentoDao {
	
	public void insertar(Departamento departamento);
	
	public Departamento buscar(int id_depar);
	
	public void actualizar(Departamento departamento);
	
	public void eliminar(int id_depar);
	
	public List<Departamento> findAll();

}
