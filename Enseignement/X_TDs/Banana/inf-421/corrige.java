class Polynome
{

    long coef;
    int degre;
    Polynome suivant;

    Polynome (long c, int d, Polynome P) 
    {
	coef = c;
	degre = d;
	suivant = P;
    }

    /* A completer */
    Polynome (long c, int d) 
    { 
	coef = c;
	degre = d;
	suivant = null;
    }

    Polynome (long[] tab) 
    { 
	Polynome res = tableauVersPolynome(tab);
	coef = res.coef;
	degre = res.degre;
	suivant = res.suivant;
    }
    static Polynome tableauVersPolynome(long[] tab) 
    {
	Polynome res = null;
	for (int i = 0; i < tab.length; i++) 
	{
	    if (tab[i] != 0)
		res = new Polynome(tab[i], i, res);
	}
	return res;
    } 

    /* Question 1.1.2 */
    public String toString() 
    { 
	if (this == null) 
	    return "0";
	else
	    return toStringNonNul(this, "");
    }
    static String toStringNonNul(Polynome P, String s) 
    {
	if (P.degre == 0)
	    s += (new Long(P.coef)).toString();
	else 
        {
	    if (P.coef == -1) 
		s += "-";
	    else if (P.coef != 1) 
		s += (new Long(P.coef)).toString();
	    if (P.degre > 0)
		s += "X";
	    if (P.degre > 1) 
            {
		s += "^";
		s += (new Integer(P.degre)).toString();
	    }
	    if (P.suivant != null) 
            {
		s += (P.suivant.coef > 0) ? " +" : " ";
		return toStringNonNul(P.suivant, s);
	    }
	}
	return s;
    }
}


class Test 
{

    /* Affichage */
    static void afficher (Polynome P)
    {
	if (P == null) 
	    System.out.println(0);
	else 
	{
	    afficherNonNul(P);
	    System.out.println();
	}
    }
    
    static void afficherNonNul(Polynome P) 
    {
	if (P.degre == 0)
	    System.out.print(P.coef);
	else 
        {
	    if (P.coef == -1) 
		System.out.print("-");
	    else if (P.coef != 1) 
		System.out.print(P.coef);
	    if (P.degre > 0)
		System.out.print("X");
	    if (P.degre > 1)
		System.out.print("^" + P.degre);
	    if (P.suivant != null) 
	    {
		System.out.print((P.suivant.coef > 0)? " +" : " ");
		afficherNonNul(P.suivant);
	    }
	}
    }

    /* Addition */
    static Polynome addition(Polynome P, Polynome Q)
    {

	if (P == null) return Q;
	if (Q == null) return P;
	if (P.degre > Q.degre)
	    return new Polynome(P.coef, P.degre, addition(P.suivant, Q));
	if (Q.degre > P.degre)
	    return new Polynome(Q.coef, Q.degre, addition(P, Q.suivant));
	long coef = P.coef + Q.coef;
	if (coef == 0)
	    return addition(P.suivant, Q.suivant);
	return new Polynome(coef, P.degre, addition(P.suivant, Q.suivant));
    }


    /* Derivee */
    static Polynome derivee(Polynome P)
    {
	if (P == null)
	    return null;
	if (P.degre == 0)
	    return null;
	return new Polynome(P.coef * P.degre, P.degre - 1, derivee(P.suivant));
    }


    /* Multiplication de P par un monome M */
    static Polynome multiPolyMono(Polynome P, Polynome M) 
    {
	if (P == null)
	    return null;
	return new Polynome (P.coef * M.coef, P.degre + M.degre,
			     multiPolyMono(P.suivant, M));
    }
  

    /* Multiplication de deux polynomes */
    static Polynome multiplication(Polynome P, Polynome Q) 
    {
	if (Q == null)
	    return null;
	Polynome R =  multiPolyMono(P, new Polynome(Q.coef, Q.degre));
	return addition(R,multiplication(P, Q.suivant));
    }


    static Polynome ajouter(long c, int d, Polynome P) 
    {
	if (c == 0)
	    return P;
	if (P == null) 
	    return new Polynome(c, d);
	if (d > P.degre) 
	    return new Polynome(c, d, P);
	if (d < P.degre)
	    return new Polynome(P.coef, P.degre, ajouter(c, d, P.suivant));
	long coef = c + P.coef;
	if (coef == 0) 
	    return P.suivant;
	else
	    return new Polynome(coef, d, P.suivant);
    }

    static double puissance(double x, int d) 
    { 
	if (d == 0) 
	    return 1;
	else
	    return x * puissance(x, d - 1);
    }

    static double puissanceRapide(double x, int d) 
    {
	if (d == 0)
	    return 1;
	else 
	{
	    double y = puissanceRapide(x, d / 2);
	    if (d % 2 == 0)
		return y * y;
	    else 
		return x * y * y;
	}
    }

    static double evaluer(Polynome P, double x) 
    { 
	if (P == null)
	    return 0;
	return P.coef * puissanceRapide(x, P.degre) + evaluer(P.suivant, x);
    }

    static double racine(Polynome P, double x0, double epsilon) 
    { 
	Polynome derP = derivee(P);
	double xn = x0;
	double diff = 0;
	do 
	{
	    diff = evaluer(P, xn) / evaluer(derP, xn);
	    xn -= diff;
	} while (Math.abs(diff) >= epsilon);
	return xn;
    }

    static Polynome wilkinson(int i) 
    {
	Polynome res = new Polynome(1, 0);
	for(int j = 1; j <= i; j++)
	    res = multiplication(res, new Polynome(1, 1, new Polynome(-j, 0)));
	return res;
    }

    static void testNewton() 
    {
	Polynome w15 = wilkinson(15);
	for(int i = 0; i <= 20; i++) 
	{
	    double x0 = 6 + 0.1 * i;
	    System.out.println("x0=" + x0 + " solution=" + 
			       racine(w15, x0, 0.00001));
	}
    }
    
    static void testNewtonPerturbe() 
    { 
	Polynome w15 = ajouter(1, 9, wilkinson(15));
	for(int i = 0; i <= 20; i++) 
	{
	    double x0 = 6 + 0.1 * i;
	    System.out.println("x0=" + x0 + " solution=" + 
			       racine(w15, x0, 0.00001));
	}
    }

 

    public static void main(String args[])
    {

	// Question 1.1.1
	Polynome T = new Polynome(-1, 6, new Polynome(1, 4));
	Polynome U = new Polynome(new long[] {1,0,1});
	Polynome V = new Polynome(1, 1);

	// Question 1.1.2
	afficher(T);
	System.out.println(T);

	// Question 1.2.1
	System.out.println("U = " + U);
	V = ajouter(-1,2,ajouter(-1,0,U));  // on construit V a partir de U
	System.out.println("V = U -X^2 -1 = " + V);
	System.out.println("U -3X = " + ajouter(-3,1,U));

	// Question 1.2.2
	T = new Polynome(new long[] {0,0,0,4,5});
	U = new Polynome(new long[] {1,2,3});
	
	V = addition(T,U); 
	afficher(T);  // verification du resultat
	afficher(U);
	afficher(V);
	U.coef = 2;     // on modifie U 
	afficher(T);
	afficher(U);
	afficher(V); 

	// Question 2.2.1 
	System.out.println("1.001^120=  " + puissance(1.001,120));
	
	
	// Question 2.2.2
	// System.out.println("1.001^12000=  " + puissance(1.001,12000));
	System.out.println("1.001^12000=  " + puissanceRapide(1.001,12000));


	// Question 2.2.3
	T = new Polynome(new long[] {2,-3,1});
	afficher(T);
	System.out.println("T(1.2)=  "+evaluer(T,1.2));


	// Question 2.2.4
	T = new Polynome(new long[] {2,-3,1});
	afficher(T);
	System.out.println("une racine approchee de T est " + 
			   racine(T,1.2,0.001));
	
	
	// Question 3.2.1
	System.out.println("le 15e polynome de Wilkinson ");
	afficher(wilkinson(15));


	// Questions 3.2.2 et 3.2.3
	testNewton();    
	testNewtonPerturbe();    

    }
}
