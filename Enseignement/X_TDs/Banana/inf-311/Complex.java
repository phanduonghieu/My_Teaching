class Complex{
	
	double re, im;
	
	public static Complex init (double r, double i){
		Complex c = new Complex();
		c.re = r;
		c.im = i;
		return c;
	}
	

	//public static Complex initDeClavier(){
			
	//}
			
	public static void affiche(Complex c){
		System.out.println(c.re + " + " + c.im + " * i ");
	}
	
	public static void main(String[] args){
		System.out.println("Entrer la partie reelle: ");
		double r = TC.lireDouble();
		System.out.println("Entrer la partie imaginaire: ");
		double i = TC.lireDouble();
		affiche(init(r,i));
	}	
	
}
