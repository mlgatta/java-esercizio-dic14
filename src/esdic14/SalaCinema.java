package esdic14;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SalaCinema {
	
	// variabili globali private per incapsulamento
	private int maxPosti = 300;
	private int spettatori;
	private List<Integer> sinistra = new ArrayList<>();
	private List<Integer> centrale = new ArrayList<>();
	private List<Integer> destra = new ArrayList<>();
	
	Scanner input = new Scanner(System.in);
	
	// faccio il controllo del numero di spettatori, e distribuisco i biglietti equamente tra le zone della sala
	public void setSpettatori(int spettatori) {
		boolean ancora = true;
		// regola: il numero di spettatori immesso deve essere ovviamente maggiore di 0, e per forza di cose o minore o al massimo uguale al numero di posti consentiti in sala (quindi 300)
		do { // se il valore immesso è valido
			if (spettatori > 0 && spettatori <= maxPosti) {
				this.spettatori = spettatori; // Salvo il valore nella variabile spettatori
				
				// creo le tre nuove liste vuote per ripartire sempre da zero
				sinistra = new ArrayList<>();
				centrale = new ArrayList<>();
				destra = new ArrayList<>();
				
				// tengo traccia della zona, che faccio partire da 0, cosi ogni volta che incrementa di 1, passa a quella successiva (centrale, poi destra) fino a ripartire da sinistra
				int zona = 0;
				
				// genero un biglietto alla volta da 1 fino al numero di spettatori
				for (int biglietto = 1; biglietto <= spettatori; biglietto++) {
					if (zona == 0) {
						sinistra.add(biglietto);
					} else if (zona == 1) {
						centrale.add(biglietto);
					} else {
						destra.add(biglietto);
					}
					
					// passo alla zona successiva
					zona++;
					
					// dopo la zona 2 (destra), torna a 0 (sinistra) per ricominciare il giro
					if (zona == 3) {
						zona = 0;
					}
				}
				
				ancora = false;
			} else { // Se il numero è negativo o supera i 300 posti, rifiuto l'operazione e richiedo
				System.out.println("Inserisci un numero di spettatori valido. Gli spettatori devono essere almeno 1 e la capienza massima della sala è 300.");
				spettatori = input.nextInt();
				input.nextLine();
			}
		} while (ancora);
	
	}
	
	public int getSpettatori() {
		return spettatori;
	}
	
	public void stampaRiepilogo() {
		System.out.println("Zona sinistra: " + sinistra);

		System.out.println("Zona centrale: " + centrale);

		System.out.println("Zona destra: " + destra);

		System.out.println("Assegnati " + sinistra.size() + " posti a sinistra, " + centrale.size() + " posti al centro, " + destra.size() + " posti a destra;");
		System.out.println("totale " + spettatori + " spettatori.");
	}

}
