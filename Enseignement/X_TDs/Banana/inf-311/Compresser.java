class Compresser{
	
	static int[] compresseur(int[] str){
		int[] tab = new int[str.length];
		for (int i = 0; i < str.length; i++) tab[i] = 0;
		int k = 0;
		int value = 0;
		for (int i = 0; i < str.length; i++){
			if (str[i] == value) tab[k] = tab[k] + 1;
			else{
				value = (value + 1) % 2;
				tab[k+1] = tab[k+1] + 1;
				k = k + 1;
			}
		}
		return tab;
	}
	
	static int[] depresseur(int[] str){
		int n = 0;
		for (int i = 0; i < str.length; i++) n = n + str[i];
		int[] tab = new int[n];
		int k = 0;
		for (int i = 0; i < str.length; i++){
			for (int j = k; j < k + str[i]; j++){
				if (i%2 == 0) tab[j] = 0;
				else tab[j] = 1;
			}
			k = k + str[i];
		}
		return tab;
	} 
	
	static void depress(String[] stab){
		for (int i = 0; i < stab.length; i++){
			int[] tab = TC.intDeChaine(stab[i]);
			int[] resu = depresseur(tab);
			for (int j = 0; j < resu.length; j++)
				System.out.print(resu[j]);
			System.out.println();
		}
	}
	
	static void compress(String[] stab){
		for (int i = 0; i < stab.length; i++){
			int n = stab[i].length();
			int[] tab = new int[n];
			for (int j = 0; j < n; j++){
				if (stab[i].charAt(j) == '0') tab[j] = 0;
				else tab[j] = 1;
			}
			int[] resu = compresseur(tab);
			for (int j = 0; j < resu.length; j++)
				if (resu[j] != 0) System.out.print(resu[j] + " ");
			System.out.println();
		}	
	}
	
	public static void main(String[] args){
		String nom = TC.lireLigne();
		String[] lignes = TC.lignesDeFichier(nom);
		//depress(lignes);
		compress(lignes);
	}
	
}
