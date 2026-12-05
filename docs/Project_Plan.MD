## Team Structure and Role Assignments
- **Implementation Lead/s:** Ben
- **Verification Lead:** Alain
- **Communication Lead:** Gustavo

#Part 1 Game
|Task|Owner|Evidence|
|-|-|-|
|Define the 40 Monopoly squares in order (index 0–39 or 1–40; be consistent)|Alain|[Commit 2db4cce](https://github.com/itsLaoMao/CS2430_Project4/commit/2db4cce6cc78fb79817f04f17bbc612a4151f0f2)|
|Track the total number of moves made|Alain|[Commit f1dc287](https://github.com/itsLaoMao/CS2430_Project4/commit/f1dc2870a392491f929c2c9eeb018efad5903011)|
|Store the name/type of each square (GO, Property, Chance, Community Chest, Jail, Go to Jail, Railroad, Utility, etc.)|Alain|[Commit 2db4cce](https://github.com/itsLaoMao/CS2430_Project4/commit/2db4cce6cc78fb79817f04f17bbc612a4151f0f2)|
|Track how many times the simulation lands on each square.|Alain|[Commit f1dc287](https://github.com/itsLaoMao/CS2430_Project4/commit/f1dc2870a392491f929c2c9eeb018efad5903011)|
|Represent Chance and Community Chest decks as shuffled collections with a discard pile and reshuffle when empty.|Alain|[Commit ecf87d0](https://github.com/itsLaoMao/CS2430_Project4/commit/ecf87d085cb4aa9032ce8cfa652eee444cf8cb6d)|



#Part 2 Turn Engine and Movement Rules
Implement a function/method that simulates one complete player turn under classic rules (without money). This must include:
|Task|Owner|Evidence|
|-|-|-|
|Rolling two dice and moving forward that many spaces|-|-|
|Tracking consecutive doubles; on the third consecutive double in a single turn, send the player to Jail.|-|-|
|Resolving Chance/Community Chest cards, including cards that move the player to specific squares or to Jail.|-|-|
|Resolving the “Go to Jail” square.|-|-|
|Incrementing the landing counter for the square you end on (after all movement effects are resolved).|-|-|
|-|-|-|

#Part 3 Two Jail-Exit Strategies
|Task|Owner|Evidence|
|-|-|-|
|Strategy A (Immediate Exit): If you have a Get Out of Jail Free card, use it immediately. Otherwise, assume you paid the $50 and leave Jail immediately on your next turn.|Benjamin|[Commit 0e8b3c9](https://github.com/itsLaoMao/CS2430_Project4/commit/0e8b3c91d769d02ed452d8e68e4d07317525b1f9)|
|Strategy B (Try for Doubles): If you have a Get Out of Jail Free card, use it immediately. Otherwise, attempt to roll doubles for up to 3 turns; if unsuccessful after 3 attempts, assume you paid the $50 and leave Jail on the 4th turn.|Benjamin|[Commit 0e8b3c9](https://github.com/itsLaoMao/CS2430_Project4/commit/0e8b3c91d769d02ed452d8e68e4d07317525b1f9)|
|-|-|-|

#Part 4 Batch Simulation and Data Collection
|Task|Owner|Evidence|
|-|-|-|
|Simulation Driver|Gustavo|[In Progress](https://github.com/itsLaoMao/CS2430_Project4/commit/f99316b426849e81cca77dc3bb678e891aa1b41f)|
|Data Structure to store simulation runs|-|-|
|-|-|-|

#Part 5 Comparative Output / Run Summary
|Task|Owner|Evidence|
|Display simulation information|-|-|
|-|-|-|

Extra Credit?

---

## Milestone Checklist

- [x] **Task 1: Repository Setup & Workflow**
  - **Status:** Done
  - **Assigned To:** Alain
  - **Evidence:** GitHub repository initialized

- [x] **Task 2: UML file**
  - **Status:** Done
  - **Assigned To:** Ben
  - **Evidence:** docs/UML_diagram
    
- [] **Task 3: Board and Player Class Implementation**
  - **Status:** Working
  - **Assigned To:** Alain[x],Ben[x],
  - **Evidence:** File: src/Board.java, src/Player.java
     
- [] **Task 4: Test Cases**
  - **Status:** Working
  - **Assigned To: Gustavo [] ** 
  - **Evidence:** File: test case talk.png

- [] **Task 5: Create report**
  - **Status:** Not Started
  - **Assigned To:** 
  - **Evidence:** N/A

- [] **Task 6: Create video**
  - **Status:** Not Started
  - **Assigned To:** All
  - **Evidence:** N/A
     
- [] **Task 7: Gather all submission documents required**
  - **Status:** Not Started
  - **Assigned To:** All
  - **Evidence:** N/A


---
