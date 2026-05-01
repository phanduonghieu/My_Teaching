class Info{
		int gain;
		int perte;
}

class Basket{
	
	
	public static void main(String[] args){
		String[] lignes = TC.lignesDeFichier("f1.question"); //args[0]);
		int n = Integer.parseInt(lignes[0]);
		Info[] equipe = new Info[n];
		for (int i=0; i<n ; i++) equipe[i] = new Info();
		for (int i = 0; i < n; i++){
			//equipe[i].nom = i;
			equipe[i].gain = 0;
			equipe[i].perte = 0;
		}
		for (int i = 1; i < lignes.length; i++)
			if (!lignes[i].startsWith("Rencontres ")){
				int[] tab = TC.intDeChaine(lignes[i]);
				equipe[tab[0]].gain = equipe[tab[0]].gain + tab[2];
				equipe[tab[1]].gain = equipe[tab[1]].gain + tab[3];
				equipe[tab[0]].perte = equipe[tab[0]].perte + tab[3];
				equipe[tab[1]].perte = equipe[tab[1]].perte + tab[2];
			}
		for (int i = 0; i < n; i++)
			System.out.println(i + " " + equipe[i].gain + " " +
					equipe[i].perte);
	}
	
}
