package modelo.entities;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="PROYECTO_CON_EMPLEADOS")
public class EmpleadoEnProyecto {
	
	@Id
	@Column(name="NUMERO_ORDEN")
	private int numero_orden;
	@Column(name="FECHA_INCORPORACION")
	private LocalDate fecha_incorporacion;
	@Column(name="HORAS_ASIGNADAS")
	private int horas_asignadas;
	
	// FKs
	@ManyToOne
	@JoinColumn(name="ID_EMPL")
	private Empleado empleado;
	@ManyToOne
	@JoinColumn(name="ID_PROYECTO")
	private Proyecto proyecto;
	
	
	public EmpleadoEnProyecto() {
		// TODO Auto-generated constructor stub
	}


	/**
	 * @return the numero_orden
	 */
	public int getNumero_orden() {
		return numero_orden;
	}


	/**
	 * @param numero_orden the numero_orden to set
	 */
	public void setNumero_orden(int numero_orden) {
		this.numero_orden = numero_orden;
	}


	/**
	 * @return the fecha_incorporacion
	 */
	public LocalDate getFecha_incorporacion() {
		return fecha_incorporacion;
	}


	/**
	 * @param fecha_incorporacion the fecha_incorporacion to set
	 */
	public void setFecha_incorporacion(LocalDate fecha_incorporacion) {
		this.fecha_incorporacion = fecha_incorporacion;
	}


	/**
	 * @return the horas_asignadas
	 */
	public int getHoras_asignadas() {
		return horas_asignadas;
	}


	/**
	 * @param horas_asignadas the horas_asignadas to set
	 */
	public void setHoras_asignadas(int horas_asignadas) {
		this.horas_asignadas = horas_asignadas;
	}


	/**
	 * @return the empleado
	 */
	public Empleado getEmpleado() {
		return empleado;
	}


	/**
	 * @param empleado the empleado to set
	 */
	public void setEmpleado(Empleado empleado) {
		this.empleado = empleado;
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


	@Override
	public int hashCode() {
		return Objects.hash(numero_orden);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof EmpleadoEnProyecto))
			return false;
		EmpleadoEnProyecto other = (EmpleadoEnProyecto) obj;
		return numero_orden == other.numero_orden;
	}


	@Override
	public String toString() {
		return "EmpleadoEnProyecto [numero_orden=" + numero_orden + ", fecha_incorporacion=" + fecha_incorporacion
				+ ", horas_asignadas=" + horas_asignadas + ", empleado=" + empleado + ", proyecto=" + proyecto + "]";
	}
	
	////////////////////////////////////////////////////////////
	// Métodos propios
	////////////////////////////////////////////////////////////

	public double costeHorasAsignadas() {
		if (empleado == null || empleado.getPerfil() == null) return 0;
		return horas_asignadas * empleado.getPerfil().getTasa_standard();
	}

	public double margenPrevisto() {
		if (proyecto == null) return 0;
		return proyecto.margenPrevisto();
	}

	public double procentageMargenPrevisto() {
		if (proyecto == null) return 0;
		return proyecto.procentageMargenPrevisto();
	}

	public double margenReal() {
		if (proyecto == null) return 0;
		return proyecto.margenReal();
	}

	public double porcentajeMargenReal() {
		if (proyecto == null) return 0;
		return proyecto.porcentajeMargenReal();
	}

	public double diferenciaGastos() {
		if (proyecto == null) return 0;
		return proyecto.diferenciaGastos();
	}

	public int diferenciaDiasFinPrevistoReal() {
		if (proyecto == null) return 0;
		return proyecto.diferenciaDiasFinPrevistoReal();
	}

}
