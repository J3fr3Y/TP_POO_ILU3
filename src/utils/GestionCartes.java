package utils;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Random;

public class GestionCartes {
	
	//methode extraire sur les liste
	public static <T> T extrairev1(List<T>  liste) {
		Random r = new Random();
		int tailleListe = liste.size();
		int randomIndex = r.nextInt(tailleListe);
					
		return liste.remove(randomIndex);
	}
	
	
	//methode extraire en exploitant ListIterator
	public static <T> T extrairev2(List<T> liste) {
		Random r = new Random();
		int tailleListe = liste.size();
		int randomIndex = r.nextInt(tailleListe);
		
		ListIterator<T> it = liste.listIterator();
		T elem = it.next();
		while(it.nextIndex() <= randomIndex) {
			elem = it.next();
		}
		it.remove();
		
		return elem;
		
	}
	
	//melange les cartes a l'aide de extraire
	public static <T> List<T> melanger(List<T> liste){
		List<T> nouvelleListe = new ArrayList<>();
		
		while(!liste.isEmpty()) {
			//enleve elem au hasard
			T elem = extrairev1(liste);
			nouvelleListe.add(elem);
		}
		return nouvelleListe;
	}
}
