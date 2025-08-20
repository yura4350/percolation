# Technical Implementation Details

This document provides comprehensive technical details for implementing the percolation simulation project, including class specifications, implementation guidelines, and testing procedures.

## Project Setup and Development Environment

### Prerequisites

Before starting this project, ensure you have the following software installed:

- **Java Development Kit (JDK)**: Version 8 or higher
- **Git**: For version control and collaboration
- **IDE**: Your preferred Java development environment (VS Code, IntelliJ, Eclipse, etc.)

### Development Workflow

This project uses Git for version control. Here's the recommended workflow:

1. **Clone the repository** to your local machine
2. **Create a feature branch** for major changes
3. **Commit frequently** with descriptive commit messages
4. **Push regularly** to keep your remote repository updated
5. **Test thoroughly** before merging changes

### Collaborative Development

If working with a partner or team:

1. **Fork the repository** and add collaborators
2. **Set up shared access** with appropriate permissions
3. **Establish workflow rules** (who works on what, when to merge)
4. **Use pull requests** for code review and integration
5. **Communicate regularly** about progress and challenges

**Important**: Always pull the latest changes before starting work, and commit/push when finished to avoid conflicts.

## Core Implementation Classes

### PercolationDFS

This class extends `PercolationDefault` and implements depth-first search using an explicit Stack instead of recursion.

#### Class Structure
```java
public class PercolationDFS extends PercolationDefault {
    // Constructor and overridden methods
}
```

#### Implementation Requirements

1. **Constructor**: 
   - Parameter: `int size`
   - Implementation: Call `super(size)` to initialize parent class

2. **Override `search` method**:
   - Use a `Stack<int[]>` for iterative DFS
   - Mark cells as FULL before pushing onto stack
   - Handle early termination for already-full or blocked cells

#### Key Implementation Notes

- **Stack Management**: Use `Stack<int[]>` where each array contains `[row, col]` coordinates
- **State Invariant**: Every cell on the stack should be marked as FULL
- **Early Return**: Return immediately if the cell is already FULL or blocked
- **Neighbor Processing**: Check all four neighbors (up, down, left, right) for open cells

#### Example Stack Usage
```java
Stack<int[]> stack = new Stack<>();
stack.push(new int[]{row, col});
while (!stack.isEmpty()) {
    int[] current = stack.pop();
    // Process current cell and add neighbors
}
```

### PercolationBFS

This class extends `PercolationDefault` and implements breadth-first search using a Queue.

#### Class Structure
```java
public class PercolationBFS extends PercolationDefault {
    // Constructor and overridden methods
}
```

#### Implementation Requirements

1. **Constructor**: 
   - Parameter: `int size`
   - Implementation: Call `super(size)` to initialize parent class

2. **Override `search` method**:
   - Use a `Queue<int[]>` for BFS traversal
   - Mark cells as FULL before adding to queue
   - Handle early termination for already-full or blocked cells

#### Key Implementation Notes

- **Queue Management**: Use `Queue<int[]>` or `LinkedList<int[]>` for BFS
- **State Invariant**: Every cell in the queue should be marked as FULL
- **Level-by-Level Processing**: BFS processes all neighbors at the same distance before moving deeper
- **Memory Considerations**: BFS may use more memory than DFS for wide, shallow trees

#### Example Queue Usage
```java
Queue<int[]> queue = new LinkedList<>();
queue.offer(new int[]{row, col});
while (!queue.isEmpty()) {
    int[] current = queue.poll();
    // Process current cell and add neighbors
}
```

### PercolationUF (Challenge Implementation)

This class implements the `IPercolate` interface using union-find data structures for optimal performance.

#### Class Structure
```java
public class PercolationUF implements IPercolate {
    // Instance variables and interface methods
}
```

#### Instance Variables

1. **`myGrid`**: `boolean[][]` - 2D array representing open/blocked cells
2. **`myOpenCount`**: `int` - Count of open cells
3. **`myFinder`**: `IUnionFind` - Union-find object for connectivity tracking
4. **`VTOP`**: `final int` - Virtual top node identifier
5. **`VBOTTOM`**: `final int` - Virtual bottom node identifier

#### Constructor Implementation

```java
public PercolationUF(IUnionFind finder, int size) {
    myGrid = new boolean[size][size];
    myOpenCount = 0;
    myFinder = finder;
    myFinder.initialize(size * size + 2);
    VTOP = size * size;
    VBOTTOM = size * size + 1;
}
```

#### Method Implementations

1. **`isOpen(int row, int col)`**:
   - Check bounds and return `myGrid[row][col]`

2. **`isFull(int row, int col)`**:
   - Check bounds and return connection to VTOP

3. **`percolates()`**:
   - Return whether VTOP is connected to VBOTTOM

4. **`numberOfOpenSites()`**:
   - Return `myOpenCount`

5. **`open(int row, int col)`**:
   - Mark cell as open
   - Connect to open neighbors
   - Connect to VTOP if in top row
   - Connect to VBOTTOM if in bottom row

#### Coordinate Conversion

Convert (row, col) pairs to single integers:
```java
private int to1D(int row, int col) {
    return row * myGrid.length + col;
}
```

#### Neighbor Connectivity

When opening a cell, connect it to all open neighbors:
```java
// Check all four directions
int[] dr = {-1, 1, 0, 0}; // row deltas
int[] dc = {0, 0, -1, 1}; // col deltas

for (int i = 0; i < 4; i++) {
    int nr = row + dr[i];
    int nc = col + dc[i];
    if (inBounds(nr, nc) && isOpen(nr, nc)) {
        myFinder.union(to1D(row, col), to1D(nr, nc));
    }
}
```

## Testing and Validation

### Testing Strategy

Implement a comprehensive testing approach using multiple validation methods:

1. **Unit Testing**: JUnit tests for individual methods and classes
2. **Integration Testing**: End-to-end functionality testing
3. **Visual Testing**: Interactive visualization for manual verification
4. **Performance Testing**: Benchmarking across different grid sizes

### JUnit Testing

Use the provided `TestPercolation` class as a foundation:

1. **Modify `getPercolator()` method** to test different implementations
2. **Add edge case tests** for boundary conditions
3. **Test error handling** for invalid inputs
4. **Verify percolation logic** with known test cases

#### Test Configuration
```java
private IPercolate getPercolator() {
    // Change this line to test different implementations
    return new PercolationDFS(10);
    // return new PercolationBFS(10);
    // return new PercolationUF(new QuickUWPC(), 10);
}
```

### Interactive Testing

Use `InteractivePercolationVisualizer` for manual testing:

1. **Test basic functionality** by clicking squares
2. **Verify percolation detection** with known patterns
3. **Test edge cases** like single-row grids
4. **Validate visual feedback** for different cell states

#### Visualizer Configuration
```java
// In main method, change the percolator type
IPercolate perc = new PercolationDFS(20);
// IPercolate perc = new PercolationBFS(20);
// IPercolate perc = new PercolationUF(new QuickUWPC(), 20);
```

### Performance Benchmarking

Use `PercolationStats` for comprehensive performance analysis:

1. **Grid Size Scaling**: Test with sizes 100, 200, 400, 800, 1600, 3200
2. **Trial Counts**: Run with 10, 20, 50, 100 trials
3. **Algorithm Comparison**: Compare DFS, BFS, and Union-Find approaches
4. **Memory Analysis**: Monitor stack overflow and memory usage

#### Expected Results

All implementations should produce identical statistical results:
- **Mean percolation threshold**: ~0.593
- **Standard deviation**: Consistent across implementations
- **Timing**: May vary based on algorithm efficiency and hardware

## Common Implementation Issues

### Stack Overflow Prevention

- **DFS Implementation**: Use explicit stack instead of recursion
- **Memory Management**: Monitor stack size for large grids
- **Early Termination**: Return immediately for invalid states

### Performance Optimization

- **Efficient Data Structures**: Choose appropriate collections (Stack vs Queue)
- **Memory Allocation**: Minimize object creation in loops
- **Algorithm Selection**: Consider trade-offs between DFS, BFS, and Union-Find

### Debugging Tips

1. **Use Print Statements**: Add logging for key operations
2. **Visual Verification**: Use the interactive visualizer
3. **Step-by-Step Testing**: Test with small, known grids
4. **Boundary Testing**: Verify edge cases and boundary conditions

## Advanced Topics

### Algorithm Complexity Analysis

- **Time Complexity**: Analyze scaling with grid size
- **Space Complexity**: Consider memory usage patterns
- **Trade-offs**: Compare different approaches

### Extensions and Improvements

- **Custom Grid Shapes**: Implement non-rectangular grids
- **Weighted Percolation**: Add probability weights to sites
- **3D Extension**: Generalize to three-dimensional grids
- **Parallel Processing**: Implement multi-threaded algorithms

## Resources and References

- **Princeton Case Study**: [Percolation Theory](http://introcs.cs.princeton.edu/java/24percolation/)
- **Algorithm Visualization**: Use MazeDemo for understanding search algorithms
- **Union-Find Documentation**: Review IUnionFind interface and implementations
- **JUnit Testing**: [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)

---

This implementation guide provides the technical foundation for building a robust percolation simulation system. Focus on understanding the algorithms, implementing clean code, and thorough testing to ensure reliable results.



