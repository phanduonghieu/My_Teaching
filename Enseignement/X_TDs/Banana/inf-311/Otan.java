class Otan {

    static String[] table = {"alpha", "bravo", "charlie", "delta", "echo",
			     "foxtrot", "golf", "hotel", "india", "juliet",
			     "kilo", "lima", "mike", "november", "oscar",
			     "papa", "quebec", "romeo", "sierra", "tango",
			     "uniform", "victor", "whiskey", 
			     "xray", "yankee", "zulu"};


    static void decode(String[] texte) {
	// a completer
		for (int i = 0; i < texte.length; i++){
			char c = texte[i].charAt(0);
			if ( c == '#')
				System.out.print(" ");
			else
				System.out.print(c);
		}
    }
    
    static String lookup(char c) {
	// a completer
		return table[c - 'a'];
    }
    
    static void encode(String[] texte) {
	// a completer
		for (int i = 0; i < texte.length; i++){
			String mot = texte[i];
			for (int j = 0; j < mot.length(); j++){
				char c = mot.charAt(j);
				System.out.print(lookup(c) + " ");
			}
			System.out.print("# ");
		}
    }
    
    public static void main(String[] args) {
	// a completer
		System.out.println("Choisir un fichier: ");
		String nom = TC.lireLigne();
		String[] mots = TC.motsDeFichier(nom);
		System.out.println("Choisir une fonction: ");
		System.out.println("Taper 1: Decoder");
		System.out.println("Taper 2: Encoder");
		int n = TC.lireInt();
		//String[] mots = TC.motsDeFichier("try.txt");
		if (n == 1) 
			decode(mots);
		if (n == 2)
			encode(mots);
		System.out.println();
	}
	
}
