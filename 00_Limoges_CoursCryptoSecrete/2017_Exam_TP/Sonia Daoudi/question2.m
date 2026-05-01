//Données
//Pour chaque message , un r est généré aléatoirement
Paillier := function(m,r)
	p := RandomPrime(256);
	q := RandomPrime(256);
	N := p*q;
	variable_temporaire := 1+N;
	E:= Modexp(variable_temporaire,m,N^2);
	variable_temporaire:= Modexp(r,N,N^2);	
	E:= E*variable_temporaire;
	return E;
end function;