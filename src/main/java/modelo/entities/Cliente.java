package modelo.entities;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="CLIENTES")
public class Cliente {
	
	@Column(name="NUMERO_EMPLEADOS")
	private int numero_empleados;
	@Column(name="FACTURACION_ANUAL")
	private double facturacion_anual;
	@Column(name="DOMICILIO")
	private String domicilio;
	@Column(name="APELLIDOS")
	private String apellidos;
	@Column(name="NOMBRE")
	private String nombre;
	@Id
	@Column(name="CIF")
	private String cif;
	
	public Cliente() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @return the numero_empleados
	 */
	public int getNumero_empleados() {
		return numero_empleados;
	}

	/**
	 * @param numero_empleados the numero_empleados to set
	 */
	public void setNumero_empleados(int numero_empleados) {
		this.numero_empleados = numero_empleados;
	}

	/**
	 * @return the facturacion_anual
	 */
	public double getFacturacion_anual() {
		return facturacion_anual;
	}

	/**
	 * @param facturacion_anual the facturacion_anual to set
	 */
	public void setFacturacion_anual(double facturacion_anual) {
		this.facturacion_anual = facturacion_anual;
	}

	/**
	 * @return the domicilio
	 */
	public String getDomicilio() {
		return domicilio;
	}

	/**
	 * @param domicilio the domicilio to set
	 */
	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}

	/**
	 * @return the apellidos
	 */
	public String getApellidos() {
		return apellidos;
	}

	/**
	 * @param apellidos the apellidos to set
	 */
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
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
	 * @return the cif
	 */
	public String getCif() {
		return cif;
	}

	/**
	 * @param cif the cif to set
	 */
	public void setCif(String cif) {
		this.cif = cif;
	}

	@Override
	public int hashCode() {
		return Objects.hash(cif);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Cliente))
			return false;
		Cliente other = (Cliente) obj;
		return Objects.equals(cif, other.cif);
	}

	@Override
	public String toString() {
		return "Cliente [numero_empleados=" + numero_empleados + ", facturacion_anual=" + facturacion_anual
				+ ", domicilio=" + domicilio + ", apellidos=" + apellidos + ", nombre=" + nombre + ", cif=" + cif + "]";
	}
	
	
}
