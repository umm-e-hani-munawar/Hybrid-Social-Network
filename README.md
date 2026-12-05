# Hybrid Social Network

![Java](https://img.shields.io/badge/Language-Java-orange)
![Data Structures](https://img.shields.io/badge/Data%20Structures-Algorithms-blue)
![Project Type](https://img.shields.io/badge/Project-Academic-purple)
![Interface](https://img.shields.io/badge/Interface-CLI-green)
![Status](https://img.shields.io/badge/Status-Completed-success)

## Project Overview

The Hybrid Social Network is a Java-based console application designed to demonstrate the practical implementation of fundamental data structures and algorithms within a simulated social networking environment.

The system integrates arrays, queues, binary search trees, and graphs to manage user relationships, process friend requests, explore friendship connections, perform Lowest Common Ancestor (LCA) queries, and calculate shortest-path distances between users.

This project was developed as a Complex Computation Problem (CCP) for the Data Structures and Algorithms course at Iqra University.

---

## Project Objectives

- Implement fundamental data structures in a practical application.
- Simulate core social networking operations.
- Manage friend requests using queue-based processing.
- Represent friendship relationships using graphs.
- Implement Binary Search Tree operations.
- Calculate shortest-path distances using Breadth-First Search.
- Demonstrate object-oriented programming principles.
- Understand computational complexity and scalability trade-offs.

---

## Key Features

| Feature | Description |
|---|---|
| User Management | Initializes and manages users through unique numerical IDs. |
| Friend Requests | Allows users to send friendship requests. |
| Request Management | Stores and retrieves pending requests using an array-based queue. |
| Friendship Management | Establishes reciprocal friendship connections between users. |
| Duplicate Prevention | Prevents duplicate entries in individual friendship lists. |
| Suggestion Tree | Displays registered friendship participants through Binary Search Tree traversal. |
| Lowest Common Ancestor | Performs LCA queries on the Binary Search Tree. |
| Shortest Path | Calculates minimum friendship distance using BFS. |
| Graph Representation | Models friendship relationships using an undirected adjacency matrix. |
| Interactive Interface | Provides a menu-driven command-line interface. |

---

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Standard Library | Input handling and utility operations |
| Object-Oriented Programming | Modular system architecture |
| Arrays | User and friendship storage |
| Queues | Friend request management |
| Binary Search Trees | Ordered user storage and LCA queries |
| Graphs | Friendship network representation |
| Breadth-First Search | Shortest-path distance calculation |
| Command-Line Interface | User interaction |

---

## System Architecture

The application follows a modular, object-oriented architecture in which specialized classes handle individual system responsibilities.

```mermaid
flowchart TD
    A[Command-Line Interface] --> B[HybridSocialNetwork Controller]
    B --> C[User Management]
    B --> D[Friend Request Queue]
    B --> E[Binary Search Tree]
    B --> F[Friendship Graph]
    D --> G[Friend Request Acceptance]
    G --> C
    G --> E
    G --> F
    E --> H[Level-Order Traversal]
    E --> I[Lowest Common Ancestor]
    F --> J[BFS Shortest Path]
```

---

## Data Structures and Algorithms

### 1. Arrays

Fixed-size arrays are used to store users, friendship records, pending requests, and traversal information.

### 2. Queue

An array-based queue manages pending friend requests. Requests are retrieved according to their intended recipient and insertion order.

### 3. Binary Search Tree (BST)

A Binary Search Tree stores user IDs involved in accepted friendships and supports:

- Node insertion
- Duplicate node prevention
- Level-order traversal
- Lowest Common Ancestor queries

### 4. Graph

An undirected graph represents friendship relationships through an adjacency matrix.

Each user represents a vertex, while each accepted friendship represents an undirected edge between two vertices.

### 5. Breadth-First Search (BFS)

Breadth-First Search traverses the friendship graph to determine the minimum number of connections required to reach one user from another.

### 6. Lowest Common Ancestor (LCA)

The LCA algorithm uses the ordering properties of a Binary Search Tree to identify the lowest shared ancestor of two user IDs, assuming both IDs exist in the tree.

---

## Core Classes

| Class | Responsibility |
|---|---|
| `User` | Stores user IDs and friendship records. |
| `FriendRequest` | Represents sender and recipient information. |
| `RequestQueue` | Manages pending friendship requests. |
| `SuggestionTree` | Implements BST insertion, traversal, and LCA operations. |
| `Graph` | Manages friendship edges and shortest-path calculations. |
| `HybridSocialNetwork` | Controls application operations and user interaction. |

---

## Project Structure

```text
hybrid-social-network/
│
├── exam/
│   └── HybridSocialNetwork.java
│
└── README.md
```

---

## Getting Started

### Prerequisites

Before running the application, ensure the following software is installed:

- Java Development Kit (JDK)
- Git (optional)
- A terminal or command prompt
- A Java-compatible IDE, such as IntelliJ IDEA, Eclipse, or Visual Studio Code (optional)

### Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/hybrid-social-network.git
```

### Navigate to the Project Directory

```bash
cd hybrid-social-network
```

### Compile the Application

```bash
javac exam/HybridSocialNetwork.java
```

### Run the Application

```bash
java exam.HybridSocialNetwork
```

No external libraries or additional dependencies are required.

---

## Application Menu

After launching the application, users can interact with the following menu:

```text
1 SEND_REQUEST
2 ACCEPT_REQUEST
3 SUGGEST_TREE
4 LCA
5 SHORTEST_PATH
0 EXIT
```

| Option | Operation |
|---|---|
| 1 | Send a friend request |
| 2 | Accept a pending friend request |
| 3 | Display the suggestion tree |
| 4 | Perform a Lowest Common Ancestor query |
| 5 | Calculate shortest-path distance |
| 0 | Exit the application |

---

## Example Usage

The following illustrates a typical interaction with the application.

```text
Enter number of users (0...99): 10

Select: 1
Sender ID: 2
Receiver ID: 5
Request from 2 to 5 sent.

Select: 2
Your user ID: 5
Pending requests from: 2
Accept earliest request? (yes/no): yes
User 5 accepted friend request from 2.

Select: 5
Start ID: 2
End ID: 5
Shortest path from 2 to 5 is 1
```

This demonstrates the process of sending a friend request, accepting the request, establishing a friendship, and calculating the shortest-path distance between connected users.

---

## Computational Complexity

| Operation | Time Complexity |
|---|---|
| User lookup by ID | O(1) |
| Friend lookup | O(F) |
| Friend request enqueue | O(1) |
| Friend request retrieval | O(Q) |
| BST insertion | O(H) |
| Lowest Common Ancestor | O(H) |
| BST level-order traversal | O(T) |
| Graph edge insertion | O(1) |
| Graph node edge removal | O(V) |
| BFS using an adjacency matrix | O(V²) |

Where:

- F represents the number of friends.
- Q represents the scanned request queue length.
- H represents the height of the Binary Search Tree.
- T represents the number of tree nodes.
- V represents the graph's vertex capacity.

The Binary Search Tree is not self-balancing; therefore, its height depends on the order of node insertion.

---

## Current Limitations

- Fixed-size data structures.
- User IDs are restricted to the range of 0–99.
- Individual friendship lists support up to 10 entries.
- Friend request storage has a fixed capacity of 1,000 entries.
- Request queue slots are not automatically reused.
- No persistent database integration.
- No graphical user interface.
- No authentication or authorization mechanism.
- Limited input validation and exception handling.
- Friendship lists and graph edges may become inconsistent when friendship capacity is reached.
- BST traversal is a structural demonstration rather than a personalized recommendation engine.
- Additional validation is required for LCA queries and same-user shortest-path calculations.

The application is intended as an academic demonstration rather than a production-ready social networking platform.

---

## Future Enhancements

- Implement dynamic data structures.
- Introduce database integration for persistent storage.
- Develop a graphical user interface.
- Implement user authentication and authorization.
- Introduce mutual-friend recommendation algorithms.
- Implement graph-based community detection.
- Develop RESTful APIs.
- Improve input validation and exception handling.
- Introduce automated unit testing.
- Optimize memory utilization and computational performance.

---

## Learning Outcomes

The development of this project demonstrates practical understanding of:

- Java programming
- Object-Oriented Programming
- Data Structures and Algorithms
- Graph Theory
- Binary Search Trees
- Queue Management
- Breadth-First Search
- Algorithmic Complexity Analysis
- Modular Software Architecture
- Problem-Solving and Logical Thinking

---

## Academic Information

| Field | Details |
|---|---|
| University | Iqra University |
| Degree Program | Bachelor of Science in Computer Science |
| Course | Data Structures and Algorithms |
| Project Category | Complex Computation Problem (CCP) |
| Project Type | Academic Software Development |
| Programming Language | Java |

---

## Contributors

- Ali Shehzan Punjwani
- Romesa

---

## References

- Michael T. Goodrich, Roberto Tamassia, and Michael H. Goldwasser — Data Structures and Algorithms in Java, 6th Edition.
- Robert Sedgewick and Kevin Wayne — Algorithms, 4th Edition.
- [Official Java Documentation](https://docs.oracle.com/en/java/)

---

## Acknowledgements

This project was developed as part of the Data Structures and Algorithms coursework at Iqra University to explore the practical integration of fundamental data structures and computational algorithms within a unified software application.

---

<p align="center">
  Developed as an academic exploration of software engineering,
  data structures, and computational problem-solving.
</p>
