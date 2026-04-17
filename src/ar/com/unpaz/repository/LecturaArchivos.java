package ar.com.unpaz.repository;


import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import ar.com.unpaz.model.Libro;


public class LecturaArchivos {
	
	
	
	public List<Libro> lectura() {
		//lista vacia para almacenar los libros leidos del archivo
		List<Libro> lista = new ArrayList<Libro>();

		//crea toda la logica para leer el archivo, crear un libro por cada linea y agregarlo a la lista
		File sFile = new File("libros.txt");
		FileReader sFileReader;
		try {
			sFileReader = new FileReader(sFile);
			BufferedReader sBuffer = new BufferedReader(sFileReader);
			String linea = "";
			while((linea = sBuffer.readLine())!= null) {
				String[] lineaS = linea.split(",");
				Libro libro = new Libro();
				libro.setCodigo(lineaS[0]);
				libro.setTitulo(lineaS[1]);
				libro.setAutor(lineaS[2]);
				libro.setPublicacion(lineaS[3]);
				libro.setEstado(Boolean.parseBoolean(lineaS[4]));
				lista.add(libro);
			}
	
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return lista;
	}

}
