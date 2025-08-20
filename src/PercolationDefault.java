import java.util.Arrays;

/**
 * Base implementation of percolation simulation using depth-first search.
 * Provides core functionality for grid-based percolation analysis with
 * extensible design for different search algorithms.
 * 
 * @author Kevin Wayne, wayne@cs.princeton.edu
 * @author Owen Astrachan, ola@cs.duke.edu
 * @author Jeff Forbes, forbes@cs.duke.edu
 */

public class PercolationDefault implements IPercolate{
    
	protected int[][] myGrid;    // Grid representation with cell states
	protected int myOpenCount;   // Count of open cells

	/**
	 * Initializes an NxN grid with all cells blocked.
	 * 
	 * @param n Size of the square grid
	 */
	public PercolationDefault(int n) {
		myGrid = new int[n][n];
		myOpenCount = 0;
		for (int[] row : myGrid) {
			Arrays.fill(row, BLOCKED);
		}
	}

	/**
	 * Opens a cell at specified coordinates and updates connected cells.
	 * Calls updateOnOpen to propagate changes through the grid.
	 */
	@Override
	public void open(int row, int col) {
		
		if (! inBounds(row,col)) {
			throw new IndexOutOfBoundsException(
					String.format("(%d,%d) not in bounds", row,col));
		}
		if (myGrid[row][col] != BLOCKED) {
				return;
		}
		myOpenCount += 1;
		myGrid[row][col] = OPEN;
		updateOnOpen(row,col);
	}

	/**
	 * Returns true if the cell at specified coordinates is open.
	 */
	public boolean isOpen(int row, int col) {
		
		if (! inBounds(row,col)) {
			throw new IndexOutOfBoundsException(
					String.format("(%d,%d) not in bounds", row,col));
		}
		return myGrid[row][col] != BLOCKED;
	}

	/**
	 * Returns true if the cell at specified coordinates is full.
	 */
	public boolean isFull(int row, int col) {
		
		if (! inBounds(row,col)) {
			throw new IndexOutOfBoundsException(
					String.format("(%d,%d) not in bounds", row,col));
		}
		
		return myGrid[row][col] == FULL;
	}

	/**
	 * Updates cell states when a new cell is opened.
	 * Checks if the opened cell should be marked as full based on
	 * its position and neighboring cells.
	 */
	protected void updateOnOpen(int row, int col) {
		if (row == 0) {
			// Top row cells are automatically full
			search(row,col);
			return;
		}
		int[] rd = {-1,0,0,1};
		int[] cd = {0,-1,1,0};
		for(int k=0; k < rd.length; k++) {
			int nr = row + rd[k];
			int nc = col + cd[k];
			
			// Check if any neighbor is full
			if (inBounds(nr,nc) && isFull(nr,nc)) {
				search(row,col);
				return;             // No need to continue searching
			}
		}
	}

	/**
	 * Determines if the system percolates by checking for full cells in bottom row.
	 */
	public boolean percolates() {
		// Check bottom row for fullness
		for (int col = 0; col < myGrid[myGrid.length - 1].length; col++) {
			if (isFull(myGrid.length - 1, col)) {
				return true;
            }
        }
		return false;
	}

	/**
	 * Recursive search method to mark all connected open cells as full.
	 * To be overridden by subclasses for different search strategies.
	 */
	protected void search(int row, int col) {
		// Out of bounds check
		if (! inBounds(row,col)) return;
		
		// Skip if already full or not open
		if (isFull(row, col) || !isOpen(row, col)){
			return;
		}
		myGrid[row][col] = FULL;
		search(row - 1, col);
		search(row, col - 1);
		search(row, col + 1);
		search(row + 1, col);
	}

	public int numberOfOpenSites() {
		return myOpenCount;
	}
	
	/**
	 * Validates if coordinates are within grid boundaries.
	 */
	protected boolean inBounds(int row, int col) {
		if (row < 0 || row >= myGrid.length) return false;
		if (col < 0 || col >= myGrid[0].length) return false;
		return true;
	}
}
