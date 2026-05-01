class Exo1{
	
	static int appro(double eps){
		int n = 1;
		//int fac = 1;
		double s = 1.0;
		while (s > eps){
			n = n + 1;
			//fac = fac * n;
			s = s/(n*n)*(n-1);
		}
		return n;
	}
	
	static double calcul(int n){
		double e = 1.;
		for (int i = 0; i < n; i++) e = 1 + e/(n-i);
		return e;
	}
	
	public static void main(String[] args){
		int n = appro(0.0000001);
		double e = calcul(n);
		System.out.println(n);
		System.out.println(e);
	}
	
}