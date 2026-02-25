package Package;

import java.util.Random;
import java.util.Scanner;

public class AdivinarNumero {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int numero = 0, numeroRandom = 0;
		String opcionSalida = "";
		Random random = new Random();
		
		cicloPrincipal:
		while(true) {
			System.out.println("Bienvenido a el juego de adivinar el numero :)");
			ciclo0:
			while(true) {
				System.out.print("¿Quieres seguir jugando?(si / no): ");
				opcionSalida = sc.next();
				if(!opcionSalida.equalsIgnoreCase("si") && !opcionSalida.equalsIgnoreCase("no")) {
					System.out.println();
					System.out.println("Error, No existe esa opcion");
					System.out.println();
				}else {
					break ciclo0;
				}
			}
			
			if(opcionSalida.equalsIgnoreCase("si")) {
				// Creamos el numero
				numeroRandom = random.nextInt(100) + 1;
				
				System.out.println();
				System.out.println("///////////////////////////////");
				System.out.println();
				
				System.out.println("Intenta a divinar el numero, diviertete :D ");
				System.out.println();
				
				ciclo1:
				while(true) {
					try {
						System.out.print("¿Cual es el numero?: ");
						numero = sc.nextInt();
						if(numero == numeroRandom) {
							System.out.println("Adivinaste el numero :) el numero era: " + numeroRandom);
							break ciclo1;
							
						}else if(numeroRandom > numero) {
							System.out.println("El numero a adivinar es mayor:/");
							System.out.println();
							
						}else {
							System.out.println("El numero a adivinar es menor D:");
							System.out.println();
						}
						
					}catch(Exception ex) {
						System.out.println();
						System.out.println("Error, el valor ingresado no es numerico");
						System.out.println();
						sc.nextLine();
					}
				}
				
				System.out.println("");
				System.out.println("///////////////////////////////");
				System.out.println();
				
				
			}else {
				break cicloPrincipal;
			}
		}
	}

}
