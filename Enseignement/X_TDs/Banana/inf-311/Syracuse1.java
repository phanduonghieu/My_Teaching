class Syracuse1{
	
	static int syra(int x){
		if (x % 2 == 1)
			return 3 * x + 1;
		else 
		 	return x/2;
	}
	
	static void afficheSyra(int x){
		int a = x;
		int k = 0;
		System.out.print(a + " ");
		if (a != 1){
			do{
				a = syra(a);
				k = k + 1;
				System.out.print(a + " ");
			}
			while (a != 1);
			System.out.println();
			System.out.println("Degree de x est " + k);
		}
	}
		
	public static void main(String[] args){
		//System.out.print("Entrer x = ");
		int x = 101;//TC.lireInt();
		int b = x;
		int k = 0;
		//if (x == 1){
		//	System.out.println("Erreur, x > 1");
		//}
		//else{
			//System.out.println("Voila la suite de Syracuse: ");
			//afficheSyra(x);
			MacLib.initQuickDraw();
			MacLib.penSize(1,1);
			MacLib.moveTo(4 * k,b);
			while (b != 1){
				k = k + 1;
				b = syra(b);
				MacLib.lineTo(4 * k,b);
			}
		//} 
	}
}			