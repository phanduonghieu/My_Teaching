//Première partie : génération des points de la courbe qui seront utilisés par le générateur aléatoire (d'après le sujet seul les points sont aléatoires, la courbe est la même à chaque fois)



p:=115792089210356248762697446949407573530086143415290314195533631308867097853951;
K:=GF(p);
a:=-3;
b:=0x5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b;
E:=EllipticCurve([K!a,K!b]);
n:=Order(E);



pqGen:=function(C)	
	p:=Random(C);
	k:=Random([1..n]);
	q:=k*p;
	return [p,q];
end function;



if IsPrime(n) then
	randpq:=pqGen(E);
	P:=randpq[1];
	Q:=randpq[2];
end if;



P;
Q;


//______________________________________________________________________
//Deuxième partie : générateur pseudo-aléatoire



Iteration:=function(C,p,q,sim1)
	A:=sim1*p;
	r:=IntegerRing()!(ElementToSequence(A)[1]);
	B:=r*p;
	s:=IntegerRing()!(ElementToSequence(B)[1]);
	C:=r*q;
	t:=IntegerRing()!(ElementToSequence(C)[1]);
	return [s,t];
end function;



SEED:=Random([1..n]);



RandGen:=function(C,p,q,size,seed)
	n:=Order(C);
	s:=seed;
	randseq:=[];
	for i in [1..size] do
		I:=Iteration(C,p,q,s);
		s:=I[1];
		randseq:=Append(randseq,I[2]);
	end for;
	return randseq;
end function;



RandGen(E,P,Q,100,SEED);


//________________________________________________________________________
//Troisième partie 



//Grace à la fonction "Points" et k on a :
//	-Connaissance de ri <-> Connaissance de ((si-1)P)
//	-Connaissance de si <-> Connaissance de (riP)
//	-Connaissance de ti <-> Connaissance de (kriP)
//Donc de manière évidente :
//	-Connaissance de si -> Connaissance de ri+1
//	-Connaissance de ri -> Connaissance de si -> Connaissance de ti
//De plus E est d'ordre premier donc groupe cyclique -> k est inversible (tant que non nul) donc on peut retrouver A avec la donnée kA, cela nous donne donc :
//	-Connaissance de ti <-> Connaissance de si
//	->ri+1 ...



IterAttack:=function()



Attack:=function(C,p,q,size,t1,t2,k)
