import java.io.*;
class Lire{
	
	static int lireInt() {
		int n=0;
		try{
			n=Integer.parseInt(in.readLine());
		} 
		BufferedReader in =new BufferedReader(new InputStreamReader(System.in));
		catch(IOException e){
		}
		return n;
	}
	
	static float lireFloat() {
		float n=0;
		try{
			Float nn=new Float(in.readLine());
			n = nn.floatValue();
		} 
		BufferedReader in =new BufferedReader(new InputStreamReader(System.in));
		catch(IOException e){
		}
		return n;
	}
	
	public static void main(String[] args){
		//int n = 0;
		int n = lireInt();
		System.out.println(n);

}
}