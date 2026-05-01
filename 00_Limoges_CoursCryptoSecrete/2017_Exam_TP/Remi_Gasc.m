//EXAMEN MAGMA Remi Gasc

//Question 1:
//On a: Cardinal(Z_N x Z_n *) = Cardinal(Z_N^2 *).
//Il suffit donc de montrer que la fonction E est soit injective soit surjective.
//Montrons qu'elle est surjective:
//Soit x appartenant à Z_(N^2)*.
//Pour m=phi(N^2) et r=x, on a (1+N)^(m)=1, et r^n=r=x, donc tout x dans Z_(N^2)* a un antécédent.
//La fonction E est donc surjective, donc bijective.


//Question 2:
p:=RandomPrime(256);
q:=RandomPrime(256);
N:=p*q;

E:=function(N,m,r)
    c1:=Modexp(1+N,m,N^2);
    c2:=Modexp(r,N,N^2);
    c:=c1*c2 mod N^2;
    return c,N;
end function;


//Question 3:
print "generateur BLUMBLUM";
RS:=RandomSequenceBlumBlumShub(16,1000);	//RS suite de bits aleatoire


//Question 4:
I:={1..1000 by 1};
I;
C:=[1..1000 by 1];
C;
ZN:=ResidueClassRing(N);

for i in I do
    r:=Random(0,N-1);
    C[i]:=E(N,C[i],r);
end for;

C;

//Multiplication de tous les chiffres:
R:=1;
for i in I do
    P:=P*C[i];
end for;

R;

//Question 5:
//Fonction de dechiffrement D:
D:=function(c,N);
	m1:=Modexp(c,1,N^2);
	m2:=Modexp(r,-N,N^2);
	m:=m1*m2;
	m:=m-1;
	m:=m/N;
	return m;
end function;

m:=D(R,N);
m;