package modelo.entities;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="DEPARTAMENTOS")
public class Departamento {
	
	@Id
	@Column(name="ID_DEPAR")
	private int id_departamento;
	@Column(name="DIRECCION")
	private String direccion;
	@Column(name="NOMBRE")
	private String nombre;
	
	public Departamento() {
		// TODO Auto-generated constructor stub
	}
	
	/**
	 * @return the direccion
	 */
	public String getDireccion() {
		return direccion;
	}
	/**
	 * @param direccion the direccion to set
	 */
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	/**
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}
	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * @return the id_departamento
	 */
	public int getId_departamento() {
		return id_departamento;
	}
	/**
	 * @param id_departamento the id_departamento to set
	 */
	public void setId_departamento(int id_departamento) {
		this.id_departamento = id_departamento;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id_departamento);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Departamento))
			return false;
		Departamento other = (Departamento) obj;
		return id_departamento == other.id_departamento;
	}

	@Override
	public String toString() {
		return "Departamento [direccion=" + direccion + ", nombre=" + nombre + ", id_departamento=" + id_departamento
				+ "]";
	}
	
	
}
