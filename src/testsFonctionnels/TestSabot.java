package testsFonctionnels;

import java.util.Iterator;


import cartes.Carte;
import cartes.Botte;
import cartes.JeuDeCartes;
import cartes.Type;
import jeu.Sabot;
public class TestSabot {
	JeuDeCartes jeu = new JeuDeCartes();
	Carte [] cartes = jeu.donnerCartes();
	Sabot sabot = new Sabot(cartes);
	
	Carte cartePiochee;
	
	public void questionA() {
		//Test question a:
		System.out.println("Test a:\n");
				
		while(!sabot.estVide()) {
			cartePiochee = sabot.piocher();
			System.out.println("je pioche " + cartePiochee);
		}
	}
	
	public void questionB() {
		//Test question b: utilisant un itérateur et remove
		System.out.println("Test b:\n");
		for(Iterator<Carte> it = sabot.iterator();it.hasNext();) {
			cartePiochee = it.next();
			System.out.println("je pioche " + cartePiochee);
			it.remove();
		}
	}
	
	public void questionC1() {
		//Test question c: exceptions
		System.out.println("Test c1:\n");
		try {
		for(Iterator<Carte> it = sabot.iterator();it.hasNext();) {
			Carte carte = it.next();
			System.out.println("je pioche " + carte);
			it.remove();
			cartePiochee = sabot.piocher();
		}
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	
	public void questionC2() {
		//Test question c: exceptions
		System.out.println("Test c2:\n");
		try {
			cartePiochee = sabot.piocher();
			for(Iterator<Carte> it = sabot.iterator();it.hasNext();) {
				Carte carte = it.next();
				System.out.println("je pioche " + carte);
				it.remove();
				sabot.ajouterCarte(new Botte(Type.ACCIDENT));
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		
	}

	public static void main(String[] args) {
		TestSabot testA = new TestSabot();
		TestSabot testB = new TestSabot();
		TestSabot testC1 = new TestSabot();
		TestSabot testC2 = new TestSabot();
		testA.questionA();
		testB.questionB();
		testC1.questionC1();
		testC2.questionC2();
		
	}

}
