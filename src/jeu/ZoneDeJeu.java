package jeu;

import java.util.ArrayList;
import java.util.List;

import cartes.Attaque;
import cartes.Bataille;
import cartes.Borne;
import cartes.Carte;
import cartes.DebutLimite;
import cartes.FinLimite;
import cartes.Limite;
import cartes.Parade;

public class ZoneDeJeu {
	private List<Limite> pileLimites = new ArrayList<>();
	private List<Bataille> pileBataille = new ArrayList<>();
	private List<Borne> bornes = new ArrayList<>();
	
	public int donnerLimitationVitesse() {
		if(pileLimites.isEmpty() || pileLimites.getLast() instanceof FinLimite){
			return 200;
		}else {
			return 50;
		}
	}
	
	public int donnerKmParcourus() {
		int km = 0;
		for(Borne borne : bornes) {
			km += borne.getKm();
		}
		return km;
	}
	
	public void deposer(Carte c) {
		if(c instanceof Borne borne) {
			bornes.add(borne);
		}else if(c instanceof Limite limite) {
			pileLimites.add(limite);
		}else if(c instanceof Bataille bataille) {
			pileBataille.add(bataille);
		}
	}
	
	
	public boolean peutAvancer() {
		return !pileBataille.isEmpty() && Cartes.FEU_VERT.equals(pileBataille.getLast());
		
	}
	
	private boolean estDepotFeuVertAutorise() {
		if(pileBataille.isEmpty()) {
			return true;
		}
		Bataille sommet = pileBataille.getLast();
		return Cartes.FEU_ROUGE.equals(sommet) || (sommet instanceof Parade && !Cartes.FEU_VERT.equals(sommet));
	}
		
	private boolean estDepotBorneAutorise(Borne borne) {
		return peutAvancer()
				&& 
				borne.getKm() <= donnerLimitationVitesse() 
				&&
				donnerKmParcourus() + borne.getKm() <= 1000 ;
	}
	
	private boolean estDepotLimiteAutorise(Limite limite) {
		if(pileLimites.isEmpty()) {
			return limite instanceof DebutLimite;
		}
		Limite sommet = pileLimites.getLast();
		
		if(limite instanceof DebutLimite && sommet instanceof FinLimite) {
			return true;
		}else if(limite instanceof FinLimite && sommet instanceof DebutLimite) {
			return true;
		}else {
			return false;
		}
		
	}
	
	private boolean estDepotBatailleAutorise(Bataille bataille) {
		if (bataille instanceof Attaque) {
			return peutAvancer();
		} else if (bataille instanceof Parade) {
			if (bataille.equals(Cartes.FEU_VERT)) {
				return estDepotFeuVertAutorise();
			}
		}

		if (!pileBataille.isEmpty()) {
			Bataille sommet = pileBataille.getLast();
			if (sommet instanceof Attaque) {
				if (sommet.getType().equals(bataille.getType())) {
					return true;
				}
			}
		}
		
		return false;
	}
	
	
	public boolean estDepotAutorise(Carte carte) {
		if(carte instanceof Borne borne) {
			return estDepotBorneAutorise(borne);
		} else if(carte instanceof Limite limite) {
			return estDepotLimiteAutorise(limite);
		}else if(carte instanceof Bataille bataille) {
			return estDepotBatailleAutorise(bataille);
		}else {
			return false;
		}
	}



}
