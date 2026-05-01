class Lissajoux{
	
	public static void main(String[] args){
		int XO = 200; // final : pour fixer la variable.
		int YO = 200;
		int K = 80;
		int A = 3;
		int B = 2;
		double D = 0.9;
		int N = 120;
		double T = 2 * Math.PI/N;
		double t;
		MacLib.initQuickDraw();
		//MacLib.penPat(Gray);
		MacLib.penSize(4,1);
		MacLib.moveTo(XO + K, (int)(YO + K * Math.sin(D)));
		t = 0;
		for (int i = 0; i < N; i++){
			t = t + T;
			MacLib.lineTo(XO + (int)(K * Math.cos(A * t)), 
						  YO + (int)(K * Math.sin(B * t + D)));
		}
	}
	
}
