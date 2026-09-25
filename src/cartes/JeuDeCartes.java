package cartes;

public class JeuDeCartes {
	private Configuration[] configuration;
	

	private JeuDeCartes() {
		configuration = new Configuration[19];
		
		int i = 0;
		//Cartes bornes
		configuration[i++] = new Configuration(new Borne(25),10);
		configuration[i++] = new Configuration(new Borne(50), 10);
		configuration[i++] = new Configuration(new Borne(75), 10);
		configuration[i++] = new Configuration(new Borne(100), 12);
		configuration[i++] = new Configuration(new Borne(200), 4);
		
		//Cartes parades
		configuration[i++] = new Configuration(new Parade(Type.FEU), 14);//feu vert
		configuration[i++] = new Configuration(new Parade(Type.ESSENCE),6);//bidon d'essence
		configuration[i++] = new Configuration(new Parade(Type.CREVAISON), 6);//roue de secours
		configuration[i++] = new Configuration(new Parade(Type.ACCIDENT), 6);//réparation
		
		//carres attaques
		configuration[i++] = new Configuration(new Attaque(Type.FEU),5);//feu rouge
		configuration[i++] = new Configuration(new Attaque(Type.ESSENCE),3);//panne d'essence
		configuration[i++] = new Configuration(new Attaque(Type.CREVAISON),3);//crevaison
		configuration[i++] = new Configuration(new Attaque(Type.ACCIDENT),3);//accident
		
		//cartes bottes
		configuration[i++] = new Configuration(new Botte(Type.FEU),1);//prioritaire
		configuration[i++] = new Configuration(new Botte(Type.ESSENCE),1);//citerne
		configuration[i++] = new Configuration(new Botte(Type.CREVAISON),1);//increvable
		configuration[i++] = new Configuration(new Botte(Type.ACCIDENT),1);//as du volant
		
		//limites
		configuration[i++] = new Configuration(new DebutLimite(), 4);
		configuration[i++] = new Configuration(new FinLimite(), 4);
		
	}

	public String affichageJeuDeCartes() {
		//Utilisation de StringBuilder pour faire l'affichage du jeu
		StringBuilder affichage = new StringBuilder("JEU:\n\n");
		for(Configuration config: configuration) {
			//Format affichage
			affichage.append(config.getNbExemplaires());
			affichage.append(" ");
			affichage.append(config.getCarte());
		}
		return affichage.toString();
		
	}
	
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
