import java.util.*;

/**
 * Union-Find based implementation of percolation simulation.
 * Uses disjoint-set data structure for efficient connectivity tracking.
 */
public class PercolationUF implements IPercolate{

    private IUnionFind myFinder;      // Union-find data structure
    private boolean [][] myGrid;      // Grid representation
    private final int VTOP;           // Virtual top node identifier
    private final int VBOTTOM;        // Virtual bottom node identifier
    private int myOpenCount;          // Count of open cells

    /**
     * Initializes percolation system with union-find structure.
     * Creates virtual top and bottom nodes for connectivity tracking.
     */
    public PercolationUF(IUnionFind finder, int size)
    {
        finder.initialize(size*size+2);
        myFinder = finder;
        myGrid = new boolean[size][size];
        VTOP = size*size;
        VBOTTOM = size*size+1;
        myOpenCount = 0;
    }

    /**
     * Validates if coordinates are within grid boundaries.
     */
    protected boolean inBounds (int row, int col)
    {
        if(row < 0 || row >= myGrid.length || col < 0 || col >= myGrid.length) return false;
        return true;
    }

    /**
     * Converts 2D grid coordinates to 1D union-find index.
     */
    protected int mapToInt(int row, int col){
        return row*myGrid.length + col;
    }

    @Override
    public void open(int row, int col) {
        int self = mapToInt(row, col);
        if(inBounds(row, col) != true) throw new IndexOutOfBoundsException("index out of bounds");
        if(myGrid[row][col] == false){
            myGrid[row][col] = true;
            myOpenCount++;
            
            // Connect to virtual top if in top row
            if(row == 0){
                myFinder.union(self, VTOP);
            }else if(row == myGrid.length-1) myFinder.union(VBOTTOM, mapToInt(row-1, col));

            // Connect to open neighbors in all four directions
            if(inBounds(row-1, col) && myGrid[row-1][col]){
                myFinder.union(self, mapToInt(row-1, col));
            }
            if(inBounds(row+1, col) && myGrid[row+1][col]){
                myFinder.union(self, mapToInt(row+1, col));
            }
            if(inBounds(row, col-1) && myGrid[row][col-1]) myFinder.union(self, mapToInt(row, col-1));
            if(inBounds(row, col+1) && myGrid[row][col+1]) myFinder.union(self, mapToInt(row, col+1));
        }
    }

    @Override
    public boolean isOpen(int row, int col) {
        if(inBounds(row, col) != true) throw new IndexOutOfBoundsException("index out of bounds");
        return myGrid[row][col];
    }

    @Override
    public boolean isFull(int row, int col) {
        if(inBounds(row, col) != true) throw new IndexOutOfBoundsException("index out of bounds");
        return myFinder.connected(VTOP, mapToInt(row, col));
    }

    @Override
    public boolean percolates() {
        return myFinder.connected(VTOP, VBOTTOM);
    }

    @Override
    public int numberOfOpenSites() {
        return myOpenCount;
    }
}
