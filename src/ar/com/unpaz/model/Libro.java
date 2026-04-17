package ar.com.unpaz.model;

public class Libro {
	private String codigo;
	private String titulo;
	private String autor;
	private String publicacion;
	private boolean estado;
	
	public Libro() {
		
	}
	
	@Override
	public String toString() {
		String estadoTexto = estado ? "Devuelto" : "Prestado";

		return String.format(
			"Codigo: %-10s | Titulo: %-20s | Autor: %-20s | Año: %-4s | Estado: %s",
			codigo, titulo, autor, publicacion, estadoTexto
		);
	}
	
	
	
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getAutor() {
		return autor;
	}
	public void setAutor(String autor) {
		this.autor = autor;
	}
	public String getPublicacion() {
		return publicacion;
	}
	public void setPublicacion(String publicacion) {
		this.publicacion = publicacion;
	}
	public boolean getEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	
	
		
}
