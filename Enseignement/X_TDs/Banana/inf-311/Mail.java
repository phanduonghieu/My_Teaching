class Mail{
	
	static int nombreDeMails(String[] boite){
		int k = 0;
		for (int i = 0; i < boite.length; i++){
			if (boite[i].startsWith("From ")) 
				k = k + 1;
		}
		return k;
	}
	
	static int[] index(String[] boite, int nm){
		//int nombre = nombreDeMails(boite);
		int[] tab = new int[nm+1];
		int k = 0;
		for (int i = 0; i < boite.length; i++){
			if (boite[i].startsWith("From ")){
				tab[k] = i;
				k = k + 1;
			}
		}
		tab[nm] = nm;
		return tab;
	}
	
	static void afficherFrom(String[] boite, int[] ind){
		int k = 1;
		for (int i = 0; i < ind.length - 1; i++){
			System.out.println(k + ". " + boite[ind[k-1]]);
			k = k + 1;
		}
	}
	
	static void afficherMail(String[] boite, int[] ind, int i){
		for (int j = ind[i-1]; j < ind[i]; j++){
			System.out.println(boite[j]);
		}
	}
	
	//static String rechercherChamp(String[] boite, int[] ind, int i, String
			//nomDeChamp){
		
		
	//}
	
	//static void afficherEnTeteAbrege(String[] boite, int[] ind, int i){
		//for (int j = ind[i-1]; j < ind[i]; j++){
			
		//}
	//}
	
	public static void main(String[] args){
		String[] bm = TC.lignesDeFichier("fichier.mail");
		int n = nombreDeMails(bm);
		int[] ind = index(bm,n);
		System.out.println("Il y a " + n + " mails.");
		//for (int i = 0; i < index(bm).length; i++){
			//System.out.println(index(bm)[i]);
		//}
		afficherFrom(bm,ind);
		System.out.println("==========================================");
		System.out.println("Lire les messages? ");
		System.out.println("0 pour non, 1 pour oui");
		int tl = TC.lireInt();
		if (tl == 1){
			System.out.println("Choisir le message numero: ");
			int i = TC.lireInt();
			afficherMail(bm,ind,i);
		}
	}
	
}
