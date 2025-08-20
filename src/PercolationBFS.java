import java.util.*;

/**
 * Breadth-first search implementation of percolation simulation.
 * Uses a Queue for level-by-level traversal of connected cells.
 */
public class PercolationBFS extends PercolationDefault{

    public PercolationBFS(int size){
        super(size);
    }

    /**
     * Performs breadth-first search to mark connected open cells as full.
     * Uses Queue for level-by-level exploration of connected components.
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

        Queue<int[]> queue = new LinkedList<>();
        myGrid[row][col] = FULL;  // Mark starting cell as full

        queue.add(new int[]{row,col});
        while (queue.size() != 0){
            int[] coords = queue.poll();
            for(int k=0; k < rowDelta.length; k++){
                row = coords[0] + rowDelta[k];
                col = coords[1] + colDelta[k];
                if (inBounds(row,col) && !isFull(row, col) && isOpen(row, col)){
                    queue.add(new int[]{row,col});
                    myGrid[row][col] = FULL;
                }
            }
        }
    }
}
