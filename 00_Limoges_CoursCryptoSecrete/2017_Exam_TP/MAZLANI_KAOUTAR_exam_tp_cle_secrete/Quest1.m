// Démontrer que lq fonction E est une bijection:

Une application injective entre deux ensembles de même cardinal est necessairement bijective, 
et c'est bien vérifié dans ce cas, puisque : 
card((Z_N^2)*)=phi(N^2)=Nphi(N)=card(Z_N)card((Z_N)*)
Donc il suffit de vérifier que la fonction E est injective.
Pour montrer que E est injective il faut montrer que:
E(m_1,r_1)=E(m_2,r_2) => (m_1,r_1)=(m_2,r_2) (*)
Or E est un homomorphisme, donc il suffit de montrer la proposition (*) pour le cas de l'élément neutre afin d'avoir l'injectivité.
Et puisque:
  E(m_1,r_1)=E(0,1) => ((1+N)^m_1) . (r_1)^N = (( 1+N)^0). 1^N
                    =>  ((1+N)^m_1) . (r_1)^N = 1 

				
Il faut donc montrer que (m_1,r_1)=(0,1).
On commence par se débarasser de m_1 ou de r_1 dans l'equation, et pour cela, on élève l'équation à la puissance phi(N) 
donc: (((1+N)^m_1) . (r_1)^N)^phi(N) = (1+N)^(m_1.phi(N))
donc: (1+N)^(m_1.phi(N))=1^phi(N)=1
Et donc N divise m_1.phi(N).
Par le thm de Gauss comme N est premier avec phi(N), on obtient que N divise m_1, c'est à dire : 
m = 0 mod n 
et d'autre part, partant de  m = 0 mod n, on a (r_1)^N=1
et donc r_1 = 1 mod N 
D'où l'injectivité de E

Ainsi, E est une fonction bijective.