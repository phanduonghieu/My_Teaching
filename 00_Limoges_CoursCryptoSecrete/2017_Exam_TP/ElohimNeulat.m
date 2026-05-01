// examen de TP Magma 
// Elohim Neulat
// Montrer que la fonction est bijective
// C'est une fonction qui va d'un ensemble fini vers un ensemble fini de meme taille, il suffit de montrer que la fonction est injective ou surjective pour montrer qu'elle est bijective, il suffit alors de regarder KER(F)
// Si KER(f) est reduit a (0,1) ( c'est le neutre de notr eespace de depart )  Alors notre fonction est bijective
// Ker(f)={(x,y) | (1+N)^x * y^N = 1 } 



Paillier:= function(p,q,m,r) // cette fonction prend en entrée p q m et r et nous retourne le chiffrement de paillier associé ou p et q sont les nombres premiers
	n:=p*q;
	return((1+n)^m * ((r^n)mod n));
end function;

p:=RandomPrime(256); // ici je crée mes deux nombre premiers de taille 256 aleatoires
q:=RandomPrime(256);
n:=p*q;

Chiffrementpaillier:=function(m,r) // cette fonction prend juste en etrée m et r, car p et q sont deja generés
	return(Paillier(p,q,m,r));
end function;


// ici je vais generer une suite de 1000 bit aleatoires

ListeDesVotes:=[Random(0, 1): i in [1 .. 1000]];

Zn:=RingOfIntegers(p*q); // ici je crée mon groupe Z/nZ
 
 // ici je vais prendre des elements aleatoires de Zn que je vais appeller r, et je vais coder grace a Paillier (L[i],r) ou les L[i] sont les resultats des votes

R:=[]; // R est la liste pour l'instant vide, qui va recevoir toutes les votes codés par Parillier

for i in ListeDesVotes do
	Append(~R,Chiffrementpaillier(i,Random(Zn))); // j'utilise Append, avec " ~ " Donc c'est une procedure, qui ajoute un element a la liste R, l'element ajouté est le Chiffrement de paillier de i et un element aleatoire dans Zn, i est le ieme vote 


// je vais ici creer la fonction qui prend en entrée p, q et c=Chiffrementpaillier(m,r) et qui nous retourne m et r
fonctaux:=function(x,n)
	return((x-1)/n );
end function;



Dechiffrementpaillier:=function(c)
	n:=p*q;
	phi:=(p-1)*(q-1);
	a:=Modexp(c,phi,n^2);
	return ((fonctaux(a)*Modinv(phi,n)) mod n );
end function;


// ici je vais faire le produit des votes deja codés grace a Pailler, ceux qui sont comptenus dans R
// Grace a la proprieté de la fonction de chiffrement, pour connaitre la somme des tout les votes sans connaitres les votes individuels, nous avons juste a dechiffrer la somme des vites avec Dechiffrementpailler

S:=0;
for i in R do
	S:=(S*i) mod n^2;
// par deffinition S est egal a E(vote 1, R aleatoire1)*E(vote 2, R aleatoire2)*.........*E(vote 1000, R aleatoire1000)=E(vote1+vote2....+vote1000, raleatoire1*raleatoire2...*raleatoire1000)

// Si nous dechiffrons S, nous allons avoir la somme des votes, il suffit ensuite de regarder cette somme et de la comparer avec 500


Resultatsdesvotes:=Dechriffrementpaillier(S);
print("les resultats des votes sont:");
print(Resultatsdesvotes);
print(" le gagnant est :");

if Resultatsdesvotes lt 500 then
	print("le gagnant est le candidat B");
elif Resultatsdesvotes eq 500 then
	print("Il y a egalité");
else 
	print("le gagnant est le candidat A");
end if;

// la fonction de chiffrement fonctionne correctement, mais il y a un probleme d'argument trop large pour la fonction de dechiffrement, si je résould ce probleme, tout le programme fonctionne..... mais je n'ai pas le temps