// Ce programme illustre le problème de Syracuse.

public class Graphe_Syracuse {

  // fonction qui retourne l'abcisse graphique correspondant à x
  static int X(int x) {
    return 5*(x+1);
  }

  // fonction qui retourne l'ordonnée graphique correspondant à y
  static int Y(int y) {
    return y;
  }

  // fonction qui trace le graphe des valeurs successives à partir de x
  // suppose x > 0
  static void traceF(int x) {
    int k=0;
    MacLib.moveTo(X(k), Y(x));
    while ( x > 1 ) {
      x = Syracuse.suivant(x);    // dans la classe Syracuse déjà écrite (et testée)
      k = k+1;
      MacLib.lineTo(X(k), Y(x));
    }
  }  // fin de traceF

  public static void main(String[] args) {
    System.out.print("valeur initiale ( > 0 ) : ");
    int x = TC.lireInt();
    if ( x <= 0 ) {
      System.out.println("Erreur");
      return; // termine main
    }
    MacLib.initQuickDraw();
    traceF(x);
    // pour superposer deux tracés
    MacLib.foreColor(MacLib.redColor);
    traceF(x+1);
  } // fin de main

} // fin de la classe
