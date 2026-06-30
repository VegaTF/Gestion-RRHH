package modelo.dao;

import java.util.List;

import modelo.entities.Empleado;

public interface EmpleadoDao {
	
	public void insertar(Empleado empleado);
	
	public Empleado buscar(int id_empl);
	
	public void actualizar(Empleado empleado);
	
	public void eliminar(int id_empl);
	
	public List<Empleado> findAll();
	
	public List<Empleado> empleadosByDepartamento(int idDepar);
	
	public List<Empleado> empleadosByGenero(char sexo);
	
	public List<Empleado> empleadosByApellido(String subcadena);
	
	public double salarioTotal();
	
	public double salarioTotal(int idDepar);

}
