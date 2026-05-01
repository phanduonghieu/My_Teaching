// Ce programme traite du problème de Syracuse.

public class Syracuse {

  // fonction qui calcule le terme qui suit x
  static int suivant(int x) {
    if ( x%2 == 1 )
      return 3*x+1;
    else
      return x/2;
  } // fin de suivant

  // fonction qui liste x et tous les termes qui suivent jusqu'à 1
  // suppose x > 0
  static void listeF(int x) {
    System.out.print(x);
    while ( x > 1 ) {
      x = suivant(x);
      System.out.print(" "+x);
    }
    System.out.println();
  } // fin de listeF

  // fonction qui retourne le nombre d'itérations pour obtenir 1 à partir de x
  // suppose x > 0
  static int puissance(int x) {
    int k=0;
    while ( x > 1 ) {
      x = suivant(x);
      k = k+1;
    }
    return k;
  }  // fin de puissance

  public static void main(String[] args) {
    System.out.print("valeur initiale ( > 0 ) : ");
    int x = TC.lireInt();
    if ( x <= 0 ) {
      System.out.println("Erreur");
      return; // termine main
    }
    listeF(x); // pour tester
    System.out.println("il faut " + puissance(x) + " itération(s) pour atteindre 1");
  } // fin de main

} // fin de la classe
