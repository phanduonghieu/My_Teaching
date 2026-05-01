"""
once you've found the input labels which make the circuit return `true`
i.e. the 1-label of the output gate, 
then hash their concatenation,
and xor with the provided string to obtain the flag
"""

import hashlib
import json

from yao import evaluate_gc
from public_data import gc_tables
from private_data import keys, flag # comment this line when running

def xor(A, B):
    return bytes(a ^ b for a, b in zip(A, B))


##########################################################


circuit_file = "circuit.json"
with open(circuit_file) as json_file:
    circuit = json.load(json_file)
    

# ????????????????? 
inputs = {
 1: ?????????????????,
 2: ?????????????????,
 3: ?????????????????,
 4: ?????????????????
}


evaluation = evaluate_gc(circuit, g_tables, inputs)
print (evaluation) # the output label of the output wire of the circuit

# circuit should return `true`, i.e. the 1-label of the output gate
for i in circuit['outputs']:
    assert evaluation[i] == keys[i][1]


##########################################################


msg = "{}:{}:{}:{}".format(inputs[1], inputs[2], inputs[3], inputs[4])
msg = msg.encode('ascii')

m = hashlib.sha512()
m.update(msg)
m.digest()

xor_flag = b'M\xb0\xbc\xce\xae#\xca\xb1\xc3\xbd\x1ew\xb6\xab\xa2C\x07X\xf7Y\\\xee\xe6\x96\x18\xc2>\xaf/\x18\x918\x0es\xc8\xdc\xf9'

print( xor(m.digest(), xor_flag) ) # the flag, it should be a str in the format `ens{...}`