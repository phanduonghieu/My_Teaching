import java.io.*;

// Dictionnaires

class Dict{
    
    int occur;
    Dict[] branches; // jamais null

    // constructeur; alloue le tableau branches
    Dict(){
		branches = new Dict[26];
    }
    
    // insertion d'une occurrence de s dans d
    static void inserer(String s, Dict d){
		if (s == null)
			return;
		if (d.branches[s.charAt(0) - 'a'] == null)
			d.branches[s.charAt(0) - 'a'] = new Dict();
		d.branches[s.charAt(0) - 'a'].occur = 1;
		String st = null;
		if (s.length() > 1){
			for (int i = 1; i < s.length(); i++)
				st = st + s.charAt(i);////////ca va pas. il faut creer une autre chaine
		}
		inserer(st, d.branches[s.charAt(0) - 'a']);
	}
    
    // dictionnaire de racine s dans d
    static Dict suffixes(String s, Dict d){
		int c = 0;
		Dict d1 = d;
		while (c < s.length() && d1.branches[s.charAt(c) - 'a'] != null){
			d1 = d1.branches[s.charAt(c) - 'a'];
			c++;
		}
		return d1.branches[s.charAt(c) - 'a']; 
    }

    // nombre d'occurrences de s dans d
    static int occurrence(String s, Dict d){
		return suffixes(s, d).occur; 
    }
    
    // affiche tous les mots de d, préfixés par s
    static void parcours(String s, Dict d){
		if (d == null)
			System.out.println(s);
		else{
			if (d.occur == 1)
				System.out.println(s);
			for (int i = 0; i < 26; i++)
				parcours(s + (char)('a' + i), d.branches[i]);
		}
	}

    // tous les mots de d commençant par s
    static void completions(String s, Dict d){
		if (suffixes(s,d) != null){
			if (suffixes(s,d).occur == 1)
				System.out.println(s);
			for (int i = 0; i < 26; i++)
				parcours(s + (char)('a' + i), d.branches[i]); 
		}
		//if (suffixes(s, d) != null)
		//	parcours(s, suffixes(s,d));
    }

    // dictionnaire correspondant à un fichier (contenant un mot par ligne)
    static Dict lireFichier(String fichier){
		Dict d = new Dict();
        try{ 
            BufferedReader st = new BufferedReader(new FileReader(fichier));
            for (String s; (s = st.readLine()) != null;) {
                inserer(s, d);
            }
        } 
		catch (FileNotFoundException e){
            System.out.println("Erreur: fichier " + fichier + " inexistant");
            System.exit(1);
        } 
		catch (IOException e){
            System.out.println("Erreur dans le fichier " + fichier);
            System.exit(1);
        }
		return d;
    }

    // test
    public static void main(String[] args){
		Dict d = lireFichier("cyrano1.txt");//args[0]);
		System.out.println(occurrence("nez", d));
		completions("long", d);
    }

}
