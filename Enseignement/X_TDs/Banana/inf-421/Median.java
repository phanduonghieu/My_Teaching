class Median{
	
	static int min(int x, int y){
		if (x < y)
			return x;
		else 
			return y;
	}
	
	static int max(int x, int y){
		if (x < y)
			return y;
		else 
			return x;
	}	
	
	public static void main(String[] args){
		System.out.print("Entrer x = ");
		int x = TC.lireInt();
		System.out.print("Entrer y = ");
		int y = TC.lireInt();
		System.out.print("Entrer z = ");
		int z = TC.lireInt();
		//test(x,y);
		//System.out.println(x);
		//System.out.println(y);
		if (x == min(x,min(y,z)))
			System.out.println(min(y,z));
		else{ 
			if (x == max(x,max(y,z)))
				System.out.println(max(y,z));
			else 
				System.out.println(x);
		}
	}
	
}		
