package entidades;

import java.sql.Date;

public class Sucursales {
	
	private int id;
    private String nombre;
    private String region;
    private String provincia;
    private String distrito;
    private String direccion;
    private Date fechaRegistro;
    private String gerente;
    private String dni;
    private boolean estado;
    
	public Sucursales() {
		super();
		
	}

	public Sucursales(int id, String nombre, String region, String provincia, String distrito, String direccion,
			Date fechaRegistro, String gerente, String dni, boolean estado) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.region = region;
		this.provincia = provincia;
		this.distrito = distrito;
		this.direccion = direccion;
		this.fechaRegistro = fechaRegistro;
		this.gerente = gerente;
		this.dni = dni;
		this.estado = estado;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getDistrito() {
		return distrito;
	}

	public void setDistrito(String distrito) {
		this.distrito = distrito;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public Date getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public String getGerente() {
		return gerente;
	}

	public void setGerente(String gerente) {
		this.gerente = gerente;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public boolean isEstado() {
		return estado;
	}

	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	
	


}
