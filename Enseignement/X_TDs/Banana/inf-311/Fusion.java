class Fusion
{
    // La fonction triFusion tri le tableau tab en appelant
    // la fonction triFusionRecursif 
    static void triFusion(String [] tab)
    {
	triFusionRecursif(tab,0,tab.length-1);
    }

    // la fonction triFusionRecursif trie les elements du tableau tab
    // se trouvant de l'indice p a l'indice q inclu
    static void triFusionRecursif(String [] tab,int p, int q)
    {
	int r=(p+q)/2;
	if (q>p)
	    {
		// on trie recursivement la moitie de gauche
		triFusionRecursif(tab,p,r);
		// on trie recursivement la moitie de droite
		triFusionRecursif(tab,r+1,q);
		// on fusionne les deux moities triees
		fusionneTableauxTries(tab,p,r,q);
	    }
    }

    // la fonction fusionneTableauxTries fusionne les tableaux tries
    // se trouvant respectivement de l'indice p a l'indice r et
    // de l'indice r+1 a l'indice q inclu
    static void fusionneTableauxTries(String [] tab, int p, int r, int q)
    {
	// tabl2 est un tableau temporaire
	String [] tab2=new String[q-p+1];

	// on recopie les elements du tableau trie de droite en tete
	// de tab2
	for(int i=p;i<=r;i++)
	    tab2[i-p]=tab[i];

	// on recopie les elements du tableau trie de gauche a la
	// suite de tab2 EN INVERSANT L'ORDRE DE CES ELEMENTS
	for(int i=r+1;i<=q;i++)
	    tab2[q-p+r+1-i]=tab[i];

	// les indices i et j parcourent tab2, l'indice i en partant 
	// de la gauche et allant vers la droite, l'indice j faisant
	// l'inverse 
	int i=0;
	int j=q-p;
	// l'indice k permet de replacer les elements ordonnes dans le
	// tableau initial tab
	int k=p;
	while (i<=j)
	    {
		if (tab2[i].compareTo(tab2[j])<=0)
		    {
			tab[k]=tab2[i];
			i++;
		    }
		else
		    {
			tab[k]=tab2[j];
			j--;
		    }
		k++;
	    }
    }
	
    public static void main(String [] args)
    {
	String [] mots=TC.motsDeFichier("fichier.txt");

	for(int i=0;i<mots.length;i++)
	    System.out.print("["+mots[i]+"] ");
	System.out.println();
	triFusion(mots);
	for(int i=0;i<mots.length;i++)
	    System.out.print("["+mots[i]+"] ");

    }
}

