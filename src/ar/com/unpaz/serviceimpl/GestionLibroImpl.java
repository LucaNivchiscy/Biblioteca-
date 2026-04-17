package ar.com.unpaz.serviceimpl;

import java.util.List;

import ar.com.unpaz.repository.LecturaArchivos;
import ar.com.unpaz.service.GestionLibroService;
import ar.com.unpaz.model.Libro;

public class GestionLibroImpl implements GestionLibroService {
	private List<Libro> libros;

	public GestionLibroImpl(LecturaArchivos repositorio) {
		this.libros = repositorio.lectura();
	}
	
	@Override
	public void listarLibros() {
		for (Libro libro : libros) {
			System.out.println(libro);
		}
	}

	@Override
	public Libro obtenerLibro(String codigo) {
		for (Libro libro : libros) {
			if (libro.getCodigo().equals(codigo)) {
				
				return libro;
			}
		}
		System.out.println("Libro no encontrado");
		return null;
	}

	@Override
		public void cambiarEstado(String codigo, boolean devuelto) {
		Libro libro = obtenerLibro(codigo);
		if (libro == null) {
			return;
		}
		if (libro.getEstado() == devuelto) {
			System.out.println("El libro ya esta en el estado solicitado.");
			return;
		}
		libro.setEstado(devuelto);
		if (devuelto) {
			System.out.println("Libro devuelto correctamente.");
		} else {
			System.out.println("Libro prestado correctamente.");
		}
	}

	@Override
	public void mostrarPrestados() {
		for (Libro libro : libros) {
			if (!libro.getEstado()) {
				System.out.println(libro);
			}
		}
		
	}

	@Override
	public void cantidadLibrosPrestados() {
		int contador = 0;
		for (Libro libro : libros) {
			if (!libro.getEstado()) {
				contador++;
			}
		}
		System.out.println("Cantidad de libros prestados: " + contador);
		
	}

	@Override
	public void libroAntiguo() {
		Libro libroAntiguo = null;
		for (Libro libro : libros) {
			//en la primera iteracion entra, luego compara la fecha de publicacion del libro actual con la del libro antiguo, si es menor, actualiza el libro antiguo.
			if (libroAntiguo == null || libro.getPublicacion().compareTo(libroAntiguo.getPublicacion()) < 0) {
				libroAntiguo = libro;
			}
		}
		System.out.println("El libro más antiguo es: " + libroAntiguo);
		
	}
	
	
	

}
