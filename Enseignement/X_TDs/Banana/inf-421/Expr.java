class Expr{
	
	char caractere;
	int valeur;
	Expr gauche, droite;
	
	Expr(int i){
		valeur = i;
		caractere = ' ';
	}
	
	Expr(char c){
		caractere = c;
	}
	
	Expr(char op, Expr g, Expr d){
		caractere = op;
		gauche = g;
		droite = d;
	}
	
	static boolean estVariable(char c){
		return Character.isLowerCase(c);
	}
	
	static boolean estOperateur(char c){
		return c == '+' || c == '-' || c == '*';
	}
	
	boolean estValeur(){
		return this.caractere == ' ';
	}
		
	boolean estVariable(){
		return Character.isLowerCase(this.caractere);
	}
	
	boolean estOperateur(){
		return this.caractere == '+' || this.caractere == '-' || this.caractere == '*';
	}
	
	static void ecrirePostfixe(Expr e){
		if (e == null) return;
		ecrirePostfixe(e.gauche);
		ecrirePostfixe(e.droite);
		if (e.estValeur()){ 
			System.out.print(e.valeur);
			System.out.print(' ');
		}
		else{ 
			System.out.print(e.caractere);
			System.out.print(' ');
		}
	}
	
	static void ecrireInfixe(Expr e){
		if (e == null) return;
		if (!e.estValeur() && !e.estVariable()) System.out.print('(');
		ecrireInfixe(e.gauche);
		if (e.estValeur()) 
			System.out.print(e.valeur);
		else{ 
			if (e.estVariable())
				System.out.print(e.caractere);
			if (e.estOperateur()){
				System.out.print(' ');
				System.out.print(e.caractere);
				System.out.print(' ');
			}
		}
		ecrireInfixe(e.droite);
		if (!e.estValeur() && !e.estVariable()) System.out.print(')');
	}
	
	static int valeur(Expr e){
		if (e.gauche.estValeur()){
			if (e.caractere == '+') e.valeur = e.gauche.valeur + e.droite.valeur;
			if (e.caractere == '-') e.valeur = e.gauche.valeur - e.droite.valeur;
			if (e.caractere == '*') e.valeur = e.gauche.valeur * e.droite.valeur;
		}
		if (e.caractere == '+') return valeur(e.gauche) + valeur(e.droite);
		if (e.caractere == '-') return valeur(e.gauche) - valeur(e.droite);
		if (e.caractere == '*') return valeur(e.gauche) * valeur(e.droite);
		return 0;
	}
	
	public static void main(String[] args){
		Expr e1 = new Expr( '*', new Expr('a'), new Expr(10));
		Expr e2 = new Expr( '*',
                        new Expr( '*', 
                                  new Expr( '*', 
                                            new Expr(6), 
                                            new Expr( '+', 
                                                      new Expr( '-',
                                                                new Expr(3),
                                                                new Expr(2)),
                                                      new Expr(1))),
                                  new Expr( '-',
                                            new Expr(9),
                                            new Expr(6))),
                        new Expr(2));
		ecrireInfixe(e2);
		System.out.println();
		ecrirePostfixe(e2);
		System.out.println();
		ecrireInfixe(e1);
		System.out.println();
		ecrirePostfixe(e1);
		System.out.println();
		System.out.println(valeur(e2));
	}
	
}
