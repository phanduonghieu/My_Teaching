// générer une suite binaire de 1000 bits aléatoire

//Pour cela, on va utiliser le générateur aéatoire Blum Blum Shub:
    l := 1000; // la taille de la suite aléatoire qu'on va générer
	b := AssociativeArray(); //le tableau b dans lequel on va stocker la suite 
	p := RandomPrime(256);
	q := NextPrime(256);
	p_mod := p mod 4;
	q_mod := q mod 4;

	// On génère p et q deux entiers de Blum
	while (p_mod ne 3) or (q_mod ne 3) do
		p := RandomPrime(256);
		q := NextPrime(p);
		p_mod := p mod 4;
		q_mod := q mod 4;
	end while;
	
	// On prend n = p*q un module RSA
	n := p*q;

	// On prend un x aléatoire de Zn et dont le symbole de Jacobi (a/n) = 1
	x := Random(1,n-1);
	while (GCD(x,n) ne 1 or JacobiSymbol(x,n) eq  -1)  do 
		x := Random(1,n-1);
	end while;
	
	// On définit la suite avec x0 = x² mod n et x_i = x_(i-1)² mod n et on extrait le bit b_i = x_i mod 2
	x0 := Modexp(x,2,n);
	for i:= 1 to l do
		x_i := Modexp(x0,2,n);
		b[i] := x_i mod 2;
		x0 := x_i;
		print b[i];
	end for;
	
//La suite binaire est stockée dans le tableau b. 

