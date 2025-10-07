package Gestor;

import java.io.File;
import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner peter = new Scanner(System.in);
		int option;
		do {
			gestor.showMenu();
			option = peter.nextInt();
			peter.nextLine();
			
			switch (option) {
			case 1: {
				System.out.println("Escriba el nombre del archivo: ");
				gestor.createFile(peter.nextLine());
				break;	
			}
			case 2: {
				System.out.println("Escriba el nombre de la carpeta: ");
				gestor.createFolder(peter.nextLine());
			}
			case 0:
				System.out.println("Saliendo");
			default:
				System.out.println("Opcion no valida");
			}
			
		} while (option != 0);//siempre y cuando no escribas 0, se mostrara en loop el menu
		
	}

}
