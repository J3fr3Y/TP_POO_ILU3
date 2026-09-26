package testsFonctionnels;

import cartes.Carte;
import cartes.JeuDeCartes;
import jeu.Sabot;
public class testSabot {

	public static void main(String[] args) {
		JeuDeCartes jeu = new JeuDeCartes();
		Carte [] cartes = jeu.donnerCartes();
		Sabot sabot = new Sabot(cartes);
		
		Carte cartePiochee;
		//Test question a:
		while(!sabot.estVide()) {
			cartePiochee = sabot.piocher();
			System.out.println("je pioche " + cartePiochee);
		}
		
		
		
		
		
	}

}
