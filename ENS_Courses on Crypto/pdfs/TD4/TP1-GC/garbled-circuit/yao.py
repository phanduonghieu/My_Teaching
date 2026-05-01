from block_cipher import encrypt, decrypt
from random import shuffle, randrange


def generate_random_label():
    return randrange(0, 2**24) # get a pseudorandom bitstring of length 24


def garble_label(key0, key1, key2):
    """
    key0, key1 = two input key labels
    key2 = output key label
    """
    gl = encrypt(key2, key0, key1) # encrypt the output label with the input labels
    validation = encrypt(0, key0, key1) # value 0 is used for checking the correctness of evaluation
    return (gl, validation)


def evaluate_gate(garbled_table, key0, key1):
    """
    Return the output label unlocked by the two input labels,
    or raise a ValueError if no entry is a correct eval given key0,key1
    """
    for g in garbled_table:
        gl, v = g
        label = decrypt(gl, key0, key1)
        validation = decrypt(v, key0, key1)
        
        if validation == 0:
            return label
        
    raise ValueError("None of the entries correctly evaluated; invalid input labels")


def evaluate_gc(circuit, g_tables, inputs):
    """
    Evaluate a garbled circuit with given input labels.
    
    Keyword arguments:
    circuit   -- dict containing circuit spec
    g_tables  -- garbled tables of gates 
    inputs  -- dict mapping wires to labels, both initial and intermediate input wires
    
    Returns:
    evaluation -- a dict mapping output wires to the result labels
    """
    gates        = circuit["gates"] # dict containing circuit gates
    wire_outputs = circuit["outputs"]   # list of output wires
    wire_inputs  = {}               # dict containing Alice and Bob inputs
    evaluation   = {}               # dict containing result of evaluation

    wire_inputs.update(inputs)
    
    # Iterate over all gates, sorted by id according to circuit's description
    for gate in sorted(gates, key=lambda g: g["id"]):
        gate_id, gate_in = gate["id"], gate["in"]

        key0 = wire_inputs[gate_in[0]] # take the first input label
        key1 = wire_inputs[gate_in[1]] # take the second input label
        
        garbled_table = g_tables[gate_id] # take the garbled table of the gate
        msg = evaluate_gate(garbled_table, key0, key1) # evaluate the gate
        
        wire_inputs[gate_id] = msg

    # After all gates have been evaluated, we assign output labels to the output wires, store in a dict
    for out in wire_outputs:
        evaluation[out] = wire_inputs[out]

    return evaluation
    
    
    
    

class GarbledGate:
    """A representation of a garbled gate.
    Keyword arguments:
    gate  -- dict containing gate spec
    keys  -- dict mapping each wire, inputs and outputs, to a pair of key labels
    """

    def __init__(self, gate, keys):
        self.keys                = keys          # dict of (wire,a pair of key labels for values 0 & 1)
        self.input               = gate["in"]    # list of inputs' ID
        self.output              = gate["id"]    # ID of output
        self.gate_type           = gate["type"]  # Gate type: OR, AND, ...
        self.garbled_table       = {}            # The garbled table of the gate

        labels0 = keys[self.input[0]]
        labels1 = keys[self.input[1]]
        labels2 = keys[self.output]
        
        if self.gate_type == "AND":
            self.garbled_table = self._gen_garbled_AND_gate(labels0, labels1, labels2)
        else: # the TP considers AND-only circuits
            raise NotImplementedError("Gate type `{}` is not implemented".format(self.gate_type))


    def _gen_garbled_AND_gate(self, labels0, labels1, labels2):
        """
        labels0, labels1 = two input key labels
        labels2 = output key label
        """
        key0_0, key0_1 = labels0
        key1_0, key1_1 = labels1
        key2_0, key2_1 = labels2
        
        G = []
        G.append(garble_label(key0_0, key1_0, key2_0))
        G.append(garble_label(key0_0, key1_1, key2_0))
        G.append(garble_label(key0_1, key1_0, key2_0))
        G.append(garble_label(key0_1, key1_1, key2_1))
        # randomly shuffle the table so you don't know what the labels correspond to
        shuffle(G)
        
        return G


    def get_garbled_table(self):
        """Return the garbled table of the gate."""
        return self.garbled_table
    
    


class GarbledCircuit:
    """
    A representation of a garbled circuit.
    Keyword arguments:
    circuit -- dict containing circuit spec
    """

    def __init__(self, circuit):
        self.circuit        = circuit
        self.gates          = circuit["gates"]  # list of gates
        self.wires          = set()             # list of circuit wires

        self.keys           = {}  # dict of (wire,pair of key labels)
        self.garbled_tables = {}  # dict of (gate,garbled_table)

        # Retrieve all wire IDs from the circuit
        for gate in self.gates:
            self.wires.add(gate["id"])
            self.wires.update(set(gate["in"]))
        self.wires = list(self.wires)

        self._gen_keys()
        self._gen_garbled_tables()


    def _gen_keys(self):
        """Create pair of key labels for each wire."""
        for wire in self.wires:
            self.keys[wire] = (
                    generate_random_label(), # generate a random label 
                    generate_random_label()
                    )

    def _gen_garbled_tables(self):
        """Create the garbled table of each gate."""
        for gate in self.gates:
            garbled_gate = GarbledGate(gate, self.keys)
            self.garbled_tables[gate["id"]] = garbled_gate.get_garbled_table()

    def get_garbled_tables(self):
        """Return dict (gate,garbled_table)"""
        return self.garbled_tables

    def get_keys(self):
        """Return dict (wire,pair of key labels)"""
        return self.keys