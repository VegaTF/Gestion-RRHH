package modelo.entities;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="PRODUCTOS")
public class Producto {
	
	@Id
	@Column(name="ID_PRODUCTO")
	private int id_producto;
	@Column(name="FECHA_CREACION")
	private LocalDate fecha_creacion;
	@Column(name="PRECIO")
	private double precio;
	@Column(name="DESCRIPCION")
	private String descripcion;
	
	// FKs
	
	@Column(name="ID_FAMILIA")
	private int id_familia;
	
	public Producto() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @return the id_producto
	 */
	public int getId_producto() {
		return id_producto;
	}

	/**
	 * @param id_producto the id_producto to set
	 */
	public void setId_producto(int id_producto) {
		this.id_producto = id_producto;
	}

	/**
	 * @return the fecha_creacion
	 */
	public LocalDate getFecha_creacion() {
		return fecha_creacion;
	}

	/**
	 * @param fecha_creacion the fecha_creacion to set
	 */
	public void setFecha_creacion(LocalDate fecha_creacion) {
		this.fecha_creacion = fecha_creacion;
	}

	/**
	 * @return the precio
	 */
	public double getPrecio() {
		return precio;
	}

	/**
	 * @param precio the precio to set
	 */
	public void setPrecio(double precio) {
		this.precio = precio;
	}

	/**
	 * @return the descripcion
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * @param descripcion the descripcion to set
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	/**
	 * @return the id_familia
	 */
	public int getId_familia() {
		return id_familia;
	}

	/**
	 * @param id_familia the id_familia to set
	 */
	public void setId_familia(int id_familia) {
		this.id_familia = id_familia;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id_producto);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Producto))
			return false;
		Producto other = (Producto) obj;
		return id_producto == other.id_producto;
	}

	@Override
	public String toString() {
		return "Producto [id_producto=" + id_producto + ", fecha_creacion=" + fecha_creacion + ", precio=" + precio
				+ ", descripcion=" + descripcion + ", id_familia=" + id_familia + "]";
	}
	
	
	

}
