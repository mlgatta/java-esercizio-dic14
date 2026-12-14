package esdic14;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SalaCinema {
	
	// variabili globali private per incapsulamento
	private int maxPosti = 300;
	private int spettatori;
	private int fuoriSala;
	private List<Integer> listaSinistra = new ArrayList<>();
	private List<Integer> listaCentrale = new ArrayList<>();
	private List<Integer> listaDestra = new ArrayList<>();
	
	Scanner input = new Scanner(System.in);
	
	// faccio il controllo del numero di spettatori, e distribuisco i biglietti equamente tra le zone della sala
	public void setSpettatori(int spettatori) {
		boolean ancora = true;
		
		do { 
			if (spettatori <= 0) { // se il valore immesso non è valido
				System.out.println("Il numero di spettatori deve essere almeno 1.");
				System.out.print("Inserisci il numero di spettatori: ");
				spettatori = input.nextInt();
				input.nextLine();
			} else { // altrimenti
				if (spettatori > maxPosti) { // se il valore immesso supera il massimo dei posti
					fuoriSala = spettatori - maxPosti; // 1. salvo nella variabile fuoriSala il valore degli spettatori rimasti fuori dalla sala
					this.spettatori = maxPosti; // 2. porto il valore degli spettatori al massimo quindi come la capienza totale
					System.out.println("Raggiunto numero limite di spettatori. Sala al completo."); // messaggio di avviso
				} else {
					fuoriSala = 0;
					this.spettatori = spettatori; // Salvo il valore nella variabile spettatori
				}

				assegnaBiglietti();

				ancora = false;
			}
		} while (ancora);
		
	}	
	
	public int getSpettatori() {
		return spettatori;
	}
	
	public int getFuoriSala() {
	    return fuoriSala;
	}
	
	
	public void assegnaBiglietti() {
		// tengo traccia della zona (0 = sinistra, 1 = centrale, 2 = destra)
		int zona = 0;

		// genero un biglietto alla volta da 1 fino al numero di spettatori in sala
		for (int biglietto = 1; biglietto <= getSpettatori(); biglietto++) {
			if (zona == 0) {
				getListaSinistra().add(biglietto);
			} else if (zona == 1) {
				getListaCentrale().add(biglietto);
			} else {
				getListaDestra().add(biglietto);
			}
			
			// passo alla zona successiva
			zona++;
			
			// dopo la zona 2 (destra), torna a 0 (sinistra) per ricominciare il giro
			if (zona == 3) {
				zona = 0;
			}
		}
	}
	
	// stampo l'ArrayList sinistra
	public void stampaListaSinistra() {
		for (int i = 0; i < getListaSinistra().size(); i++) {
			System.out.print(getListaSinistra().get(i) + " ");
		}
		System.out.println();
	}
	
	public List<Integer> getListaSinistra() {
		return listaSinistra;
	}
	
	// stampo l'ArrayList centrale
	public void stampaListaCentrale() {
		for (int i = 0; i < getListaCentrale().size(); i++) {
			System.out.print(getListaCentrale().get(i) + " ");
		}
		System.out.println();
	}
	
	public List<Integer> getListaCentrale() {
		return listaCentrale;
	}
	
	// stampo l'ArrayList destra
	public void stampaListaDestra() {
		for (int i = 0; i < getListaDestra().size(); i++) {
			System.out.print(getListaDestra().get(i) + " ");
		}
		System.out.println();
	}
	
	public List<Integer> getListaDestra() {
		return listaDestra;
	}
	
	public void stampaRiepilogo() {
		System.out.print("Zona sinistra: ");
		stampaListaSinistra();

		System.out.print("Zona centrale: ");
		stampaListaCentrale();

		System.out.print("Zona destra: ");
		stampaListaDestra();

		System.out.println("Assegnati " + getListaSinistra().size() + " posti a sinistra, " + getListaCentrale().size() + " posti al centro, " + getListaDestra().size() + " posti a destra;");
		System.out.println("totale " + getSpettatori() + " spettatori.");
		
		if (getFuoriSala() > 0) {
            System.out.println("Non hanno trovato posto " + getFuoriSala() + " spettatori (sala al completo).");
		}
	}

}
