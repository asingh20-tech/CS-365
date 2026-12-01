# Wikipedia Intelligence Engine

A Java-based Wikipedia analysis and recommendation engine that combines natural language processing techniques, custom data structures, persistent storage, clustering, and graph algorithms to analyze relationships between Wikipedia articles.

Developed as part of **CSC 365 — Data Structures and Algorithms**, this project evolved through three assignments, progressing from text-based similarity analysis to weighted graph construction and intelligent pathfinding.

## Project Overview

The Wikipedia Intelligence Engine collects Wikipedia articles, analyzes their textual content, identifies similar articles, organizes them into clusters, and discovers shortest weighted paths between articles by following actual Wikipedia hyperlinks.

The project emphasizes implementing fundamental data structures and algorithms rather than relying entirely on external libraries.

## Features

### Assignment 1 — Text Analysis and Similarity

- Wikipedia article extraction using Jsoup.
- Custom hash table implementation.
- Word frequency analysis.
- Document frequency calculation.
- TF-IDF weighting.
- Cosine similarity between articles.
- Similar article recommendations.
- Interactive Java Swing interface.

### Assignment 2 — Persistent Storage and Clustering

- Persistent storage using Java object serialization.
- Clustering Wikipedia articles based on textual similarity.
- Medoid-based cluster representation.
- Support for multiple cluster configurations.
- Identification of an article's associated cluster.
- Recommendations of the most similar articles.
- Retrieval of previously stored data without downloading articles again.

### Assignment 3 — Graph Analysis and Shortest Pathfinding

- Multi-source breadth-first search (BFS) for article collection.
- Collection of over 400 Wikipedia articles.
- URL normalization, canonical URL extraction, and redirect handling.
- Duplicate article and edge prevention.
- Directed weighted graph construction.
- Adjacency-list graph representation.
- Similarity-based edge weights.
- Graph connectivity analysis using Union-Find.
- Union by size and path compression.
- Dijkstra's shortest path algorithm.
- Priority queue with immutable distance entries.
- Shortest path reconstruction using parent pointers.
- Identification of links taken and alternative links not taken.
- Persistent storage of the complete weighted graph.
- Interactive shortest-path finder using Java Swing.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Jsoup | Wikipedia article extraction and HTML parsing |
| Java Swing | Graphical user interface |
| Java Serialization | Persistent object storage |
| HashMap | Efficient graph node and URL lookups |
| HashSet | Duplicate prevention and membership checking |
| ArrayDeque | Breadth-first traversal |
| PriorityQueue | Weighted shortest-path calculation |
| ArrayList | Article storage, adjacency lists, and path reconstruction |

## Algorithms and Data Structures

| Algorithm / Data Structure | Application |
|---|---|
| Custom Hash Table | Word frequency storage and retrieval |
| TF-IDF | Word importance calculation |
| Cosine Similarity | Article similarity measurement |
| Medoid-Based Clustering | Grouping related articles |
| Breadth-First Search | Discovering Wikipedia articles |
| Weighted Directed Graph | Representing article relationships |
| Adjacency List | Efficient graph representation |
| Union-Find | Connected component detection |
| Union by Size | Efficient merging of disjoint sets |
| Path Compression | Optimizing representative lookups |
| Dijkstra's Algorithm | Minimum-cost pathfinding |
| Java PriorityQueue | Processing nodes by cumulative distance |

## System Architecture

```text
Wikipedia Root URLs
        |
        v
Article Collection (BFS + Jsoup)
        |
        v
Text Processing and Custom Hash Tables
        |
        v
Document Frequency Calculation
        |
        v
TF-IDF and Cosine Similarity
        |
        +----------------------------+
        |                            |
        v                            v
Article Recommendations       Article Clustering
                                     |
                                     v
                              Persistent Storage

        Weighted Graph Construction
                    |
                    v
             Graph Serialization
                    |
                    v
           Graph Deserialization
                    |
                    v
         Union-Find Connectivity
                    |
                    v
           Dijkstra's Algorithm
                    |
                    v
           Path Reconstruction
                    |
                    v
       Links Taken / Links Not Taken
```

## Similarity Calculation

The engine uses TF-IDF to determine the importance of words within Wikipedia articles.

```text
IDF(word) = ln(Total Documents / Document Frequency)

TF-IDF(word) = Term Frequency × IDF(word)
```

Cosine similarity measures the similarity between two article vectors.

```text
Cosine Similarity(A, B) = (A · B) / (||A|| × ||B||)
```

For weighted graph construction, cosine similarity is converted into a distance metric:

```text
Edge Weight = 1 - Cosine Similarity
```

More similar articles receive lower edge weights, allowing Dijkstra's algorithm to discover paths that minimize cumulative textual dissimilarity while following actual Wikipedia hyperlinks.

## Graph Construction

Each Wikipedia article is represented as a node, and each valid hyperlink between collected articles is represented as a directed weighted edge.

Graph construction is performed in two passes:

1. Create all graph nodes and store them in a HashMap indexed by URL.
2. Resolve outgoing hyperlinks and construct weighted edges between existing nodes.

The graph excludes self-loops, duplicate edges, and links to articles outside the collected dataset.

## Dataset Statistics

The following statistics were obtained from a successful Assignment 3 collection and graph construction.

| Metric | Value |
|---|---:|
| Starting Wikipedia articles | 4 |
| Collected articles | 420 |
| Graph nodes | 420 |
| Directed weighted edges | 3,598 |
| Distinct vocabulary | 167,133 |
| URL mappings | 440 |
| Weakly connected components | 1 |

### Starting Wikipedia Articles

- Computer security
- Cloud computing
- Astronomy
- Universe

## Example Shortest Path

**Source:** Cloud computing

**Destination:** Astronomy

```text
Cloud computing
       |
       | 0.982617
       v
      NASA
       |
       | 0.944001
       v
    Universe
       |
       | 0.665730
       v
    Astronomy
```

| Metric | Result |
|---|---:|
| Total weighted distance | 2.592348 |
| Articles in path | 4 |
| Edges traversed | 3 |

The application also displays the outgoing links that were not selected at each step of the shortest path.

## Project Organization

```text
Wikipedia-Intelligence-Engine/
│
├── Assignment 1
│   ├── Custom Hash Tables
│   ├── TF-IDF
│   └── Similarity Recommendations
│
├── Assignment 2
│   ├── Persistent Storage
│   ├── Clustering
│   └── Cluster-Based Recommendations
│
└── Assignment 3
    ├── HT.java
    ├── WikiPedia.java
    ├── Loader.java
    ├── Node.java
    ├── Edge.java
    ├── Graph.java
    ├── Storage.java
    └── Main.java
```

### Core Classes

| Class | Responsibility |
|---|---|
| `HT` | Custom hash table, word frequencies, TF-IDF, and cosine similarity |
| `WikiPedia` | Article content, title, URL, and outgoing links |
| `Loader` | Article collection, preprocessing, and graph construction |
| `Node` | Graph vertex and algorithm-specific state |
| `Edge` | Directed connection with a similarity-based weight |
| `Graph` | Graph construction, connectivity analysis, and shortest pathfinding |
| `Storage` | Serialization and deserialization |
| `Main` | Application execution and graphical interface |

## Persistent Storage

The application stores processed data locally using Java serialization.

```text
data/assignment3/
├── pages.ser
├── documentFrequency.ser
├── redirectUrl.ser
└── graph.ser
```

This separates expensive data collection and graph construction from application execution.

Once the graph has been constructed and saved, shortest-path searches can be performed without downloading Wikipedia articles or recalculating edge weights.

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Jsoup library
- Java-compatible IDE such as IntelliJ IDEA, Eclipse, or NetBeans
- Internet connection for initial article collection

### Running the Application

1. Clone or download the repository.
2. Open the project in a Java-compatible IDE.
3. Configure the Jsoup dependency.
4. Ensure the required data directories and root URL file are available.
5. Run `Loader.java` to collect articles, process their content, construct the graph, and serialize the results.
6. Run `Main.java` to launch the application.
7. Select source and destination articles.
8. Find the shortest weighted path and explore alternative links.

If the serialized data files already exist and are compatible with the current classes, the Loader does not need to be executed again.

## Design Decisions

- **BFS over DFS:** Allows breadth-first exploration from multiple starting articles.
- **HashSet for duplicate prevention:** Provides efficient membership checking during article collection and graph construction.
- **Adjacency lists over adjacency matrices:** Provides a space-efficient representation of a relatively sparse graph.
- **Java serialization:** Avoids repeated network requests and expensive similarity calculations.
- **Union-Find:** Efficiently determines weakly connected components.
- **Dijkstra over BFS for pathfinding:** Minimizes cumulative edge weights rather than simply minimizing the number of hyperlinks.
- **Immutable priority queue entries:** Avoids heap-ordering problems when tentative distances change.
- **Parent pointers:** Enables efficient reconstruction of the shortest path.

## Limitations

- Shortest-path searches are limited to articles in the collected dataset.
- Textual similarity does not necessarily imply factual or semantic equivalence.
- Wikipedia content and hyperlinks may change over time.
- A single weakly connected component does not guarantee a directed path between every pair of articles.
- The initial collection process depends on network availability and Wikipedia access limits.

## Future Improvements

- Interactive graph visualization.
- Larger Wikipedia datasets.
- Parallel article collection with appropriate request throttling.
- Precomputed TF-IDF vectors for improved performance.
- Strongly connected component analysis.
- Additional similarity and distance metrics.
- Automated algorithm correctness and performance testing.
- Web-based user interface.

## Learning Outcomes

This project demonstrates practical experience with:

- Object-oriented programming
- Custom data structure implementation
- Algorithm design and analysis
- Information retrieval
- Text processing
- Similarity measurement
- Unsupervised clustering
- Graph theory
- Persistent storage
- Web scraping
- Java application development

## Acknowledgments

Developed as part of the CSC 365 coursework at SUNY Oswego.

The project incorporates concepts from course lectures on data structures, secondary storage, graph traversal, connectivity, weighted graphs, and shortest-path algorithms.

Wikipedia serves as the primary source of article content and hyperlink relationships.

## Author

Developed as an academic project exploring the practical applications of data structures and algorithms in information retrieval and graph-based recommendation systems.
