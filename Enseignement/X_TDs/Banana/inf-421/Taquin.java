import java.util.*;

/* Listes d'états */

class Liste{
    
	Etat etat;
    Liste suivant;

    Liste(Etat e, Liste l){
		etat = e;
		suivant = l;
    }

    static Liste inverse(Liste l){
		Liste res = null;
		while (l != null){
			res = new Liste(l.etat, res);
			l = l.suivant;
		}
		return res;
    }

}

/* Files d'états */

class FileVide extends Exception{
	
}

class File{
    
	Liste entree, sortie;

    File(){
		entree = null;
		sortie = null;
    }

    File(Liste e, Liste s){
		entree = e;
		sortie = s;
    }

    static boolean estVide(File f){
		if ((f.entree == null) && (f.sortie == null))
			return true; 
		return false;
    }

    static File ajouter(Etat e, File f){
		Liste entree = new Liste(e, f.entree);
		return new File(entree,f.sortie);
	}

    static Etat valeur(File f) throws FileVide{
		if (estVide(f)) 
			throw new FileVide();
		else{
			Etat e = f.sortie.etat;
			f = supprimer(f);
			return e;
		}
    }

    static File supprimer(File f) throws FileVide{
		if (estVide(f)) 
			throw new FileVide();
		else
			if (f.sortie != null){
				Liste s = f.sortie.suivant;
				return new File(f.entree, s);
			}
			else
				return new File(null, Liste.inverse(f.entree));
	}

}

/* États du jeu de Taquin */

class Etat{

    static final int taille = 3; /* taquin taille * taille */

    int [][] cases; /* pièces numérotées 1 à taille*taille-1, 0 code le trou*/
    int xTrou;
    int yTrou;
    String solution;

    Etat(int[][] c){
		cases = c;
		solution = "";
		for (int i = 0; i < taille; i++)
			for (int j = 0; j < taille; j++)
				if (c[i][j] == 0){
					xTrou = i; 
					yTrou = j; 
					break; 
				}
    }


    /* gagne(e) indique que l'état e est la configuration gagnante */
    static boolean gagne(Etat e){
		for (int i = 0; i < taille; i++)
			for (int j = 0; j < taille; j++)
				if (e.cases[i][j] != (i*3+j)%9)
					return false;
		return true;
    }

    /* deplacementPossible(e, d) indique si le déplacement de la case vide
       dans la direction d ('g', 'd', 'h' ou 'b') est possible */
    static boolean deplacementPossible(Etat e, char d){
		switch(d){
			case 'g' : if (e.xTrou > 0) return true;
			case 'd' : if (e.xTrou < 2) return true;
			case 'h' : if (e.yTrou > 0) return true;
			case 'b' : if (e.yTrou < 2) return true;
		}
		return false;	
    }

    /* deplacer(e, d) est un nouvel état obtenu à partir de l'état e en
       déplaçant la case vide dans la direction d. On suppose que ce
       déplacement est possible. L'état e ne doit pas être modifié. */
    static Etat deplacer(Etat e, char d){
		Etat et = new Etat(e.cases);
		if (deplacementPossible(et,d)){
			if (d == 'g'){
				et.cases[et.xTrou][et.yTrou] = et.cases[et.xTrou-1][et.yTrou];
				et.cases[et.xTrou-1][et.yTrou] = 0;
				et.xTrou = et.xTrou-1;
			}
			if (d == 'd'){
				et.cases[et.xTrou][et.yTrou] = et.cases[et.xTrou+1][et.yTrou];
				et.cases[et.xTrou+1][et.yTrou] = 0;
				et.xTrou = et.xTrou+1;
			}
			if (d == 'h'){
				et.cases[et.xTrou][et.yTrou] = et.cases[et.xTrou][et.yTrou-1];
				et.cases[et.xTrou][et.yTrou-1] = 0;
				et.yTrou = et.yTrou-1;
			}
			if (d == 'b'){
				et.cases[et.xTrou][et.yTrou] = et.cases[et.xTrou][et.yTrou+1];
				et.cases[et.xTrou][et.yTrou+1] = 0;
				et.yTrou = et.yTrou+1;
			}
		}
		et.solution = e.solution + d;
		return et;		
    }

    /* pour les besoins de la classe EnsembleEtats - INUTILE DE LIRE CE CODE */
    public boolean equals(Object o){
		Etat e = (Etat)o;
		for (int i = 0; i < taille; i++)
			for (int j = 0; j < taille; j++)
				if (e.cases[i][j] != cases[i][j]) return false;
		return true;
    }

    /* pour les besoins de la classe EnsembleEtats - INUTILE DE LIRE CE CODE */
    public int hashCode(){
		int res = 0;
		for (int i = 0; i < taille; i++)
			for (int j = 0; j < taille; j++)
				res = 19 * res + cases[i][j];
		return res;
    }

}

/* Recherche de la solution */

class Taquin{

    /* file contenant les états restant à visiter */
    static File f = new File();

    /* recherche retourne la solution, ou lève l'exception FileVide s'il n'y
       en a pas */
    static String recherche() throws FileVide{
		if (File.estVide(f))
			throw new FileVide();
		else{
			while(!Etat.gagne(File.valeur(f))){
				Etat e = File.valeur(f); 
				if (Etat.deplacementPossible(e,'g')) File.ajouter(e,f);
				if (Etat.deplacementPossible(e,'d')) File.ajouter(e,f);
				if (Etat.deplacementPossible(e,'h')) File.ajouter(e,f);
				if (Etat.deplacementPossible(e,'b')) File.ajouter(e,f);
			}
			return File.valeur(f).solution;
		}
    }

    public static void main(String[] a){
		/* exemple d'état initial presque gagnant */
		Etat e0 = new Etat(new int[][]{{1,4,7},{2,5,8},{3,0,6}});
		
		/* exemple d'état initial plus éloigné de la solution */
		Etat e1 = new Etat(new int[][]{{5,7,4},{2,8,1},{6,3,0}});

	
		/* Des tests pour la classe File */
		
		try{
			File t = new File();
			System.out.println("Est_vide : " + File.estVide(t));
			t = File.ajouter(e0,t);
			System.out.println("Est_vide : " + File.estVide(t));
			t = File.ajouter(e1,t);
			t = File.ajouter(e0,t);
			Etat x = File.valeur(t);
			t = File.supprimer(t);
			t = File.supprimer(t);
			Etat y = File.valeur(t);
			System.out.println("Egalité : " + (x == y));
			t = File.supprimer(t);
			System.out.println("EstVide : " + (File.estVide(t)));
		}
		catch (FileVide e){
			System.out.println("Opération illégale");
	    }
		
		/* Des tests pour la fonction de recherche taquin */
		
		/* l'état initial est le premier à visiter */
		f = File.ajouter(e0, f);

		try{
			String s = recherche();
			System.out.println("Voici une solution minimale : " + s);
		}
		catch (FileVide e){
			System.out.println("Pas de solution");
		}
    }

}



/* Classe contenant un ensemble d'états - INUTILE DE LIRE CE CODE */

class EnsembleEtats{

    static HashSet ensemble = new HashSet();

    static void ajouter(Etat e){
		ensemble.add(e);
    }

    static boolean contient(Etat e){
		return ensemble.contains(e);
    }

}
