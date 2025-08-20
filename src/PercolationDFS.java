import java.util.*;

/**
 * Depth-first search implementation of percolation simulation.
 * Uses an explicit Stack for iterative traversal instead of recursion.
 */
public class PercolationDFS extends PercolationDefault{

    public PercolationDFS(int size){
        super(size);
    }

    /**
     * Performs depth-first search to mark connected open cells as full.
     * Uses iterative approach with Stack to avoid recursion.
     */
    protected void search(int row, int col){
        if (!inBounds(row,col)) return;
		
        // Skip if cell is already full or not open
        if (isFull(row, col) || !isOpen(row, col)){
            return;
        }

        // Direction vectors for 4-connectivity (up, down, left, right)
        int[] rowDelta = {-1,1,0,0};
        int[] colDelta = {0,0,-1,1};

        Stack<int[]> stack = new Stack<>();
        myGrid[row][col] = FULL;  // Mark starting cell as full

        stack.push(new int[]{row,col});
        while (stack.size() != 0){
            int[] coords = stack.pop();
            for(int k=0; k < rowDelta.length; k++){
                row = coords[0] + rowDelta[k];
                col = coords[1] + colDelta[k];
                if (inBounds(row,col) && !isFull(row, col) && isOpen(row, col)){
                    stack.push(new int[]{row,col});
                    myGrid[row][col] = FULL;
                }
            }
        }
    }
}
