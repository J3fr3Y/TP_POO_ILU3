package testsFonctionnels;
import cartes.JeuDeCartes;
public class TestJeuDeCartes {

	
	public static void main(String[] args) {
		//Test affichageJeuDeCartes
		JeuDeCartes jeu = new JeuDeCartes();
		System.out.println(jeu.affichageJeuDeCartes());
		
		//Test checCount
		System.out.println(jeu.checkCount());
	}

}
