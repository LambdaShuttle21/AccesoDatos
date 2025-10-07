package Gestor;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class gestor {

	public static void showMenu() {
		System.out.println("Bienvenido al menu de manejo de ficheros");
		System.out.println("1. Escriba 1 si quiere crear un archivo: ");
		System.out.println("2. Escriba 2 si quiere crear una carpeta: ");
		System.out.println("Escriba 0 para salir del programa");
	}

	public static void createFile(String nombre) {
		File archivo = new File(nombre);
		try {
			if (archivo.createNewFile()) {
				System.out.println("Archivo creado" + archivo.getName());
			} else {
				System.out.println("Fallo en la creacion del archivo");
			}
		} catch (IOException e) {
			System.out.println("Error al crear el archivo");
		}
	}

	public static void createFolder(String nombre) {
		File carpeta = new File(nombre);
		if (carpeta.mkdir()) {
			System.out.println("Carpeta creada: " + carpeta.getName());
		} else {
			System.out.println("No se pudo crear la carpeta");
		}
	}

	public static void deleteFolder(String ruta, String nombre) {
		File folder = new File(ruta);
		Scanner peter = new Scanner(System.in);
		boolean existe = false;

		do {

			if (folder.exists() && folder.isDirectory()) {
				System.out.println("El directorio existe");
				System.out.println("Escriba el nombre del folder a eliminar");
				String carpetaAEliminar = peter.nextLine();

				if (folder.getName().equalsIgnoreCase(carpetaAEliminar)) {
					System.out.println("Carpeta eliminada");
					folder.delete();
					existe = true;
				} else {
					System.out.println("La carpeta no se ha podido eliminar, error de sintaxis");
				}
			} else {
				System.out.println("El directorio no existe o no es un directorio(carpeta)");
			}
		} while (!existe);

	}

	public static void listFiles(String ruta, String extension) {
		File folder = new File(ruta);

		if (!folder.exists() && !folder.isDirectory()) {
			System.out.println("La carpeta no existe o si existe pero no es un directorio");
		} else {

			File[] files = folder.listFiles();
			ArrayList<File> filtered = new ArrayList<>();

			if (files != null) {
				for (File file : files) {// para cada file en "files" vamos a asignar temporalmente el elemento de forma dinamica en "file"
					if (file.isFile() && file.getName().toLowerCase().endsWith("." + extension.toLowerCase())) {// sufijo, o sea que el siguiente 
						 //char sea un "." y lo concateno con la extension deseada	
						filtered.add(file);// agrego el File temporal dentro de mi ArrayList
					} else {

					}
				}
			}

			if (!filtered.isEmpty()) {
				Iterator it = filtered.iterator();

				while (it.hasNext()) {
					File f = (File) it.next();
					System.out.println("Archivos con extension ." + extension + ":");
					System.out.println(f.getName());
				}
			} else {
				System.out.println("Dentro de la lista no se encontraron archivo con la extension ." + extension);
			}

		}

	}
}
