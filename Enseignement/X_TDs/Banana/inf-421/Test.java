class Polynome{

    long coef;
    int degre;
    Polynome suivant;

    Polynome (long c, int d, Polynome P){
		coef = c;
		degre = d;
		suivant = P;
    }

    /* A completer */
    Polynome (long c, int d){  
		coef = c;
		degre = d;
	}
    
	Polynome (long[] tab){  
		int i = 0;
		Polynome P = null;
		while (i < tab.length){
			if (tab[i] != 0){
				coef = tab[i];
				degre = i;
				suivant = P;
				P = new Polynome(coef, degre, P);
			}
			i++;
		}	
	} 

}


class Test{

    /* Affichage */
    static void afficher (Polynome P){
		if (P == null) 
		    System.out.println(0);
		else{
	    	afficherNonNul(P);
	    	System.out.println();
        }
    }
    
    static void afficherNonNul(Polynome P){
		if (P.degre == 0)
			System.out.println(P.coef);
		else{
			if (P.coef == -1) 
				System.out.print("-");
			else if (P.coef != 1) 
				System.out.print(P.coef);
			if (P.degre > 0)
				System.out.print("X");
			if (P.degre > 1)
				System.out.print("^" + P.degre);
			if (P.suivant != null){
				System.out.print((P.suivant.coef > 0)? " +" : " ");
				afficher(P.suivant);
			}
		}
    }

    /* Addition */
    static Polynome addition(Polynome P, Polynome Q){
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
    static Polynome derivee(Polynome P){
		if (P == null)
	    	return null;
		if (P.degre == 0)
		    return null;
		return new Polynome(P.coef * P.degre, P.degre - 1, derivee(P.suivant));
    }


    /* Multiplication de P par un monome M */
    static Polynome multiPolyMono(Polynome P, Polynome M){
		if (P == null)
	    	return null;
		return new Polynome (P.coef * M.coef, P.degre + M.degre, multiPolyMono(P.suivant, M));
    }
  

    /* Multiplication de deux polynomes */
    static Polynome multiplication(Polynome P, Polynome Q){
		if (Q == null)
		    return null;
		Polynome R =  multiPolyMono(P, new Polynome(Q.coef, Q.degre));
		return addition(R,multiplication(P, Q.suivant));
    }


    // A completer  
	static Polynome ajouter(long c, int d, Polynome P){
		return addition(P, new Polynome(c,d));
	}
	
	static double puissance(double x, int d){
		if (d == 0) 
			return 1;
		else 
			return (x * puissance(x,d-1));
	}
	
	static double puissanceRapide(double x, int d){
		if (d == 0)
			return 1;
		else
			if (d % 2 == 0)
				return (puissance(x,d/2) * puissance(x,d/2));
			else 
				return (x * puissance(x,d/2) * puissance(x,d/2));
	}
	
	static double evaluer(Polynome P, double x){
		return P.coef * puissance(x,P.degre);
	}
	
	static double racine(Polynome P, double x0, double epsilon){
		double a = x0;
		double b = x0 - evaluer(P,x0)/evaluer(derivee(P),x0);
		while (Math.abs(b-a) > epsilon){
			a = b;
			b = a - evaluer(P,a)/evaluer(derivee(P),a);
		}
		return b;
	}
	
	static Polynome wilkinson(int i){
		if (i == 1) 
			return new Polynome(new long[] {-1,1});
		else 
			return multiplication(new Polynome(new long[] {-i,1}),wilkinson(i-1));
	}
	
	static void testNewton(){
		Polynome P = wilkinson(15);
		for (int i = 0; i < 21; i ++)
			System.out.println("L'approximation est : " +
					racine(P,6.0+i*0.1,0.00001));
	}
	
	static void testNewtonPerturbe(){
		Polynome P = addition(wilkinson(15),new Polynome(1,9));
		for (int i = 0; i < 21; i ++)
			System.out.println("L'approximation est : " +
					racine(P,6.0+i*0.1,0.00001));
	}
     

    public static void main(String args[]){
		// Question 1.1.1
		Polynome T = new Polynome(-1, 6, new Polynome(1, 4));
		Polynome U = new Polynome(new long[] {1,0,1});
		Polynome V = new Polynome(1, 1);

		// Question 1.1.2
		afficher(T);
		
		// Question 1.2.1
		afficher(U);
		V = ajouter(-1,2,ajouter(-1,0,U));  // on construit V a partir de U
		afficher(V);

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
		/* Dans ce cas, apres 2 operations, T devient null, et le programme va
		afficher immediatement U (le contenu a l'adresse de U). Donc quand on
		modifie le contenu de U, le resultat change. Si le 3e coefficient de T
		n'est pas 0, mais 1 par exemple, le resultat ne change pas.
		*/


	    // Question 2.2.1 
	    System.out.println("1.001^120=  " + puissance(1.001,120));

		
	    // Question 2.2.2
	    System.out.println("1.001^12000=  " + puissance(1.001,12000));
	    System.out.println("1.001^12000=  " + puissanceRapide(1.001,12000));


	    // Question 2.2.3
	    T = new Polynome(new long[] {2,-3,1});
	    afficher(T);
	    System.out.println("T(1.2)=  "+evaluer(T,1.2));
		/*Avec cette methode, on doit calculer tous les puissance de x. On peut
		faire mieux: inverse P, apres, on calcule inverse(P) =
		inverse(P).suivant*x+inverse(P).suivant.coef 
		*/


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
