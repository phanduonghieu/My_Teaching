class Signal {
// question 2.1
  int date;
  char sens;
  Signal avant;

  // constructeur de fin de liste
  public Signal(char s) {
    this.date = 0;
    this.sens = s;
    this.avant = null;
  }

  // constructeur avec sens automatique
  public Signal(int t, Signal avant) {
    this.date = t;
    if ( avant == null || avant.sens == '1' || avant.sens == '+' )
      this.sens = '-';
    else
      this.sens = '+';
    this.avant = avant;
  }

  // constructeur général, question 3.4
  public Signal(int t, char s, Signal avant) {
    this.date = t;
    this.sens = s;
    this.avant = avant;
  }
}

class SignalInverse {
// question 3.1
  int date;
  char sens;
  SignalInverse apres;

  // constructeur général
  public SignalInverse(int t, char s, SignalInverse apres) {
    this.date = t;
    this.sens = s;
    this.apres = apres;
  }

}

class Circuits {

// question 2.2
  static void lister(Signal t){
    if ( t != null ){
      System.out.println(t.date +" : "+ t.sens);
      lister(t.avant);
    }
  }

// question 3.2
  // inversion récursive
  static SignalInverse inverser(Signal a, SignalInverse b) {
    if ( a == null )
      return b;
    else
      return inverser(a.avant, new SignalInverse(a.date, a.sens, b));
  }

  static SignalInverse inverse(Signal a) {
    return inverser(a, null);
  }

// question 3.3
  static void lister(SignalInverse t) {
    if ( t != null ) {
      System.out.println(t.date + " : " + t.sens);
      lister(t.apres);
    }
    else
      System.out.println(); // pour une ligne vide à la fin
  }

// question 3.4
  // inversion récursive
  static Signal inverser(SignalInverse a, Signal b) {
    if ( a == null )
      return b;
    else
      return inverser(a.apres, new Signal(a.date, a.sens, b));
  }

  static Signal inverse(SignalInverse a) {
    return inverser(a, null);
  }

// question 4.1
  static boolean egal(Signal a, Signal b) {
    if ( a == b )
      return true; // y compris si 2 null
    if ( a != null && b != null )
      if ( a.date != b.date || a.sens != b.sens )
        return false;
      else
        return egal(a.avant, b.avant);
    else
      return false; // un null et pas l'autre
  }

// question 4.2
  static Signal delai(Signal t, int d) {
    if ( t == null || t.date == 0 )
      return t;
    return new Signal(t.date+d, delai(t.avant, d));
  }

// question 5
  static Signal non(Signal t) {
    if ( t == null )
      return t;
    if ( t.sens == '0' )
      return new Signal('1');
    if ( t.sens == '1' )
      return new Signal('0');
    return new Signal(t.date, non(t.avant));
  }

// question 6
  // facteurs de mise en page
  static final int X = 5;
  static final int Y = 15;

  static void moveTo(int x, int yBase, int y) {
    MacLib.moveTo(x*X, yBase-y*Y);
  }
  static void lineTo(int x, int yBase, int y) {
    MacLib.lineTo(x*X, yBase-y*Y);
  }

  static void tracer_rec(Signal t, int y) {
    if ( t != null )
      switch ( t.sens ) {
        case '0':
          moveTo(0, y, 0);
          break;
        case '1':
          moveTo(0, y, 1);
          break;
        case '-':
          tracer_rec(t.avant, y);
          lineTo(t.date, y, 1);
          lineTo(t.date, y, 0);
          break;
        case '+':
          tracer_rec(t.avant, y);
          lineTo(t.date, y, 0);
          lineTo(t.date, y, 1);
          break;
      }
  }

  static void tracer(Signal t, int y, String s) {
    MacLib.moveTo(5, y-3);
    MacLib.drawString(s);
    tracer_rec(t, y);
    if ( t != null ) // pour prolonger le tracé vers la droite
      switch ( t.sens ) {
        case '0':
        case '-':
          lineTo(999, y, 0);
          break;
        case '1':
        case '+':
          lineTo(999, y, 1);
          break;
      }
  }

// question 7
  static Signal divise(Signal t) {
    SignalInverse inv = inverse(t);
    Signal div = new Signal('0');
    if ( inv != null )
      inv = inv.apres; // pour passer l'état initial
    if ( inv != null && inv.sens == '-' )
      inv = inv.apres; // si cela commence par un '-'
    while ( inv != null ) { // normalement on est sur un '+'
      div = new Signal(inv.date, div);
      inv = inv.apres;
      if ( inv != null )
        inv = inv.apres;    //  on passe le '-' et on est maintenant sur le '+' suivant
    }
    return div;
  }

  // et la variante récursive
  // celle qui recopie
  static Signal ping(SignalInverse inv, Signal t) {
    if ( inv != null )
      return pong(inv.apres, new Signal(inv.date, t));
    else
      return t;
  }
  
  // celle qui passe
  static Signal pong(SignalInverse inv, Signal t) {
    if ( inv != null )
      return ping(inv.apres, t);
    else
      return t;
  }

  // celle qui lance
  static Signal divise_rec(Signal t) {
    SignalInverse inv = inverse(t);
    Signal div = new Signal('0');
    if ( inv != null )
      inv = inv.apres; // pour passer l'état initial
    if ( inv != null && inv.sens == '+' )
      div = ping(inv, div);
    else
      div = pong(inv, div);
    return div;
  }

// question 11

  static int valeur(char c) {
    if ( c == '1' || c == '+' )
      return 1;
    else
      return 0;
  }

  static Signal fusion(Signal a, Signal b, int[][]t) {
    if ( a == null || b == null )
      return null;
    SignalInverse invA = inverse(a);
    SignalInverse invB = inverse(b);
    int va = valeur(invA.sens);
    int vb = valeur(invB.sens);
    int vab = t[va][vb];
    Signal ab;
    if ( vab == 1 )
      ab = new Signal('1');
    else
      ab = new Signal('0');
    invA = invA.apres; // pour passer l'état initial
    invB = invB.apres; // pour passer l'état initial
    while ( invA != null && invB != null ) {
      int date;
      if ( invA.date < invB.date ) {
        date = invA.date;
        va = valeur(invA.sens);
        invA = invA.apres;
      }
      else
      if ( invB.date < invA.date ) {
        date = invB.date;
        vb = valeur(invB.sens);
        invB = invB.apres;
      }
      else { // invA.date == invB.date
        date = invA.date;
        va = valeur(invA.sens);
        vb = valeur(invB.sens);
        invA = invA.apres;
        invB = invB.apres;
      }
      if ( vab != t[va][vb] ) {
        vab = t[va][vb];
        ab = new Signal(date, ab);
      }
    }
    while ( invA != null ) {
      va = valeur(invA.sens);
      if ( vab != t[va][vb] ) {
        vab = t[va][vb];
        ab = new Signal(invA.date, ab);
      }
      invA = invA.apres;
    }
    while ( invB != null ) {
      vb = valeur(invB.sens);
      if ( vab != t[va][vb] ) {
        vab = t[va][vb];
        ab = new Signal(invB.date, ab);
      }
      invB = invB.apres;
    }
    return ab;
  }

  public static void main(String[] args) {
 
    Signal a = new Signal(9, new Signal(5, new Signal('0')));
    Signal b = new Signal(12, new Signal(10, new Signal(6, new Signal(3, new Signal('1')))));
 
    lister(a);
    lister(inverse(a));
    lister(inverse(inverse(a)));

    System.out.println(egal(a, inverse(inverse(a))));
    System.out.println(egal(null, null));

    lister(delai(b,5));
    lister(divise(b));

    MacLib.initQuickDraw();
    int y = 20, dy = 25;
    tracer(a, y, "A");
    y+=dy;
    tracer(b, y, "B");
    y+=dy;
    tracer(delai(b,5), y, "d(B)");
    y+=dy;
    tracer(divise(delai(b,5)), y, "d(B)/2");

    int[][] ET = {{0,0},{0,1}};
    lister(fusion(a,b,ET));
    y+=dy;
    tracer(fusion(a,b,ET), y, "AB");
    int[][] OU = {{0,1},{1,1}};
    lister(fusion(a,b,OU));
    y+=dy;
    tracer(fusion(a,b,OU), y, "A+B");
    int[][] OUX = {{0,1},{1,0}};
    lister(fusion(a,b,OUX));
    y+=dy;
    tracer(fusion(a,b,OUX), y, "AxB");
  } // fin de main

} // fin de la classe
