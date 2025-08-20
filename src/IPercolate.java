/**
 * Interface defining the contract for percolation threshold simulations.
 * Enables experimentation with different algorithmic approaches to analyze
 * percolation thresholds and computational efficiency.
 */

public interface IPercolate {

	// Cell states: BLOCKED (1), OPEN (2), FULL (4)
	public static final int BLOCKED = 1;
	public static final int OPEN = 2;
	public static final int FULL = 4;

	/**
	 * Opens a site at specified coordinates if not already open.
	 * Modifies internal state, potentially affecting percolation status.
	 * 
	 * @param row Row index in range [0,N-1]
	 * @param col Column index in range [0,N-1]
	 */
	public abstract void open(int row, int col);

	/**
	 * Returns true if and only if site at specified coordinates is open.
	 * 
	 * @param row Row index in range [0,N-1]
	 * @param col Column index in range [0,N-1]
	 */
	public abstract boolean isOpen(int row, int col);

	/**
	 * Returns true if and only if site at specified coordinates is full.
	 * 
	 * @param row Row index in range [0,N-1]
	 * @param col Column index in range [0,N-1]
	 */
	public boolean isFull(int row, int col);

	/**
	 * Returns true if the simulated system percolates.
	 * Typically indicates a connected path from top to bottom.
	 * 
	 * @return true if the system percolates
	 */
	public abstract boolean percolates();
	
	/**
	 * Returns the count of distinct open sites in the simulation.
	 * 
	 * @return Number of open sites
	 */
	public int numberOfOpenSites();
}