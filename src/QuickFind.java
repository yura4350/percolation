/**
 * Quick Find union-find data structure implementation.
 * Provides O(1) find operations but O(N) union operations.
 * Suitable for scenarios with many find queries and few unions.
 */

public class QuickFind implements IUnionFind {
	private int[] myID;           // Component identifier for each element
	private int myComponents;      // Number of connected components

	/**
	 * Default constructor with 10 components.
	 */
	public QuickFind() {
		this(10)	;
	}

	/**
	 * Constructor that creates N isolated components.
	 */
	public QuickFind(int N) {
		initialize(N);
	}

	/**
	 * Initializes N isolated components numbered 0 through N-1.
	 */
	public void initialize(int n) {
		myComponents = n;
		myID = new int[n];
		for (int i = 0; i < n; i++) {
			myID[i] = i;
		}
	}

	/**
	 * Returns the number of connected components.
	 */
	public int components() {
		return myComponents;
	}

	/**
	 * Returns the component identifier for element x.
	 * O(1) time complexity.
	 */
	public int find(int x) {
		return myID[x];
	}

	/**
	 * Checks if elements p and q are in the same component.
	 * O(1) time complexity.
	 */
	public boolean connected(int p, int q) {
		return myID[p] == myID[q];
	}

	/**
	 * Merges components containing elements p and q.
	 * O(N) time complexity - updates all elements in the component.
	 */
	public void union(int p, int q) {
		if (connected(p, q))
			return;
		int pid = myID[p];
		for (int i = 0; i < myID.length; i++)
			if (myID[i] == pid)
				myID[i] = myID[q];
		myComponents -= 1;
	}
	
	/**
	 * Returns the total number of elements in the data structure.
	 */
	public int size() {
		return myID.length;
	}
}
