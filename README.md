# Percolation Simulation Project

A comprehensive Java implementation of percolation threshold estimation using Monte Carlo simulation. This project explores different algorithmic approaches to solve the percolation problem, including depth-first search, breadth-first search, and union-find data structures.

**See [the details document](docs/details.md) for comprehensive information** on project setup, implementation details, and technical specifications for all classes and concepts outlined below.

## Project Overview

This project implements a program to estimate the value of the [percolation threshold](http://en.wikipedia.org/wiki/Percolation_thresholds) via [Monte Carlo](http://en.wikipedia.org/wiki/Monte_Carlo_method) simulation. Through this implementation, you'll gain deep understanding of:

- **Depth-first search (DFS)** algorithms
- **Breadth-first search (BFS)** algorithms  
- **Union-find data structures**
- **Computer simulations for statistical analysis**
- **Algorithmic trade-offs and performance analysis**

_**The primary goal is to explore and compare different approaches to estimate the percolation threshold in an NxN system, analyzing the trade-offs between various implementations.**_

### What is Percolation?

Percolation is a fundamental concept in statistical physics and mathematics that models the flow of fluids through porous materials. In this project, we model a percolation system using an N-by-N grid where:

- **Sites**: Each cell in the grid (sometimes called a "site")
- **Blocked**: All sites start as blocked (impassable)
- **Open**: When a site is chosen at random, it becomes open (passable)
- **Full**: Open sites connected to the top row are considered "full" (filled with fluid)
- **Percolates**: A system percolates when there's a full cell in the bottom row, creating a path from top to bottom

### Real-World Applications

Percolation models have numerous practical applications:
- **Porous materials**: Understanding water drainage through soil or oil flow through rock
- **Electrical conductivity**: Determining what fraction of materials need to be conductive for a composite system to conduct electricity
- **Network connectivity**: Modeling information spread in social networks or computer networks
- **Material science**: Analyzing composite material properties

For more on percolation theory, see the [Princeton Case Study](http://introcs.cs.princeton.edu/java/24percolation/).

![An example of a percolating vs non-percolating system](./figures/P6-percolates.png)

## Percolation Threshold

The percolation threshold is a fundamental question: **If sites are independently set to be open with probability p, what is the probability that the system percolates?**

In mathematical terms: In an N-by-N grid, would the system percolate if N² randomly chosen cells are opened?

- When p = 0: The system never percolates (all sites blocked)
- When p = 1: The system always percolates (all sites open)
- **Threshold p***: There exists a critical value p* such that:
  - For p < p*: Random grids almost never percolate
  - For p > p*: Random grids almost always percolate

The plots below show the relationship between site vacancy probability p and percolation probability for different grid sizes:

![Threshold of percolating vs non-percolating system](./figures/P6-threshold.png)

**Key Insight**: The percolation threshold in an N×N grid is approximately 0.593, regardless of grid size (for sufficiently large N).

## Project Structure

### Core Implementation Classes

You'll implement three different approaches to solve the percolation problem:

1. **`PercolationDFS`** - Extends `PercolationDefault` using depth-first search with an explicit Stack
2. **`PercolationBFS`** - Extends `PercolationDefault` using breadth-first search with a Queue  
3. **`PercolationUF`** - Implements `IPercolate` interface using union-find data structures (Challenge/Optional)

### Supporting Classes

- **`PercolationStats`** - Performs benchmarking and statistical analysis
- **`InteractivePercolationVisualizer`** - Interactive visualization tool for testing
- **`MazeDemo`** - Demonstrates DFS, BFS, and Union-Find concepts
- **`TestPercolation`** - JUnit test suite for validation

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Git for version control
- Your preferred Java IDE (VS Code, IntelliJ, Eclipse, etc.)

### Setup Instructions

1. **Clone the repository**:
   ```bash
   git clone <your-repository-url>
   cd percolation
   ```

2. **Explore the codebase**:
   - Review the `src/` directory for source code
   - Check `docs/details.md` for implementation details
   - Run `MazeDemo.java` to understand core concepts

3. **Test the visualizer**:
   - Run `InteractivePercolationVisualizer.java`
   - Click squares to see percolation in action
   - Experiment with different grid sizes

## Implementation Guide

### Part 1: PercolationDFS

Create a class that extends `PercolationDefault` and overrides the `search` method to use an explicit Stack instead of recursion.

**Key Requirements**:
- Constructor calls `super(size)` to initialize parent class
- Override `search` method to use Stack-based DFS
- Mark cells as FULL before pushing onto stack

### Part 2: PercolationBFS  

Create a class that extends `PercolationDefault` and overrides the `search` method to use breadth-first search with a Queue.

**Key Requirements**:
- Constructor calls `super(size)` to initialize parent class  
- Override `search` method to use Queue-based BFS
- Mark cells as FULL before adding to queue

### Part 3: PercolationUF (Challenge)

Implement the `IPercolate` interface using union-find data structures for optimal performance.

**Key Requirements**:
- Implement all interface methods
- Use `IUnionFind` object for connectivity tracking
- Handle VTOP and VBOTTOM virtual nodes
- Convert (row,col) coordinates to single integers

## Testing and Validation

### Testing Strategy

1. **Unit Testing**: Use `TestPercolation.java` with JUnit
2. **Visual Testing**: Test with `InteractivePercolationVisualizer`
3. **Performance Testing**: Run `PercolationStats.java` for benchmarking

### Testing Commands

```bash
# Run JUnit tests
java -cp "lib/*:src" org.junit.platform.console.ConsoleLauncher --class-path src --scan-class-path

# Run performance benchmarks
java -cp src PercolationStats

# Run interactive visualizer
java -cp src InteractivePercolationVisualizer
```

## Performance Analysis

### Benchmarking

The `PercolationStats` class performs comprehensive benchmarking across multiple grid sizes (100, 200, 400, 800, 1600, 3200) and trials.

**Expected Results**: All implementations should produce the same mean percolation threshold (~0.593) with identical standard deviations, though timing may vary based on hardware.

### Analysis Questions

When analyzing your results, consider:

1. **Grid Size Scaling**: How does doubling grid size affect runtime?
2. **Trial Scaling**: How does doubling trial count affect runtime?
3. **Performance Limits**: What's the largest grid size feasible in 24 hours?
4. **Algorithm Trade-offs**: Compare DFS vs BFS vs Union-Find approaches

## Project Goals

By completing this project, you will:

- **Master fundamental algorithms**: DFS, BFS, and Union-Find
- **Understand algorithmic complexity**: Analyze time and space requirements
- **Apply statistical methods**: Use Monte Carlo simulation for estimation
- **Practice software engineering**: Implement, test, and benchmark code
- **Develop analytical thinking**: Compare different approaches and their trade-offs

## Contributing

This is a personal learning project. Feel free to:

- Experiment with different algorithms and data structures
- Add new visualization features
- Optimize existing implementations
- Extend the project with additional analysis tools

## License

This project is for educational purposes. Feel free to use, modify, and distribute as needed.

---

**Happy coding! Explore the fascinating world of percolation theory and algorithmic complexity.**
