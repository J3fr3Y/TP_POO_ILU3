package cartes;

public abstract class Probleme extends Carte {
	private Type type;

	protected Probleme(Type type) {
		this.type = type;
	}

	public Type getType() {
		return type;
	}
	

	@Override
	public boolean equals(Object obj) {
		//les objets n'ont pas la même classe
		if(!super.equals(obj)) {
			return false;
		}
		//Les objets ont la même classe, on compare leur Types
		Probleme carte = (Probleme) obj;
		return type == carte.type;
	}
	
	
	
	
}
