package esdic14;

import java.util.Scanner;

public class SalaCinemaTest {

	public static void main(String[] args) {
		
		SalaCinema miaSalaCinema = new SalaCinema();
		Scanner input = new Scanner(System.in);
		
		// inizializzazione dll'istanza miaSalaCinema
		System.out.print("Inserisci il numero di spettatori (almeno 1 e al massimo 300, capienza massima della sala): ");
		miaSalaCinema.setSpettatori(input.nextInt());
		miaSalaCinema.stampaRiepilogo();
		
		input.close();
		System.exit(0);
	}

}
