package jeu;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

import cartes.Carte;

public class Sabot implements Iterable<Carte> {
	
	private Carte [] cartes;
	private int nbCartes = 0;
	
	//attributs interface Iterable
	private int nbOperations = 0;
	
	@Override
	public Iterator<Carte> iterator(){
		return new Iterateur();
	}
	
	
	public Sabot(Carte...cartes) {
		nbCartes = cartes.length;
		this.cartes = new Carte[nbCartes];
		
		int i = 0;
		for(Carte carte: cartes) {
			this.cartes[i++] = carte;
		}
	}
	
	
	//Méthodes classe Sabot
	public boolean estVide() {
		return nbCartes == 0;
	}
	
	public void ajouterCarte(Carte carte) {
		//depassement de capacité	
		if(nbCartes >= cartes.length) {
			throw new IllegalStateException("Dépassement Capacité maximale");
		} else {
			cartes[nbCartes++] = carte;
			nbOperations++;
		}
	}
	
	public Carte piocher() {
		//On pioche la premiere carte
		if(!estVide()) {
			//1er carte: Carte carte = cartes[0] ;
			Iterator<Carte> it = iterator();
			Carte carte = it.next();//1er carte
			it.remove();
			return carte;
		} else {
			throw new NoSuchElementException("On ne peut plus piocher de cartes");
		}
	}
	//
	
	//Iterator: Classe interne Iterateur
	public class Iterateur implements Iterator<Carte>{

		private int indiceIterateur = 0;
		private int nbOperationsReference = nbOperations;
		private boolean nextEffectue = false;
		
		@Override
		public boolean hasNext() {
			return indiceIterateur < nbCartes;
		}

		@Override
		public Carte next() {
			verificationConcurrence();
			if(hasNext()) {
				Carte carte = cartes[indiceIterateur];
				indiceIterateur++;
				nextEffectue = true;
				
				return carte;
			} else {
				throw new NoSuchElementException("Plus de cartes dans le Sabot");
			}
		}
		
		@Override
		public void remove() {
			verificationConcurrence();
			if(nbCartes < 1 || !nextEffectue) {
				throw new IllegalStateException("Impossible d'enlever une carte");
			} else {
				//Carte carte = cartes[indiceIterateur];
				
				for(int i = indiceIterateur - 1; i < nbCartes - 1; i++) {
					cartes[i] =  cartes[i+1];
				}
				nbCartes--;
				indiceIterateur--;
				cartes[nbCartes] = null;//on nettoie la case memoire
				nextEffectue = false;
				
				
				nbOperations++;
				nbOperationsReference++;
			}
		}
		
		public void verificationConcurrence() {
			if(nbOperations != nbOperationsReference) {
				throw new ConcurrentModificationException();
			}
		}
		
		
	}
	
	
}
