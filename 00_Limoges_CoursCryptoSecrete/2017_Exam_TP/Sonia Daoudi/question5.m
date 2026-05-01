BBS := function(l)
	b := AssociativeArray();
	p := RandomPrime(512);
	q := NextPrime(p);
	p_mod := p mod 4;
	q_mod := q mod 4;

	// On génère p et q deux entiers de Blum
	while (p_mod ne 3) or (q_mod ne 3) do
		p := RandomPrime(512);
		q := NextPrime(p);
		p_mod := p mod 4;
		q_mod := q mod 4;
	end while;
	
	// On prend n = p*q un module RSA
	n := p*q;

	// On prend un x aléatoire de Zn,  premier avec n et < n
	x := Random(1,n-1);
	while GCD(x,n) ne 1 and (x gt n) do 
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
	return b;
end function;
 
m := BBS(1000);

r:= AssociativeArray();

s_m := 0;
s_r := 0;

Paillier := function(m,r,N)
	variable_temporaire := 1+N;
	E:= Modexp(variable_temporaire,m,N^2);
	variable_temporaire:= Modexp(r,N,N^2);	
	E:= E*variable_temporaire;
	return E;
end function;

p := RandomPrime(256);
q := RandomPrime(256);
N := p*q;

for i:= 1 to 1000 do
	r[i]:= Random(N);
        r;
end for;

for j:= 1 to 1000 do
	for i:= 1 to 1000 do
		s_m := s_m+m[j];
		s_r := s_r* r[i];
	end for;
end for;
// à ce stade la nous avons la somme de tout les message et lae produit de tt les aléa et comme E est un homomorphisme alors:

E:=Paillier(s_m,s_r,N);
print "c";
E mod N^2;