//Simulation d'un vote éléctronique pour deux candidats A et B :

//génération de p,q et N:
p := RandomPrime(256: Proof := false);
q := RandomPrime(256: Proof := false);
 repeat
        q := RandomPrime(256: Proof := false);
    until (q ne p);
N := p*q;

//Calculer le chiffrement pour A et pour B:
//pour A:
m_1 := 1;
r_1 := Random(1,N);
N_carre := N^2;
var := 1+N;
var :=  Modexp(var, m_1, N_carre);
var2 := Modexp(r_1, N, N_carre);
resultat := var * var2;
E1 := resultat mod N_carre;
print"\n Pour le candidat A: E(m_1,r_1)=",E1; 

//pour B:
m_2 := 0;
r_2 := Random(1,N);
N_carre := N^2;
var := 1+N;
var :=  Modexp(var, m_2, N_carre);
var2 := Modexp(r_2, N, N_carre);
resultat := var * var2;
E2 := resultat mod N_carre;
print"\n Pour le candidat B: E(m_2,r_2)=",E2;

//Simuler le vote pour A et B:
//Pour le vote éléctronique, l'application de chiffrement doit être homomorphe. Ce qui est le cas.
m := m_1 + m_2;
m := m mod N;
r := r_1 * r_2;
r := r mod N;
N_carre := N^2;
var := 1+N;
var :=  Modexp(var, m, N_carre);
var2 := Modexp(r, N, N_carre);
resultat := var * var2;
E := resultat mod N_carre;
print"\n Simulation du vote: E(m,r)=",E;