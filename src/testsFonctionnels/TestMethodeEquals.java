package testsFonctionnels;

import cartes.Carte;
import cartes.Parade;
import cartes.Attaque;
import cartes.Borne;
import cartes.Type;

public class TestMethodeEquals {

	
	
	public static void main(String[] args) {
		//test1
		Borne carte1 = new Borne(25);
		Borne carte2 = new Borne(25);
		
		System.out.println(carte1.equals(carte2));
		
		//test2
		Carte feuRouge1 = new Attaque(Type.FEU);
		Carte feuRouge2 = new Attaque(Type.FEU);

		System.out.println(feuRouge1.equals(feuRouge2));
		
		//test3
		Carte feuRouge = new Attaque(Type.FEU);
		Carte feuVert = new Parade(Type.FEU);
		
		System.out.println(feuRouge.equals(feuVert));
	}

}
