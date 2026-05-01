class Random{

	public static void main(String[] args){
		System.out.println("Entrer a = ");
		int a = TC.lireInt();
		System.out.println("Entrer b = ");	
		int b = TC.lireInt();
		System.out.println("Entrer N = ");
		long N = TC.lireLong();
		long X = 1;
		For(int n = 0; n < 50; n = n + 1){
			x = (a * x + b) % N;
			System.out.println(x);
		}
	
	}
}
