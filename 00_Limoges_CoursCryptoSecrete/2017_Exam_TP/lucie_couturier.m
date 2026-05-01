//Les fonctions f(m)=(1+N)^m et g(r)=r^N sont deux fonctions bijectives
//Donc E(m,r)=f(m)g(r) est bijective.

//géneration de p et q et calcule de N
p:=RandomPrime(256: Proof := false);
"p = ", p;

q:=RandomPrime(256: Proof := false);
"q = ", q;

N:=p*q;
"N =", N;

//implantation de la fonction de chiffrement
E:= func<m,r | (Modexp((1+N),m,N^(2)*Modexp(r,N,N^(2)))) mod(N^2)>;

//génération de la suite binaire aléatoire de taille 1000
bit_alea := [Random(0,1): i in [1..1000]];

//calcule de R
//on fait une boucle pour chiffrer tous les bits générer
//On multiplie à R au fur et à mesure

R:=1;

for i in [1..1000] do
	R:=(R* E(bit_alea[i],Random(1,N))) mod(N^2);
end for;

//Produit(E(mi,ri))=E(Somme(mi),Produit(ri))
//R:=Produit(E(mi,ri))=Produit(ri)^(N)*(N+1)^(Somme(mi))
//Produit(ri):=R^(N-1 mod (phi(N)) mod(N);
//Somme(mi):=(R*Produit(ri) mod N²)-1 / N

//Déchiffrement
phi:=(p-1)*(q-1);
r:=Modexp(R,(N-1)mod phi,N);
M:=((R*Modexp(r,-N,N^2))mod(N^2)-1)/N;

"M =",M;
if M lt 500 then
	"B a gagné";
elif M gt 500 then
	"A a gagné";
else 
	"A et B sont à égalité";
end if;