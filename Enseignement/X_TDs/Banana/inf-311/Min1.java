class Min1{
	
	static int bimin(int x, int y){
		if (x < y)
			return x;
		else 
			return y;
	}
	
	static int trimin(int x, int y, int z){
		return bimin(bimin(x,y),z);
	}
	
	public static void main(String[] args){
		System.out.print("Entrer x = ");
		int x = TC.lireInt();
		System.out.print("Entrer y = ");
		int y = TC.lireInt();
		System.out.println("Math.Min (x,y) = " + Math.Min(x,y));
		System.out.println("Min (x,y) = " + bimin(x,y));
		System.out.print("Entrer z = ");
		int z = TC.lireInt();
		System.out.println("Min (x,y,z) = " + trimin(x,y,z));
	}
	
}
