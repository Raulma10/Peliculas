package com.example.peliculas.entity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "usuarios")
public class Usuario implements UserDetails{

	@Id
	@Email
	@NotBlank(message="Email obligatorio")
	private String email;

	@NotBlank(message="Nombre obligatorio")
	private String nombre;	
	
	@NotBlank(message="Apellido obligatorio")
	private String apellido1;

	private String apellido2;
	
	@NotBlank(message="Contraseña obligatoria")
	@Pattern(
    regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-={}\\[\\]:;\"'<>,.?/]).{8,}$",
    message = "La contraseña debe tener al menos 8 caracteres, una mayúscula, una minúscula, un número y un símbolo")
	private String password;

	@NotNull(message="Fecha de nacimiento obligatoria")
	@Min(value = 1900, message = "El año debe ser válido")
	@Max(value = 2026, message = "El año no puede ser futuro")
	private int anioNacimiento;

	@Pattern(regexp = "^[0-9]{9}$", message = "El teléfono debe tener 9 cifras")
	private String telefono;

	@ManyToMany(cascade = {jakarta.persistence.CascadeType.MERGE, jakarta.persistence.CascadeType.PERSIST})
	private List<Pelicula> peliculasFav = new ArrayList<>();	

	@OneToMany(mappedBy = "receptor", cascade = CascadeType.ALL)
	private List<PeliculaRecibida> peliculasRecibidas = new ArrayList<>();
	
	public Usuario(String nombre, String apellido1, String apellido2, String email, String password, int anioNacimiento, String telefono) {
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.email = email;
		this.password=password;
		this.anioNacimiento = anioNacimiento;
		this.telefono=telefono;
	}

	public String getNombre() {return nombre;}

	public void setNombre(String nombre) {this.nombre = nombre;}

	public String getApellido1() {return apellido1;}

	public void setApellido1(String apellido1) {this.apellido1 = apellido1;}

	public String getApellido2() {return apellido2;}

	public void setApellido2(String apellido2) {this.apellido2 = apellido2;}

	public String getEmail() {return email;}

	public void setEmail(String email) {this.email = email;}

	public int getAnioNacimiento() {return anioNacimiento;}

	public void setAnioNacimiento(int anioNacimiento) {this.anioNacimiento = anioNacimiento;}


	public String getPassword() {return password;}

	public void setPassword(String password) {this.password = password;}
	
	public String getTelefono() {return telefono;}

	public void setTelefono(String telefono) {this.telefono = telefono;}


	public List<Pelicula> getPeliculasFav() {return peliculasFav;}


	public void setPeliculasFav(List<Pelicula> peliculasFav) {this.peliculasFav = peliculasFav;}
	
	public void aniadirPelicula(Pelicula p) {
		this.peliculasFav.add(p);
	}

	 @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {return List.of();}
	@Override
	public boolean isAccountNonExpired(){return true;}
	@Override
	public boolean isAccountNonLocked(){return true;}
	@Override
	public boolean isCredentialsNonExpired(){return true;}
	@Override
	public boolean isEnabled(){return true;}
    @Override
    public String getUsername() {return email;}
	
	@Override
	public String toString() {
		return "Usuario [email=" + email + ", nombre=" + nombre + ", apellido=" + apellido1 + ", peliculas=" + peliculasFav+ "]";
	}
}