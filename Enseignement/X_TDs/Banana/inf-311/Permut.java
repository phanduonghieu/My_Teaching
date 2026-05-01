class Permut{
	public static void main(String[] args){
	// FONCTION A ECRIRE, 
	// la ligne ci dessous permet de compiler le squelette 
	// et devra etre modifiee
		int n = 12;
		int rand, tmp;
		int T[] = new int[n];
		for (int i = 0; i < n; i++){
			T[i] = i;
		}
		for (int i = 0; i < n; i++){
			System.out.print(T[i] + " ");
		}
		for (int i = n-1; i > 0; i--){
			rand = (int) (Math.random() * i);
			tmp = T[rand];
			T[rand] = T[i];
			T[i] = tmp;
		}		
		System.out.println();
		for (int i = 0; i < n; i++){
			System.out.print(T[i] + " ");
		}	
    }
}
