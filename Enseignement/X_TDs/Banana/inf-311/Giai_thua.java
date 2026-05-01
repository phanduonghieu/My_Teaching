class Giai_thua{

	static int f(int x){
			return x*x;
	}
	
	public static void main(String[] args){
		int i;
		int s = 1;
		for(i = 1; i <= 5; i++){
			s = s * i;
			System.out.println(s);
		}
		System.out.println(f(s));		
		
	}
}
