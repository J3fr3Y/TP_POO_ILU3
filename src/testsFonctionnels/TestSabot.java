package testsFonctionnels;

import java.util.Iterator;

import cartes.Carte;
import cartes.JeuDeCartes;
import jeu.Sabot;
public class TestSabot {

	public static void main(String[] args) {
		JeuDeCartes jeu = new JeuDeCartes();
		Carte [] cartes = jeu.donnerCartes();
		Sabot sabot = new Sabot(cartes);
		
		Carte cartePiochee;
		
		//Test question a:
		System.out.println("Test a:\n");
		/* 
		while(!sabot.estVide()) {
			cartePiochee = sabot.piocher();
			System.out.println("je pioche " + cartePiochee);
		}*/
		
		//Test question b: utilisant un itérateur et remove
		System.out.println("Test b:\n");
		for(Iterator<Carte> it = sabot.iterator();it.hasNext();) {
			cartePiochee = it.next();
			System.out.println("je pioche " + cartePiochee);
			it.remove();
		}
		
		
		
	}

}
