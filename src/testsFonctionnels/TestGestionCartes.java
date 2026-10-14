package testsFonctionnels;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import cartes.Carte;
import cartes.JeuDeCartes;
import utils.GestionCartes;

public class TestGestionCartes {

	public static <T> void testerMelangeEtRassemblement(List<T> listeInit){
		List<T> liste = new ArrayList<>(listeInit);
		
		System.out.println("Liste initiale: " + listeInit);

		//melange la liste
		liste = GestionCartes.melanger(liste);
		System.out.println("Liste mélangée: " + liste);
		System.out.println("Liste mélangée sans erreur? " 
				+ GestionCartes.verifierMelange(listeInit, liste));
		
		//rassemblement
		liste = GestionCartes.rassembler(liste);
		System.out.println("Liste rassemblé: " + liste);
		System.out.println("Élements rassemblés sans erreur? " 
				+ GestionCartes.verifierRassemblement(liste));
		System.out.println("Quantités conservées après rassemblement ? "
		        + GestionCartes.verifierMelange(listeInit, liste));
		
	}
	public static void main(String[] args) {
		JeuDeCartes jeu = new JeuDeCartes();
		List<Carte> cartes = new LinkedList<>();
		
		/*
		for(Carte carte: jeu.donnerCartes()) {
			cartes.add(carte);
		}*/
		
		//ajoute tout les cartes dans la liste cartes
		Collections.addAll(cartes, jeu.donnerCartes());
		
		testerMelangeEtRassemblement(cartes);
		System.out.println("\nTests verifier rassemblement:");
		
		System.out.println("[] : "
                + GestionCartes.verifierRassemblement(List.of())
                + " — attendu : true");

        System.out.println("[1, 1, 2, 1, 3] : "
                + GestionCartes.verifierRassemblement(List.of(1, 1, 2, 1, 3))
                + " — attendu : false");

        System.out.println("[1, 4, 3, 2] : "
                + GestionCartes.verifierRassemblement(List.of(1, 4, 3, 2))
                + " — attendu : true");

        System.out.println("[1, 1, 2, 3, 1] : "
                + GestionCartes.verifierRassemblement(List.of(1, 1, 2, 3, 1))
                + " — attendu : false");
		
	}
}
