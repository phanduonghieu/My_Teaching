class Pascal {
    public static void main(String[] args){
	// FONCTION A ECRIRE, 
		int N = 10;
		int Pa[][]  = new int[N][N];
		for (int i = 0; i < N; i++){
			Pa[i][0] = 1;
		}
		for (int j = 1; j < N; j++){
			Pa[0][j] = 0;
		}
		for (int i = 1; i < N; i++){
			for (int j = 1; j < N; j++){
				Pa[i][j] = Pa[i-1][j-1] + Pa[i-1][j];
			}
		}
		for (int i = 0; i < N; i++){
			for (int j = 0; j <= i; j++){
				System.out.print(Pa[i][j] + " ");
			}
			System.out.println();
		}
    }
    //public static void PascalLigne() {
	// FONCTION A ECRIRE, 
    //}
}
