// Auteur : FMorain (morain@lix.polytechnique.fr)
// Version : 2002.04.09

import java.io.*;
import java.util.*;

//////////////////////////////////////////////////////////////////////
// Fichiers d'entrée
class Efichier{
    BufferedReader buf;
    String ligne;
    // tok est créé avec les séparateurs par défaut (<espace>, return, tab)
    StringTokenizer tok;
    boolean eof;

    static Efichier STDIN = new Efichier(new InputStreamReader(System.in));

    Efichier(String nomfic){
	try{
	    buf = new BufferedReader(new FileReader(new File(nomfic)));
	}
	catch(IOException e){
            System.out.println(e);
        }
	ligne = null;
	tok = null;
	eof = false;
    }

    Efichier(InputStreamReader isr){
	buf = new BufferedReader(isr);
	ligne = null;
	tok = null;
	eof = false;
    }

    static void erreur(Exception e){
	System.out.println("J'ai attrapé l'erreur " + e);
	System.out.println("J'arrête donc l'exécution");
	System.exit(-1);
    }

    String lireLigne(){
	try{
	    ligne = buf.readLine();
	}
	catch(EOFException e){
	    erreur(e);
	    eof = true;
	}
	catch(IOException e){
	    erreur(e);
	}
	if(ligne == null)
	    eof = true;
	else
	    tok = new StringTokenizer(ligne);
	return ligne;
    }

    String lireMotSuivant(){
	if((tok == null) || !tok.hasMoreTokens()){
	    // le tokenizer courant n'a plus rien à fournir
	    try{
		ligne = buf.readLine();
	    }
	    catch(IOException e){
		erreur(e);
	    }
	    if(ligne == null){
		eof = true;
		return null;
	    }
	    tok = new StringTokenizer(ligne);
	    if(! tok.hasMoreTokens()){
		eof = true;
		return null;
	    }
	}
	return tok.nextToken();
    }

    int lireInt(){
	String mot = this.lireMotSuivant();

	if(mot == null)
	    return 0;
	else{
	    int i = 0;

	    try{
		i = Integer.parseInt(mot);
	    }
	    catch(NumberFormatException e){
		erreur(e);
	    }
	    return i;
	}
    }

    long lireLong(){
	String mot = this.lireMotSuivant();

	if(mot == null)
	    return 0;
	else{
	    long l = 0;

	    try{
		l = Long.parseLong(mot);
	    }
	    catch(NumberFormatException e){
                erreur(e);
            }
            return l;
	}
    }

}

//////////////////////////////////////////////////////////////////////
class TC{

    //////// Table des matières :
    // I. Gestion du terminal
    // II. Conversions String -> autre
    // III. Traitement des fichiers
    // IV. Mesure du temps

    // I. Gestion du terminal
    // on encapsule Efichier.STDIN

    static boolean eof(){
	return Efichier.STDIN.eof;
    }

    static int lireInt(){
	return Efichier.STDIN.lireInt();
    }

    static long lireLong(){
	return Efichier.STDIN.lireLong();
    }

    static String lireLigne(){
	return Efichier.STDIN.lireLigne();
    }

    // II. Conversions String -> autre

    // Retourne un tableau des mots contenus dans s
    static String[] motsDeChaine(String s){
	StringTokenizer tok = new StringTokenizer(s);
	Vector v = new Vector();
	String[] tabmots;

	while(tok.hasMoreTokens())
	    v.addElement(tok.nextToken());
	tabmots = new String[v.size()];
	v.copyInto(tabmots);
	return tabmots;
    }

    // Si s est une chaîne contenant des int, retourne un tableau
    // les contenant.
    static int[] intDeChaine(String s){
	String[] mots = motsDeChaine(s);
	int[] tabi = new int[mots.length];

	for(int i = 0; i < tabi.length; i++)
	    tabi[i] = Integer.parseInt(mots[i]);
	return tabi;
    }

    // Si s est une chaîne contenant des long, retourne un tableau
    // les contenant.
    static long[] longDeChaine(String s){
	String[] mots = motsDeChaine(s);
	long[] tabl = new long[mots.length];

	for(int i = 0; i < tabl.length; i++)
	    tabl[i] = Integer.parseInt(mots[i]);
	return tabl;
    }

    //////// III. Traitement des fichiers

    // Retourne un tableau de caractères ayant pour contenu
    // le fichier passé en entrée.
    static char[] charDeFichier(String nomfichier){
	File f;
	FileReader readfic;
	BufferedReader entree;
	char[] tab = null;

	try{
	    f = new File(nomfichier);
	    readfic = new FileReader(f);
	    entree = new BufferedReader(readfic);
	    tab = new char[(int)f.length()];
	    entree.read(tab, 0, tab.length);
	    entree.close();
	}
	catch(FileNotFoundException e){
	    Efichier.erreur(e);
	}
	catch(IOException e){
	    Efichier.erreur(e);
	}
	return tab;
    }

    // Retourne le contenu du fichier sous forme de tableau de lignes.
    static String[] lignesDeFichier(String nomfichier){
	File f;
	FileReader readfic;
	BufferedReader entree;
	String ligne;
	String[] tabl;
	Vector v = new Vector();

	try{
	    f = new File(nomfichier);
	    readfic = new FileReader(f);
	    entree = new BufferedReader(readfic);
	    while(true){
		if((ligne = entree.readLine()) == null)
		    break;
		v.addElement(ligne);
	    }
	    entree.close();
	}
	catch(FileNotFoundException e){
	    Efichier.erreur(e);
	}
	catch(IOException e){
	    Efichier.erreur(e);
	}
	tabl = new String[v.size()];
	v.copyInto(tabl);
	return tabl;
    }

    // Retourne un tableau des mots présents dans le fichier
    static Vector tokenDeFichier(String nomfichier){
	File f;
	FileReader readfic;
	BufferedReader entree;
	String ligne;
	Vector v = new Vector();

	try{
	    f = new File(nomfichier);
	    readfic = new FileReader(f);
	    entree = new BufferedReader(readfic);
	    while(true){
		if((ligne = entree.readLine()) == null)
		    break;
		StringTokenizer tok = new StringTokenizer(ligne);
		while(tok.hasMoreTokens())
		    v.addElement(tok.nextToken());
	    }
	    entree.close();
	}
	catch(FileNotFoundException e){
	    Efichier.erreur(e);
	}
	catch(IOException e){
	    Efichier.erreur(e);
	}
	return v;
    }

    static String[] motsDeFichier(String nomfichier){
	Vector v = tokenDeFichier(nomfichier);
	String[] tabm = new String[v.size()];
	v.copyInto(tabm);
	return tabm;
    }

    // Retourne un tableau d'entiers présents dans le fichier.
    static int[] intDeFichier(String nomfichier){
	Vector v = tokenDeFichier(nomfichier);
	int[] tabi = new int[v.size()];

	for(int i = 0; i < v.size(); i++)
	    tabi[i] = Integer.parseInt((String)v.elementAt(i));
	return tabi;
    }

    //////// IV. Mesure du temps CPU (piqué à PGros)
    // Déclenchement et lecture du chrono
    static long chrono = 0 ;
    
    // Lancement du chrono
    static void demarrerChrono() {
	chrono = java.lang.System.currentTimeMillis() ;
    }
    
    // Temps écoulé depuis le démarrage du chrono
    static long tempsChrono() {
	long chrono2 = java.lang.System.currentTimeMillis() ;
	long temps = chrono2 - chrono ;
	return temps;
    }

}

//////////////////////////////////////////////////////////////////////
// Quelques tests
class TestTC{

    static void Usage(){
	System.out.println("java TestTC <nb> <arg1> ... <argn>");
	System.out.println("1 <fic> : lecture d'un fichier en tableau de lignes");
	System.out.println("2 <fic> : lecture d'un fichier d'entiers");
	System.out.println("3 <fic> : lecture d'un fichier en tableau de caractères");
	System.out.println("4 <fic> : exemple de lecture d'un fichier à la volée");
	System.out.println("5 <fic> : exemple de lecture d'entiers dans un fichier à la volée");
	System.out.println("6 : exemple de lecture au clavier");
    }

    public static void main(String[] args){
	int o;

	if(args.length == 0){
	    Usage();
	    System.exit(-1);
	}
	o = Integer.parseInt(args[0]);
	switch(o){
	case 1:
	    String[] tabl = TC.lignesDeFichier(args[1]);
	    
	    for(int i = 0; i < tabl.length; i++)
		System.out.println(""+tabl[i]);
	    break;
	case 2:
	    int[] tabi = TC.intDeFichier(args[1]);
	    
	    for(int i = 0; i < tabi.length; i++)
		System.out.println(""+tabi[i]);
	    break;
	case 3:
	    char[] tabc = TC.charDeFichier(args[1]);

	    for(int i = 0; i < tabc.length; i++)
                System.out.print(""+tabc[i]);
	    break;
	case 4:
	    {
	      // cat
	      Efichier ef = new Efichier(args[1]);
	      String l;

	      do{
		l = ef.lireLigne();
		if(l != null)
		  System.out.println(l);
	      } while(! ef.eof);
	    }
	    break;
	case 5:
	    {
		Efichier ef = new Efichier(args[1]);
		int n;
		
		do{
		    n = ef.lireInt();
		    if(! ef.eof)
			System.out.println(n);
		} while(! ef.eof);
	    }
	    break;	    
	case 6:
	    int n;

	    do{
		System.out.print("Entrer n=");
		n = TC.lireInt();
		if(! TC.eof())
		    System.out.println("n^2=" + (n*n));
	    } while(! TC.eof());
	    break;
	default:
	    Usage();
	    System.exit(-1);
        }

    }
}
