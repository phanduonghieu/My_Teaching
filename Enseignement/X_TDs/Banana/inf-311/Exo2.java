class Personne{

	String nom;
	int[] dateDeNaissance;

	static Personne creer(String n, int[] d){
		Personne p = new Personne();
		p.nom = n;
		p.dateDeNaissance = d;
		return p;
	}	
	
	public static String toString(Personne p){
		int jour = p.dateDeNaissance[0];
		int mois = p.dateDeNaissance[1];
		String s = String.valueOf(jour) + '/' + String.valueOf(mois); 	
		return s;
	}
}

class Compte{
	Personne proprietaire;
	int numero;
	char type;
	int solde;
	
	static boolean test(Compte c, Compte[] banque){
		int k = 0;
		for (int i = 0; i < banque.length; i++)
			if ((banque[i].proprietaire != c.proprietaire) && (banque[i].numero == c.numero))
				k = k + 1;
		if (k == 0) return true;
		else return false;
	}
	
	static Compte creer(Personne p, int num, char t){
		Compte c = new Compte();
		c.proprietaire = p;
		c.numero = num;
		c.type = t;
		c.solde = 0;
		return c;
	}
	
	static void depot(Compte c, int m){
		c.solde = c.solde + m;
	}
	
	static void retrait(Compte c, int m){
		if (c.solde	< m) System.out.println("Vous ne pouvez pas retirer un tel montant!");
		else c.solde = c.solde - m;
	} 
}

class Banque{
	String nom;
	int nbmaxclients;
	Compte[] tc;
	
}

class Exo2{
	
	static void afficherCompte(Personne p, Banque b){
		System.out.println(p.nom + " " + Personne.toString(p));
		for (int i = 0; i < b.tc.length; i++)
		if (b.tc[i].proprietaire == p)
		System.out.println(b.nom + " " + b.tc[i].numero + " " + b.tc[i].type + " " + "Solde de " + b.tc[i].solde + "Euros");
	}
	
	public static void main(String[] args){
						
	}
	
}