class Pgcd{

	public static void main(String[] args){
	
		System.out.println("Entrer x = ");
		int x = TC.lireInt();
		System.out.println("Entrer y = ");
		int y = TC.lireInt();
		int a;
		if ((x == 0) && (y == 0))
			System.out.println("Erreur");
		else{
			while (x != 0){
				if (x > y){
					a = x;
					x = y;
					y = a;
				}
				else{
					a = y - x;
					y = x;
					x = a;
				}
			}
			System.out.println("pgcd = " + y);
		}	
		
	}
}	
				 
