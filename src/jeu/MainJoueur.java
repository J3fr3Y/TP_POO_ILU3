package jeu;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import cartes.Carte;

public class MainJoueur implements Iterable<Carte>{
	private List<Carte> listeCartes = new ArrayList<>();
	
	public void prendre(Carte carte) {
		listeCartes.add(carte);
	}
	
	public void jouer(Carte carte) {
		assert listeCartes.contains(carte);
		
		listeCartes.remove(carte);
	}
	
	@Override
	public String toString() {
		StringBuilder string = new StringBuilder();
		for(Carte carte: listeCartes) {
			string.append(carte);
			string.append(" ");
			string.append("\n");
		}
		
		return string.toString();
	}

	@Override
	public Iterator<Carte> iterator() {
		return listeCartes.iterator() ;
	}
	
	
}
