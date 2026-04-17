package ar.com.unpaz.service;
import ar.com.unpaz.model.*;
import ar.com.unpaz.repository.*;

import java.util.List;
public interface GestionLibroService {
	
	public void listarLibros();

	public Libro obtenerLibro(String codigo);

	public void cambiarEstado(String codigo, boolean devuelto);

	public void mostrarPrestados();

	public void cantidadLibrosPrestados();
	
	public void libroAntiguo();
	
}
