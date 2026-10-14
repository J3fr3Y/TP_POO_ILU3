package utils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Random;

public class GestionCartes {
	
	//methode extraire sur les liste
	public static <T> T extrairev1(List<T>  liste) {
		Random r = new Random();
		int randomIndex = r.nextInt(liste.size());
		
		return liste.remove(randomIndex);
	}
	
	
	//methode extraire en exploitant ListIterator
	public static <T> T extrairev2(List<T> liste) {
		Random r = new Random();
		int randomIndex = r.nextInt(liste.size());
		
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
	
	//
	public static <T> boolean verifierMelange(List<T> liste1, List<T> liste2)
	{
		if(liste1.size() != liste2.size())
		{
			return false;
		}
		
		for(T elem: liste1) {
			int res1 = Collections.frequency(liste1, elem);
			int res2 = Collections.frequency(liste2, elem);
			if(res1 != res2) {
				return false;
			}
		}
		
		return true;
		
	}
	
	public static <T> List<T> rassembler(List<T> liste)
	{
		//cree une nouvelle liste vide
		List<T>	nouvelleListe = new ArrayList<>();
		
		while(!liste.isEmpty()) 
		{
			boolean ajoute = false;
			T elem = liste.removeFirst();
			ListIterator<T> it = nouvelleListe.listIterator();
			
			while(it.hasNext()  && !ajoute) 
			{
				//ajout apres meme elem
				if(elem.equals(it.next()))
				{
					it.add(elem);
					ajoute = true;
				}
			
			}
			
			if(!ajoute) 
			{
				//ajoute a la fin
				nouvelleListe.addLast(elem);
			}
			
		}
		return nouvelleListe;
	}
	
	public static <T> boolean verifierRassemblement(List<T> liste)
	{
		if(liste.isEmpty()) {
			return true;
		}
		ListIterator<T> it1 = liste.listIterator();
		T pred = it1.next();

		while(it1.hasNext()) {
			T courant = it1.next();
			if(!pred.equals(courant)) {
				ListIterator<T> it2 = liste.listIterator(it1.nextIndex());
				while(it2.hasNext()) {
					if(pred.equals(it2.next())) {
						return false;
					}
				}
			}
			pred = courant;
		}
		return true;
	}
}
