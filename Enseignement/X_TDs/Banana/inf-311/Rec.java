class Rec{
	
	static int k = 0;
	
//Exercice 1 & 2;	
	static int pgcd(int a, int b){
		System.out.println(a + " " + b);
		if (b == 0)
			return Math.abs(a);
		else 
			return pgcd(b, a%b);
	}
	
///////////////////////////////////////////////////////////////////////////	
//Exercice 3;	
	static int exp(int a, int b){
		int c;
		if (b == 1){
			k = k + 1;
			return a;
		}
		else 
			if (b%2 == 1){
				k = k + 1;
				c = exp(a,(b-1)/2);
				return c * c * a; 
			}
			else{
				k = k + 1;
				c = exp(a,b/2);
				return c * c;
			}
	}
	
////////////////////////////////////////////////////////////////////////////
//Exercice 4;	
	static int exp1(int a, int b){
		if (b == 1){
			k = k + 1;
			return a;
		}
		else 
			if (b%2 == 1){
				k = k + 1;
				return exp1(a,(b-1)/2) * exp1(a,(b-1)/2) * a; 
			}
			else{
				k = k + 1;
				return exp1(a,b/2) * exp1(a,b/2);
			}
	}
	
///////////////////////////////////////////////////////////////////////////
//Exercice 5;
	static int fib(int n){
		if (n <= 1){ 
			k = k + 1;
			return 1;
		}
		else{
			k = k + 1;
			return fib(n-1) + fib(n-2);
		}
	}
	
///////////////////////////////////////////////////////////////////////////
//Exercice 6
	static int fib1(int n){
		int [] T = new int [n+1];
		T[0] = 1;
		T[1] = 1;
		for (int i = 2; i <= n; i++)
			T[i] = T[i-1] + T[i-2];
		System.out.println("La suite de Fibonacci est: ");
		for (int i = 0; i <= n; i++)
			System.out.print(T[i] + " ");
		System.out.println();
		return T[n];
	}
	
	static int fib2(int n){
		int a,b,c;
		a = 1;
		b = 1;
		c = 0;
		if (n <= 1)
			return a;
		else{
			for (int i = 2; i <= n; i++){
				c = a + b; 
				a = b;
				b = c;
			}
			return c;
		}
	}
	
////////////////////////////////////////////////////////////////////////////
	
	public static void main(String[] args){
		int x,y;
		System.out.print("Entrer x = ");
		x = TC.lireInt();					
		//System.out.print("Entrer y = ");
		//y = TC.lireInt();
		//System.out.println("Exercice 1 & 2: ");
		//System.out.println("     Pgcd(x,y) = " + pgcd(x,y));
		//System.out.println("Exercice 3 & 4: ");
		//System.out.println("     " + x + " puissance " + y + " = " + exp(x,y));
		//System.out.println("     Le nombre d'appels recursifs est " + k);
		y = fib2(x-1);
		System.out.println("L'elememt " + x + "-ieme de la suite Fibonacci est "
				+ y);
	}
	
}
