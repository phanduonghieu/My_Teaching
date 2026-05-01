from yao import GarbledCircuit
import json


circuit_file = "circuit.json"
with open(circuit_file) as json_file:
    circuit = json.load(json_file)

# creates a new garbled circuit each time this module is called
gc = GarbledCircuit(circuit)

gc_tables = gc.get_garbled_tables()
keys = gc.get_keys()


print("gc_tables = {}".format(repr(gc_tables)))
print("\nkeys = {}".format(repr(keys)))
