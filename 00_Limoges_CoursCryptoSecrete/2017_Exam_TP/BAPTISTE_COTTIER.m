/*Les deux ensembles de départ et d'arrivée ont le même cardinal (n*phi).
Il suffit donc de montrer uniquement l'injectivité ou la surjectivité.

on va montrer qu'elle est injective

soit c1 le chiffré de (m1,r1) et c2= le chiffre de (m2,r2)
Supposons qu'on ait c1=c2. Alors (1+N)^m1 * r1^N = (1+N)^m2*r2^N d'où

(1+N)^(m1-m2) * (r1/r2)^N = 1 mod N^2

cela implique que (1+N)^k*(m1-m2)=1 mod N^2 donc k(m1-m2) est un multiple
de l'ordre de (1+N) et donc un multiple de N. D'où m1-m2=0 mod N ce qui 
équivaut à m1=m2 et ainsi on prouve l'injectivité de la fonction E. 

E est une fonction injective donc le cardinal de l'ensemble de départ est le cardinal de l'ensemble d'arrivée :

E est bijective 

*/

//On génère deux entiers de 256 bits
p:= RandomPrime(256);
q:= RandomPrime(256);

N:=p*q;
phi:=(p-1)*(q-1);

Paillier:=function(m)
	r:=Random(1,N-1);
	c:=(1+N)^m * Modexp(r,N,N^2);
	return c;
	end function;


//On initialise les tableaux
b:=[];
c:=[];
r:=[];
R:=1;

//On génère les 1000 chiffrés
for i:=1 to 1000 do 
 	b[i]:=Random(1);
 	c[i]:=Paillier(b[i]);
        R:=R*c[i];
 end for;

/* Pour le déchiffrement, on remarque que c = r^N mod N (1)(grâce au binôme de Newton)
de même, (c/r^N)=1+m.N mod N^2 (2)

de là on déduit : 

de (1):
r = c^(N^-1 mod phi) mod N (c'est ici que la connaissance de p et q est utilisée)

de (2)rR:=R*
m=[(c*r^-N mod N^2 ) - 1]/N 


Dans ce contexte, le chiffré à déchiffrer est R 

*/


//On retrovue la valeur m
InvN:=(N,phi);
rR:=(c^InvN) mod N;

mR:=(R*rR^(-N)) mod N^2;
mR:=(mR-1)/N;

if mR lt 500 then
    print "A a gagné";
elif mR gt 500 then
    print "B a gagné";
else 
    print "égalité";
end if 