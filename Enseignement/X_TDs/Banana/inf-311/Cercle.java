public class Cercle{
	static float pi = (float) Math.PI;
	
	public static float circonference(float r){
		return 2 * pi * r;
	}
	
	public static void main (String[] args){
		float c = circonference(5);
		System.out.println("Circonference: " + c);
	}
} 
