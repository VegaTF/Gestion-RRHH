package modelo.entities;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="PERFILES")
public class Perfil {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ID_PERFIL")
	private int id_perfil;

	@Column(name="NOMBRE")
	private String nombre;

	@Column(name="TASA_STANDARD")
	private double tasa_standard;


	public Perfil() {
	}


	public int getId_perfil() {
		return id_perfil;
	}

	public void setId_perfil(int id_perfil) {
		this.id_perfil = id_perfil;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getTasa_standard() {
		return tasa_standard;
	}

	public void setTasa_standard(double tasa_standard) {
		this.tasa_standard = tasa_standard;
	}


	@Override
	public int hashCode() {
		return Objects.hash(id_perfil);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (!(obj instanceof Perfil)) return false;
		Perfil other = (Perfil) obj;
		return id_perfil == other.id_perfil;
	}

	@Override
	public String toString() {
		return "Perfil [id_perfil=" + id_perfil + ", nombre=" + nombre + ", tasa_standard=" + tasa_standard + "]";
	}
}
