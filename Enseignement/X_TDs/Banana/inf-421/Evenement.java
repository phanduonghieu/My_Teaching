import java.util.Random;

class Evenement{
	
	int date;
	String couleur;
	
	Evenement(int d, String c){
		date = d;
		couleur = c;
	}
	
	static void afficher(Evenement e){
		System.out.print(e.date + "; ");
		System.out.println(e.couleur);
	}
	
	static void fonctionMystere1(Evenement e){
		e = new Evenement(4, "Bleu");
		//afficher(e);
		//System.out.println(e);
		
		// cette fonction cree une nouvelle variable local e, avec une reference
		// different de celle de la variable total e.
	}
	
	static void fonctionMystere2(Evenement e){
		e.date = 5;
		e.couleur = "Rouge";
		// cette fonction modifie la valeur de la reference de la variable e.
	}
	
	static Evenement[] observation(int n){
		String[] couleurs = {"Rose", "Vert", "Jaune", "Bleu", "Noir", "Rouge",
				"Blanc"};
		Evenement[] e = new Evenement[n];
		Random alea = new Random();
		for (int i = 0; i < n; i++){
			int d = Math.abs(alea.nextInt()) % 10;
			int c = Math.abs(alea.nextInt()) % 7;
			e[i] = new Evenement(d, couleurs[c]);
		}
		return e;				
	}
	
	static boolean test(Evenement[] tab){
		int k = 0;
		for (int i = 0; i < tab.length -1; i++)
			if (tab[i].date > tab[i+1].date) k = 1;
		if (k == 1) return false;
		else return true;
	}
	
	static Evenement[] fusion(Evenement[] tab1, Evenement[] tab2){
		Evenement[] tab = new Evenement[tab1.length + tab2.length];
		int g1 = 0, g2 = 0;
		for (int k = 0; k < tab.length; k++){
			if (g1 >= tab1.length) tab[k] = tab2[g2++];
			else
				if (g2 >= tab2.length) tab[k] = tab1[g1++];
				else
					if (tab1[g1].date <= tab2[g2].date) tab[k] = tab1[g1++];
					else tab[k] = tab2[g2++]; 
		}
		return tab;
	}
	
	public static void main(String args[]){
	//	Evenement a = new Evenement(3, "Rose");
	//	afficher(a);
	//	//System.out.println(a);
	//	fonctionMystere1(a);
	//	afficher(a);
	//	//System.out.println(a);
	//	fonctionMystere2(a);
	//	afficher(a);    
	//	//System.out.println(a);
		int n = 2;
		Evenement[] e = observation(n);
		for (int i = 0; i < n; i++) 
			afficher(e[i]);
 		System.out.println(test(e));
	}
		 
}
