package modelo.entities;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="PROYECTO_CON_PRODUCTOS")
public class ProyectoConProductos {
	
	@Id
	@Column(name="NUM_ORDEN")
	private int num_orden;
	@Column(name="PRECIO_ASIGNADO")
	private int precio_asignado;
	@Column(name="CANTIDAD")
	private int cantidad;
	
	// FKs
	@ManyToOne
	@JoinColumn(name="ID_PRODUCTO")
	private Producto producto;
	
	@ManyToOne
	@JoinColumn(name="ID_PROYECTO")
	private Proyecto proyecto;
	
	
	public ProyectoConProductos() {
		// TODO Auto-generated constructor stub
	}


	/**
	 * @return the num_orden
	 */
	public int getNum_orden() {
		return num_orden;
	}


	/**
	 * @param num_orden the num_orden to set
	 */
	public void setNum_orden(int num_orden) {
		this.num_orden = num_orden;
	}


	/**
	 * @return the precio_asignado
	 */
	public int getPrecio_asignado() {
		return precio_asignado;
	}


	/**
	 * @param precio_asignado the precio_asignado to set
	 */
	public void setPrecio_asignado(int precio_asignado) {
		this.precio_asignado = precio_asignado;
	}


	/**
	 * @return the producto
	 */
	public Producto getProducto() {
		return producto;
	}


	/**
	 * @param producto the producto to set
	 */
	public void setProducto(Producto producto) {
		this.producto = producto;
	}


	/**
	 * @return the proyecto
	 */
	public Proyecto getProyecto() {
		return proyecto;
	}


	/**
	 * @param proyecto the proyecto to set
	 */
	public void setProyecto(Proyecto proyecto) {
		this.proyecto = proyecto;
	}


	/**
	 * @return the cantidad
	 */
	public int getCantidad() {
		return cantidad;
	}


	/**
	 * @param cantidad the cantidad to set
	 */
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}


	@Override
	public int hashCode() {
		return Objects.hash(num_orden);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof ProyectoConProductos))
			return false;
		ProyectoConProductos other = (ProyectoConProductos) obj;
		return num_orden == other.num_orden;
	}


	@Override
	public String toString() {
		return "ProyectoConProductos [num_orden=" + num_orden + ", precio_asignado=" + precio_asignado + ", producto="
				+ producto + ", proyecto=" + proyecto + "]";
	}
	
	
	

//	Añadir la columna CANTIDAD a ProyectoConProductos
}
