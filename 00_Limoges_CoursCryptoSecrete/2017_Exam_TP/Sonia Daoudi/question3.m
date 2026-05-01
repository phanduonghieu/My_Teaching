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

m1 := 1;
r1 := Random(N);

m2 := 0;
r2 := Random(N);

// la fonction E appliquée aux deux messages m1 et m2

E1:= Paillier(m1,r1,N);
E2:=Paillier(m2,r2,N);
print "c1*c2";
E1*E2 mod N^2;

// la fonction E appliquée au message m1 + m2
m:= m1+m2;
r:= r1*r2;
E:=Paillier(m,r,N);
print "c";
E mod N^2;
