"""
This file serves as an example of how to load the garbled circuit
and evaluate it with input key labels.

Note: the ACTUAL `g_tables` for the TP are in `public_data.py`, and are NOT used in this example.
"""

import json

from yao import evaluate_gc
# each time this module is called, it creates a new garbled circuit
# using the circuit's description in `circuit.json`
from generate_garbled_circuit import gc_tables, keys 


circuit_file = "circuit.json"
with open(circuit_file) as json_file:
    circuit = json.load(json_file)
        

inputs = {}
for i in circuit["inputs"]:
    v = keys[i][1] # take the 1-label of each wire, i.e. the key label corresponding to value 1
    inputs[i] = v # and set them to be inputs

# evaluate the circuit with the provided inputs, i.e. all input wires are 1-labels.
# the eval will error if the provided inputs are not valid label keys,
# i.e. do not match either of the `keys` made by `generate_garbled_circuit.py`
evaluation = evaluate_gc(circuit, gc_tables, inputs)
print("")
print(evaluation) # it should return the key 1-label of the output gate, since the circ are all AND gates

