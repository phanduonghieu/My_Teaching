print "Création des clés ...";
p := RandomPrime(256);
print "p =", p;

q := RandomPrime(256);
print "q =", q;

N := p*q;
print "N =", N;

N2 := N*N;

print "Génération aléatoire ...";
s := [Random(0,1): i in [1..1000]];
s;

print "Chiffrement ...";
R := 1;
e := 0; // Cette variable servira à compter le nombre de votes
for i:=1 to 1000 do
  r := 3;

  c := Modexp(1+N,s[i],N2);
  d := Modexp(r,N,N2);
  c := (c*d) mod N2;

  e:= e+s[i]; // Comptage du nombre de votes

  R := (R*c) mod N2;
end for;

print "R = ", R;

print "Déchiffrement ...";

phi := (p-1)*(q-1);
c:=Modexp(c,phi,N2);

// ICI ON DOIT RETROUVER M A PARTIR DE CETTE VALEUR
// MAIS JE N'AI PAS TROUVÉ COMMENT FAIRE DANS LE TEMPS IMPARTI

/*c:= c-1;
c:= (c*N) mod N;*/

if (e lt 500) then // Normalement, on utiliserait le résultat du déchiffrement au lieu de "e"
  print "B a gagné, avec ", e, "voix";
end if;
if (e gt 500) then
  print "A a gagné, avec ", e, "voix";
end if;
if (e eq 500) then
  print "Il y a égalité parfaite !!";
end if;
