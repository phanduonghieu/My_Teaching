// Auteur : Olivier.Devillers@sophia.inria.fr
// Version : 2002.04.22

import java.io.*;
import java.util.*;


// Diverses operations sur les tableaux d'entiers
class Tableau{

    // affiche un tableau d'entiers de taille n
    public static void AfficheN(int[] T, int n) {
	// FONCTION A ECRIRE
		if (n > T.length) 
			System.out.println("Erreur!");
		else{
			for (int i = 0; i < n; i++)
				System.out.print(T[i] + " ");
			System.out.println();
		}
		
    }

    public static void Affiche(int[] T) {
	// FONCTION A ECRIRE
		//for (int i = 0; i < T.length; i++)
			//System.out.print(T[i] + " ");
		//System.out.println();
		AfficheN(T,T.length);
    }

    // retourne un entier aleatoire entre 0 et n-1
    public static int EntierAleatoire(int n) {
	return (int) (Math.random() * n);
    }

    // retourne un tableau de k entiers aleatoire entre 0 et n-1
    public static int[] Aleatoire(int k, int n) {
	int T[] = new int[k]; // Reserver un tableau de taille k
	for ( int i=0; i<k; ++i) T[i]=EntierAleatoire(n);
	return T;
    }

    // retourne les entiers de 0 a n-1 melange
    public static int[] PermutationAleatoire(int n) {
	// FONCTION A ECRIRE, 
	// la ligne ci dessous permet de compiler le squelette 
	// et devra etre modifiee
		int rand, tmp;
		int T[] = new int[n];
		for (int i = 0; i < n; i++){
			T[i] = i;
		}
		for (int i = n-1; i > 0; i--){
			rand = EntierAleatoire(i);
			tmp = T[rand];
			T[rand] = T[i];
			T[i] = tmp;
		}		
	return T;
    }

// Recherche du maximum, minimum et median d'un tableau
    public static int Max(int[] T) {
	// FONCTION A ECRIRE, 
	// la ligne ci dessous permet de compiler le squelette 
	// et devra etre modifiee
		int maxt = Integer.MIN_VALUE;
		for (int i = 0; i < T.length; i++)
			if (T[i] > maxt)
				maxt = T[i];
	return maxt;
    }
	
    public static int Min(int[] T) {
	// FONCTION A ECRIRE, 
	// la ligne ci dessous permet de compiler le squelette 
	// et devra etre modifiee
		int mint = Integer.MAX_VALUE;
		for (int i = 0; i < T.length; i++)
			if (T[i] > mint)
				mint = T[i];
	return mint;
	}

    public static int Median(int[] T) {
	// FONCTION A ECRIRE, 
	// la ligne ci dessous permet de compiler le squelette 
	// et devra etre modifiee
	return 0;
    }
}

// Triangle de Pascal
class Pascal {
    public static void Pascal(int N) {
	// FONCTION A ECRIRE, 
		int Pa[][]  = new int[N][N];
		for (int i = 0; i < N; i++)
			Pa[i][0] = 1;
		for (int j = 1; j < N; j++)
			Pa[0][j] = 0;
		for (int i = 1; i < N; i++){
			for (int j = 1; j < N; j++)
				Pa[i][j] = Pa[i-1][j-1] + Pa[i-1][j];
		}
		for (int i = 0; i < N; i++){
			for (int j = 0; j <= i; j++)
				System.out.print(Pa[i][j] + " ");
			System.out.println();
		}
    }
    public static void PascalLigne() {
	// FONCTION A ECRIRE, 
    }
}

// Recherche de nombres premiers
class Premier {

  public static int[] kieme(int k) {
	// FONCTION A ECRIRE, 
	// la ligne ci dessous permet de compiler le squelette 
	// et devra etre modifiee
	return new int[2];
  }


  public static void jumeaux(int M) {
	// FONCTION A ECRIRE, 
  }
}





class Texte{
    public static void Affiche(char[] texte) {
	for (int i=0; i<texte.length; ++i)
	    System.out.print(texte[i]);
    }
    public static int Occurrence(char[] motif, char[] texte) {
	// FONCTION A ECRIRE, 
	// la ligne ci dessous permet de compiler le squelette 
	// et devra etre modifiee
	return 0;
    }
}




// class test
public class Tableaux {

   static void Usage(){
	System.out.println("java tableaux <nb>");
	System.out.println("0  : Tableau aleatoire");
	System.out.println("1  : Permutation aleatoire");
	System.out.println("2  : Recherche de maximum");
	System.out.println("3  : Triangle de Pascal");
	System.out.println("4  : comptage d'un mot dans un texte");
	System.out.println("5  : recherche de median");
	System.out.println("6  : le k-eme nombre premier");
	System.out.println("7  : les k premiers nombres premiers");
	System.out.println("8  : les nombres premiers jumeaux");
    }

	
  public static void main(String[] args) {
	int o;
	int n=0;

	if(args.length == 3){ 
		if (Integer.parseInt(args[0])!=4){
        	System.out.println("java tableaux 4 mot-a-chercher  fichier");
	    	System.exit(-1);
		}
	}
	else if(args.length != 1){
	    Usage();
	    System.exit(-1);
	}
	o = Integer.parseInt(args[0]);
	switch(o){
	case 0:
	    System.out.print("Entrer la taille du tableau :");
	    n = TC.lireInt();
	    int[] Ta = Tableau.Aleatoire(n,2*n);
	    Tableau.Affiche(Ta);
	    break;
	case 1:
	    System.out.print("Entrer la taille de la permutation :");
	    n = TC.lireInt();
	    int[] Permut = Tableau.PermutationAleatoire(n);
	    Tableau.Affiche(Permut);
		//for (int i = 0; i < Permut.length; i++)
			//System.out.print(Permut[i] + " ");
	    break;
	case 2:
	    System.out.print("Entrer la taille du tableau :");
	    n = TC.lireInt();
	    int[] Tab = Tableau.Aleatoire(n,2*n);
	    Tableau.Affiche(Tab);
	    System.out.println("Le maximum est "+ Tableau.Max(Tab) );
	    System.out.println("Le minimum est "+ Tableau.Min(Tab) );
	    break;
	case 3:
	    System.out.print("Entrer le nombre de ligne du triangle de Pascal :");
	    n = TC.lireInt();
	    Pascal.Pascal(n);
	    break;
	case 31:
	    Pascal.PascalLigne();
	    break;
	case 8:
	    System.out.print("Jusqu'a quelle valeur cherche-t-on des premiers jumeaux ?");
	    n = TC.lireInt();
	    Premier.jumeaux(n);
	    break;
	case 7:
	    System.out.print("Entrer le nombre de nombres premiers desire :");
	    n = TC.lireInt();
	    Tableau.Affiche(Premier.kieme(n));
	    break;
	case 6:
	    System.out.print("Entrer l'indice du nombre premier desire :");
	    n = TC.lireInt();
	    TC.demarrerChrono();
	    System.out.println
                ("le "+n+"-eme nombre premier est "+Premier.kieme(n)[n]);
	    if (n>1000)  System.out.println("temps de calcul: "+TC.tempsChrono());
	    break;
	case 5:
	    System.out.print("Entrer la taille du tableau :");
	    n = TC.lireInt();
	    int[] TT = Tableau.Aleatoire(n,10*n);
	    Tableau.Affiche(TT);
	    System.out.println("Le median est "+Tableau.Median(TT));
            break;
        case 4:
	    char[] t= TC.charDeFichier(args[2]);
	    System.out.println(args[1]+" apparait "
                              +Texte.Occurrence(args[1].toCharArray(),t)
                              +" fois dans " );
	    Texte.Affiche(t);
            break;
	default:
	    Usage();
	    System.exit(-1);
	}


  }
}
