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
@Table(name="EMPLEADOS")
public class Empleado {

	@Id
	@Column(name="ID_EMPL")
	private int id_empleado;
	@Column(name="FECHA_INGRESO")
	private LocalDate fecha_ingreso;
	@Column(name="SALARIO")
	private double salario;
	@Column(name="PASSWORD")
	private String password;
	@Column(name="EMAIL")
	private String email;
	@Column(name="GENERO")
	private char genero;
	@Column(name="APELLIDOS")
	private String apellidos;
	@Column(name="NOMBRE")
	private String nombre;
	//FKs
	@ManyToOne
	@JoinColumn(name="ID_DEPAR")
	private Departamento departamento;
	@Column(name="ID_PERFIL")
	private int id_perfil;
	@ManyToOne
	@JoinColumn(name="ID_PERFIL", insertable=false, updatable=false)
	private Perfil perfil;
	
	
	public Empleado() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @return the departamento
	 */
	public Departamento getDepartamento() {
		return departamento;
	}


	/**
	 * @param departamento the departamento to set
	 */
	public void setDepartamento(Departamento departamento) {
		this.departamento = departamento;
	}


	/**
	 * @return the id_perfil
	 */
	public int getId_perfil() {
		return id_perfil;
	}

	/**
	 * @param id_perfil the id_perfil to set
	 */
	public void setId_perfil(int id_perfil) {
		this.id_perfil = id_perfil;
	}

	/**
	 * @return the perfil
	 */
	public Perfil getPerfil() {
		return perfil;
	}

	/**
	 * @return the fecha_ingreso
	 */
	public LocalDate getFecha_ingreso() {
		return fecha_ingreso;
	}

	/**
	 * @param fecha_ingreso the fecha_ingreso to set
	 */
	public void setFecha_ingreso(LocalDate fecha_ingreso) {
		this.fecha_ingreso = fecha_ingreso;
	}

	/**
	 * @return the salario
	 */
	public double getSalario() {
		return salario;
	}

	/**
	 * @param salario the salario to set
	 */
	public void setSalario(double salario) {
		this.salario = salario;
	}

	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * @param password the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param email the email to set
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * @return the genero
	 */
	public char getGenero() {
		return genero;
	}

	/**
	 * @param genero the genero to set
	 */
	public void setGenero(char genero) {
		this.genero = genero;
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
	 * @return the id_empleado
	 */
	public int getId_empleado() {
		return id_empleado;
	}

	/**
	 * @param id_empleado the id_empleado to set
	 */
	public void setId_empleado(int id_empleado) {
		this.id_empleado = id_empleado;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id_empleado);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Empleado))
			return false;
		Empleado other = (Empleado) obj;
		return id_empleado == other.id_empleado;
	}
	
	@Override
	public String toString() {
		return "Empleado [id_empleado=" + id_empleado + ", fecha_ingreso=" + fecha_ingreso + ", salario=" + salario
				+ ", password=" + password + ", email=" + email + ", genero=" + genero + ", apellidos=" + apellidos
				+ ", nombre=" + nombre + ", departamento=" + departamento + ", id_perfil=" + id_perfil + "]";
	}

	
	////////////////////////////////////////////////////////////
	// Métodos propios, creo que van en las interfaces, los hago por si os sirven
	// //////////////////////////////////////////////////////////
	
	public double salarioMensual(int meses) {
		return salario * meses;
	}
	
	public String literalGenero() {
	    switch (genero) {
	        case 'M': return "Masculino";
	        case 'F': return "Femenino";
	        default:  return "No especificado";
	    }
	}
	
	public String nombreCompleto() {
		return nombre + " " + apellidos;
	}
}
