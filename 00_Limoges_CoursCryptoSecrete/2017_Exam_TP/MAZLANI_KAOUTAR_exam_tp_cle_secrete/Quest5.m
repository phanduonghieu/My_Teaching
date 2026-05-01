// chiffrer les bits de cette suite avec chiffrement paillier et multiplier tous les chiffrés et stocker le résultat dans R: 

//après avoir executé le programme de la question précédente qui stock les bits de la suite aléatoire dans le tableau b, on applique le chiffrement de Paillier sur chaque bit:

R := 1;
for i:= 1 to l do
		m := b[i];
		//Choisir un r aléatoire dans (Z_N)*
        r := Random(1,N); 
        //Calculer l'image de m et r par la focntion E
        N_carre := N^2;
        var := 1+N;
        var :=  Modexp(var, m, N_carre);
        var2 := Modexp(r, N, N_carre);
        resultat := var * var2;
        E := resultat mod N_carre;
		//Multiplier tous les chiffrés:
		R := R * E;
		R := R mod N_carre;
	end for;
	
 print"\n R=",R;
	

