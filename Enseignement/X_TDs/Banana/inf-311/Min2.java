class Min2{
	
	public static void main(String[] args){
		System.out.print("Entrer x = ");
		int x = TC.lireInt();
		System.out.print("Entrer y = ");
		int y = TC.lireInt();
		System.out.print("Entrer z = ");
		int z = TC.lireInt();
		int a;
		if (x < y) 
			a = x;
		else 
			a = y;
		if (a < z) 
			System.out.println("Min (x,y,z) = " + a);
		else
			System.out.println("Min (x,y,z) = " + z);
	}
	
}
