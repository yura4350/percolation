/**
 * Interface for Union-Find data structure implementations.
 * Supports efficient connectivity queries and set operations.
 */

public interface IUnionFind {

	/**
	 * Initializes N isolated components in range [0,N-1].
	 */
	public void initialize(int n);

	/**
	 * Returns the number of disjoint components.
	 */
	public int components();

	/**
	 * Returns the identifier of the component containing element x.
	 */
	public int find(int x);

	/**
	 * Returns true if elements p and q are in the same component.
	 */
	public boolean connected(int p, int q);

	/**
	 * Merges the sets containing elements p and q.
	 */
	public void union(int p, int q);
	
	/**
	 * Returns the total number of elements.
	 */
	public int size();
}
