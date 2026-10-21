package jeu;

import java.util.ArrayList;
import java.util.List;


import cartes.Bataille;
import cartes.Borne;
import cartes.FinLimite;
import cartes.Limite;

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
	
	
}
