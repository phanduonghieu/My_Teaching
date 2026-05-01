Nous voulons montrer que E est isomorphisme, donc un morphisme bijectif:
dans un premier temps: E est un morphisme puisque :
E(m+m' mod n, rr' mod n)=E(m mod n, rmod n).E(m' modn, r'mod n).
Donc (1+n)^(m+m')=(1+n)^(1+n)m'
et (rr')^n=(r^n)(r'^m).
 Et montrons maintenant que c'est une bijection:
Elle l'est puisque une application injective entre deux ensembles de même cardinal est nécéssairement bijective.
Card(Z/n^2Z)= phi(n^2)=card(Z/nZ)card(Z/nZ*) où phi(n) = n(Produit des diviseurs p de n(1-(1/p)).

Il suffit donc de montrer que E est injective et ça revient à montrer :
E(m mod n, r mod n)=E(m' mod n,r' mod n) => (m modn, r mod n) = (m' mod n, r' mod n).
Le vérifier pour l'élément neutre suffit : 
E(m mod n, r mod n)=E(0 mod n,1 mod n) alors (1+n)^m r^n =1
 et puisque 
r^(n*phi(n) = r^(phi(n^2)) congru 1mod (n^2) par Euler alors
((1+n)^m*r^n)^phi(n) = (1+n)^(m*phi(n)) et (1+n)^(m*phi(n)=1^(phi(n)=1
et on en déduit que n divise m*phi(n) et comme m et premier avec phi(n)( par Guauss) on obtien que n divise m donc m congru 0 mod n et il reste à montrer que r congru à 1 mod n.
par m=0mod(n) on à r^n=1 ( r^phi(n)=1mod n) donc r =1 mod n.
Don si 
E(m mod n, r mod n)=E(0 mod n,1 mod n) alors (m mod n, r mod n) = (0 mod n, 1 mod n) d'où l'injectivité de l'application et donc la bijectivité par égalité des cardinaux.
Remarque :
Z/nZ est un groupe additif 
Z/nZ* et Z/n²Z sont multiplicatifs