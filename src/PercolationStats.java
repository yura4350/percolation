import java.util.*;

/**
 * Statistical analysis of percolation simulations.
 * Computes confidence intervals, mean, standard deviation, and timing data
 * for multiple independent experiments on N-by-N grids.
 */

public class PercolationStats {
	public static int RANDOM_SEED = 1234;
	public static Random ourRandom = new Random(RANDOM_SEED);
	
	/**
	 * Factory method to create percolation implementations for testing.
	 * Configure to test different algorithms: DFS, BFS, or Union-Find.
	 */
	 private IPercolate getPercolator(int size) {
		 //return new PercolationDefault(size);
		 //return new PercolationBFS(size);
         //return new PercolationDFS(size); 
		 IUnionFind uf = new QuickUWPC();
         return new PercolationUF(uf,size);
	 }
	 
	 /**
	  * Generates a randomized list of all grid coordinates.
	  * Used to simulate random site opening during percolation.
	  */
	 private ArrayList<int[]> getRandomSites(int size){
         ArrayList<int[]> list = new ArrayList<>();
         for(int row=0; row < size; row++) {
                 for(int col=0; col < size; col++) {
                         int[] cell = new int[2];
                         cell[0] = row;
                         cell[1] = col;
                         list.add(cell);
                 }
         }
         Collections.shuffle(list,ourRandom);
         return list;
	 }

	 /**
	  * Performs T independent percolation experiments on N-by-N grid.
	  * Returns array containing [mean, standard deviation, total time].
	  */
	 public double[] simulate(int size, int trials) {
		 double[] steps = new double[trials];
		 double start = System.nanoTime();
		 for(int k=0; k < trials; k++) {			 
			 IPercolate perc = getPercolator(size);
			 ArrayList<int[]> list = getRandomSites(size);
			 int index = 0;
			 while (! perc.percolates()) {
				 int[] cr = list.get(index);
				 perc.open(cr[0],cr[1]);
				 index += 1;
			 }
             steps[k] = index*1.0/(size*size);
		 } 
		 double end = System.nanoTime();
		 double mean = StdStats.mean(steps);
		 double sdev = StdStats.stddev(steps);
		 return new double[] {mean,sdev,(end-start)/1e9};
	 }
	
	/**
	 * Main method for benchmarking percolation algorithms.
	 * Tests grid sizes from 100 to 3200 with specified number of trials.
	 */
	public static void main(String[] args) {
		PercolationStats ps = new PercolationStats();
		int trials = 10;
		int first = 100;
		int last = 3200;
		System.out.printf("simulation data for %d trials\n",trials);
		System.out.println("grid\tmean\tstddev\ttotal time");
		for(int size = first; size <= last; size *= 2) {
			double[] data = ps.simulate(size, trials);
			System.out.printf("%d\t%1.3f\t%1.3f\t%1.3f\n",size,data[0],data[1],data[2]);
		}
	}
}
