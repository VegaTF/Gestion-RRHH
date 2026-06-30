package modelo.entities;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="PROYECTOS")
public class Proyecto {
	
	@Id
	@Column(name="ID_PROYECTO")
	private String id_proyecto;
	@Column(name="CIF")
	private String cif;
	@Column(name="JEFE_PROYECTO")
	private int jefe_proyecto;
	@Column(name="ESTADO")
	private String estado;
	@Column(name="COSTE_REAL")
	private double coste_real;
	@Column(name="COSTES_PREVISTO")
	private double coste_previsto;
	@Column(name="VENTA_PREVISTO")
	private double venta_previsto;
	@Column(name="FECHA_INICIO")
	private LocalDate fecha_inicio;
	@Column(name="FECHA_FIN_REAL")
	private LocalDate fecha_fin_real;
	@Column(name="FECHA_FIN_PREVISTO")
	private LocalDate fecha_fin_previsto;
	@Column(name="DESCRIPCION")
	private String descripcion;
	
	
	public Proyecto() {
		// TODO Auto-generated constructor stub
	}


	/**
	 * @return the id_proyecto
	 */
	public String getId_proyecto() {
		return id_proyecto;
	}


	/**
	 * @param id_proyecto the id_proyecto to set
	 */
	public void setId_proyecto(String id_proyecto) {
		this.id_proyecto = id_proyecto;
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


	/**
	 * @return the jefe_proyecto
	 */
	public int getJefe_proyecto() {
		return jefe_proyecto;
	}


	/**
	 * @param jefe_proyecto the jefe_proyecto to set
	 */
	public void setJefe_proyecto(int jefe_proyecto) {
		this.jefe_proyecto = jefe_proyecto;
	}


	/**
	 * @return the estado
	 */
	public String getEstado() {
		return estado;
	}


	/**
	 * @param estado the estado to set
	 */
	public void setEstado(String estado) {
		this.estado = estado;
	}


	/**
	 * @return the coste_real
	 */
	public double getCoste_real() {
		return coste_real;
	}


	/**
	 * @param coste_real the coste_real to set
	 */
	public void setCoste_real(double coste_real) {
		this.coste_real = coste_real;
	}


	/**
	 * @return the coste_previsto
	 */
	public double getCoste_previsto() {
		return coste_previsto;
	}


	/**
	 * @param coste_previsto the coste_previsto to set
	 */
	public void setCoste_previsto(double coste_previsto) {
		this.coste_previsto = coste_previsto;
	}


	/**
	 * @return the venta_previsto
	 */
	public double getVenta_previsto() {
		return venta_previsto;
	}


	/**
	 * @param venta_previsto the venta_previsto to set
	 */
	public void setVenta_previsto(double venta_previsto) {
		this.venta_previsto = venta_previsto;
	}


	/**
	 * @return the fecha_inicio
	 */
	public LocalDate getFecha_inicio() {
		return fecha_inicio;
	}


	/**
	 * @param fecha_inicio the fecha_inicio to set
	 */
	public void setFecha_inicio(LocalDate fecha_inicio) {
		this.fecha_inicio = fecha_inicio;
	}


	/**
	 * @return the fecha_fin_real
	 */
	public LocalDate getFecha_fin_real() {
		return fecha_fin_real;
	}


	/**
	 * @param fecha_fin_real the fecha_fin_real to set
	 */
	public void setFecha_fin_real(LocalDate fecha_fin_real) {
		this.fecha_fin_real = fecha_fin_real;
	}


	/**
	 * @return the fecha_fin_previsto
	 */
	public LocalDate getFecha_fin_previsto() {
		return fecha_fin_previsto;
	}


	/**
	 * @param fecha_fin_previsto the fecha_fin_previsto to set
	 */
	public void setFecha_fin_previsto(LocalDate fecha_fin_previsto) {
		this.fecha_fin_previsto = fecha_fin_previsto;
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


	@Override
	public int hashCode() {
		return Objects.hash(id_proyecto);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Proyecto))
			return false;
		Proyecto other = (Proyecto) obj;
		return id_proyecto == other.id_proyecto;
	}


	@Override
	public String toString() {
		return "Proyecto [id_proyecto=" + id_proyecto + ", cif=" + cif + ", jefe_proyecto=" + jefe_proyecto
				+ ", estado=" + estado + ", coste_real=" + coste_real + ", coste_previsto=" + coste_previsto
				+ ", venta_previsto=" + venta_previsto + ", fecha_inicio=" + fecha_inicio + ", fecha_fin_real="
				+ fecha_fin_real + ", fecha_fin_previsto=" + fecha_fin_previsto + ", descripcion=" + descripcion + "]";
	}

	////////////////////////////////////////////////////////////
	// Métodos de negocio
	////////////////////////////////////////////////////////////

	public double margenPrevisto() {
		return venta_previsto - coste_previsto;
	}

	public double procentageMargenPrevisto() {
		if (venta_previsto == 0) return 0;
		return (margenPrevisto() / venta_previsto) * 100;
	}

	public double margenReal() {
		return venta_previsto - coste_real;
	}

	public double porcentajeMargenReal() {
		if (venta_previsto == 0) return 0;
		return (margenReal() / venta_previsto) * 100;
	}

	public double diferenciaGastos() {
		return coste_real - coste_previsto;
	}

	public int diferenciaDiasFinPrevistoReal() {
		if (fecha_fin_real == null || fecha_fin_previsto == null) return 0;
		return (int) ChronoUnit.DAYS.between(fecha_fin_previsto, fecha_fin_real);
	}

}
