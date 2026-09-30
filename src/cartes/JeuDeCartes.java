package cartes;

public class JeuDeCartes {
	private Configuration[] configurations;
	

	public JeuDeCartes() {
		configurations = new Configuration[19];
		
		int i = 0;
		//Cartes bornes
		configurations[i++] = new Configuration(new Borne(25),10);
		configurations[i++] = new Configuration(new Borne(50), 10);
		configurations[i++] = new Configuration(new Borne(75), 10);
		configurations[i++] = new Configuration(new Borne(100), 12);
		configurations[i++] = new Configuration(new Borne(200), 4);
		
		//Cartes parades
		configurations[i++] = new Configuration(new Parade(Type.FEU), 14);//feu vert
		configurations[i++] = new Configuration(new FinLimite(), 6);//fin limite
		configurations[i++] = new Configuration(new Parade(Type.ESSENCE),6);//bidon d'essence
		configurations[i++] = new Configuration(new Parade(Type.CREVAISON), 6);//roue de secours
		configurations[i++] = new Configuration(new Parade(Type.ACCIDENT), 6);//réparation
		
		//carres attaques
		configurations[i++] = new Configuration(new Attaque(Type.FEU),5);//feu rouge
		configurations[i++] = new Configuration(new DebutLimite(), 4);//debut limite
		configurations[i++] = new Configuration(new Attaque(Type.ESSENCE),3);//panne d'essence
		configurations[i++] = new Configuration(new Attaque(Type.CREVAISON),3);//crevaison
		configurations[i++] = new Configuration(new Attaque(Type.ACCIDENT),3);//accident
		
		//cartes bottes
		configurations[i++] = new Configuration(new Botte(Type.FEU),1);//prioritaire
		configurations[i++] = new Configuration(new Botte(Type.ESSENCE),1);//citerne
		configurations[i++] = new Configuration(new Botte(Type.CREVAISON),1);//increvable
		configurations[i++] = new Configuration(new Botte(Type.ACCIDENT),1);//as du volant
	}
	
	//Méthodes
	public String affichageJeuDeCartes() {
		//Utilisation de StringBuilder pour faire l'affichage du jeu
		StringBuilder affichage = new StringBuilder("JEU:\n\n");
		for(Configuration config: configurations) {
			//Format affichage
			affichage.append(config.getNbExemplaires());
			affichage.append(" ");
			affichage.append(config.getCarte());
			affichage.append("\n");
		}
		return affichage.toString();
		
	}
	
	public Carte [] donnerCartes() {
		int totalCartes = 0;
		
		//Obtient nb total des cartes
		for(Configuration config: configurations) {
			totalCartes += config.getNbExemplaires();
			
		}
		
		Carte[] cartesRep = new Carte[totalCartes];
		
		//Index pour totalCartes remplir
		int i = 0;
		for(Configuration config: configurations) {
			//Ajout de toutes les carte pour chaque config
			//Index local pour chaque type de carte pour chaque config
			for(int j = 0; j < config.getNbExemplaires();j++) {
				cartesRep[i++] = config.getCarte();
			}
		}
		
		return cartesRep;
	}
	
	public boolean checkCount() {
		Carte [] cartes = donnerCartes();
		for(Configuration configuration: configurations) {
			int compteur = 0;
			for(Carte carte: cartes) {
				if(carte.equals(configuration.carte)) {
					compteur++;
				}
			}
			if(compteur != configuration.nbExemplaires) {
				return false;
			}
		}
		return true;
	}
	
	//Classe interne privée et statique
	private static class Configuration{
		private final int nbExemplaires;
		private final Carte carte;

		private Configuration(Carte carte,int nbExemplaires) {
			this.carte = carte;
			this.nbExemplaires = nbExemplaires;
		}

		public int getNbExemplaires() {
			return nbExemplaires;
		}

		public Carte getCarte() {
			return carte;
		}
		

	}
}
