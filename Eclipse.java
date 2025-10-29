package entornos_trabajo;

import java.util.Scanner;

public class HolaMundo {	
		public static void main(String[] args) {
			String Nombre;
			Scanner s = new Scanner (System.in);
			System.out.println("Hola Mundo");
			System.out.println("¿Como te llamas?"); 
			Nombre = s.nextLine();
			s.close();
			System.out.println("Encantado de conocerte " + Nombre + ".");
		}
}
