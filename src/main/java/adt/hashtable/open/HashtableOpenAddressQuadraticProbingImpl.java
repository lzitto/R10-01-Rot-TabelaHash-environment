package adt.hashtable.open;

import adt.hashtable.hashfunction.HashFunctionClosedAddressMethod;
import adt.hashtable.hashfunction.HashFunctionOpenAddress;
import adt.hashtable.hashfunction.HashFunctionQuadraticProbing;

public class HashtableOpenAddressQuadraticProbingImpl<T extends Storable>
		extends AbstractHashtableOpenAddress<T> {

	public HashtableOpenAddressQuadraticProbingImpl(int size,
			HashFunctionClosedAddressMethod method, int c1, int c2) {
		super(size);
		hashFunction = new HashFunctionQuadraticProbing<T>(size, method, c1, c2);
		this.initiateInternalTable(size);
	}

	@Override
	public void insert(T element) {
		if (element == null) return;

		int probe = 0;
		while (probe < this.table.length) {
			int hash = ((HashFunctionOpenAddress<T>) this.hashFunction).hash(element, probe);

			if (table[hash] == null || table[hash] instanceof DELETED) {
				table[hash] = element;
				elements++;
				return;
			} else {
				probe++;
				COLLISIONS++;
			}
		}
	}

	@Override
	public void remove(T element) {
		if (element == null) return;

        int probe = 0;
        while (probe < this.table.length) {
            int hash = ((HashFunctionOpenAddress<T>) this.hashFunction).hash(element, probe);
            if (table[hash] == null) {
                break;
            } else if (table[hash].equals(element)) {
                table[hash] = new DELETED();
                elements--;
                break;
            }
            probe++;
        }
	}

	@Override
	public T search(T element) {
		if (element == null) return null;

        int probe = 0;
        while (probe < this.table.length) {
            int hash = ((HashFunctionOpenAddress<T>) this.hashFunction).hash(element, probe);
            if (table[hash] == null) {
                return null;
            } else if (table[hash].equals(element)) {
                return element;
            }
            probe++;
        }
        return null;
	}

	@Override
	public int indexOf(T element) {
		if (element == null) return -1;

        int probe = 0;
        while (probe < this.table.length) {
            int hash = ((HashFunctionOpenAddress<T>) this.hashFunction).hash(element, probe);
            if (table[hash] == null) {
                return -1;
            } else if (table[hash].equals(element)) {
                return hash;
            }
            probe++;
        }
        return -1;
	}
}
