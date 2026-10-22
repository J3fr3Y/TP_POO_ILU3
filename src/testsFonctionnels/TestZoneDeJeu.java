package testsFonctionnels;

import cartes.Borne;
import cartes.DebutLimite;
import cartes.FinLimite;
import jeu.Joueur;
import jeu.ZoneDeJeu;

public class TestZoneDeJeu {

	public static void main(String[] args) {
		ZoneDeJeu zoneJeu = new ZoneDeJeu();
		Joueur joueur = new Joueur("Player 1", zoneJeu);
		
		Borne borne25 = new Borne(25);
		Borne borne50 = new Borne(50);
		Borne borne75 = new Borne(75);
		
		
		
		joueur.deposer(borne25);
		System.out.println("Deposer carte 25 km");
		joueur.deposer(borne50);
		System.out.println("Deposer carte 50 km");
		joueur.deposer(borne75);
		System.out.println("Deposer carte 75 km");
		System.out.println("Total des bornes : " + zoneJeu.donnerKmParcourus());
		
		//test donnerKmParcourus de la classe Joueur
		System.out.println("Total des bornes : " + joueur.donnerKmParcourus());
		//aucune limite
		System.out.println("Limite :" + zoneJeu.donnerLimitationVitesse());
		
		//limite 50
		DebutLimite limite = new DebutLimite();
		zoneJeu.deposer(limite);
		System.out.println("Limite :" + zoneJeu.donnerLimitationVitesse());

		//ajout finLimite
		FinLimite finLimite = new FinLimite();
		zoneJeu.deposer(finLimite);
		System.out.println("Limite : " + zoneJeu.donnerLimitationVitesse());
		
		
		
		
	}

}
