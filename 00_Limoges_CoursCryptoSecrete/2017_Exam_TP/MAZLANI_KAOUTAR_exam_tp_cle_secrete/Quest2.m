//Installation du chiffrement avec p et q aléatoires de 256 bits


//génération de p et q aléatoirement de taille 256 bits:
 p := RandomPrime(256: Proof := false);
 q := RandomPrime(256: Proof := false);
 
 //regénérer q tant que c'est égal à p:
 repeat
        q := RandomPrime(256: Proof := false);
    until (q ne p);
 print"\n p=",p;
 print"\n q=",q;
//calculer N:
    N := p*q;
	print"\n N=",N;

//Choisir un m aléatoire dans Z_N	
m := Random(N); 
print "\n m=",m;

//Choisir un r aléatoire dans (Z_N)*
r := Random(1,N); 
print "\n r=",r;

//Calculer l'image de m et r par la focntion E
N_carre := N^2;
print"\n N_carre=",N_carre;
var := 1+N;
var :=  Modexp(var, m, N_carre);
var2 := Modexp(r, N, N_carre);
resultat := var * var2;
E := resultat mod N_carre;
print"\n E(m,r)=",E;