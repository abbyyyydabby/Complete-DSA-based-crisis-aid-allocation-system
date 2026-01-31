🧠 Complete DSA-Based Crisis Aid Allocation System
One Question That Matters

Before DSA, before Java, before interviews, this project answers a single question:

What problem does this system solve?

This project simulates how limited aid resources are prioritized and routed during a crisis using core data structures, and demonstrates how different algorithmic choices affect fairness, performance, and real-world outcomes.

If you can’t explain the project in that sentence, nothing else matters.

🌍 The Real-World Story (No Code, No Classes)

Imagine a real situation:

A disaster has occurred

Multiple regions are asking for help

Resources are limited

Time matters

There is one control system that must decide:

Who gets help first?

How does aid reach them?

How do we ensure no one is ignored forever?

That is the entire project.

Everything else is machinery built to answer these three questions correctly, fairly, and efficiently.

🔁 System Flow (How the System Actually Works)

When the program runs, this is the complete execution flow:

Aid requests enter the system

Each request is assigned a priority score

Requests are stored in a priority queue (heap)

The highest-priority request is selected

The shortest route to the region is calculated

Previously calculated routes are reused when possible

Aid is dispatched

Waiting requests gain priority over time (aging)

No buzzwords.
No unnecessary abstractions.
This flow is the project.

🧱 Why Each Data Structure Exists (Logic, Not Theory)

This project intentionally uses only core data structures, each chosen for a specific real-world reason.

Real-World Need	Data Structure	Why It Exists
Decide who gets help first	Priority Queue (Heap)	Fast, dynamic “who’s next?” selection
Represent a request	Object	One request represents one human situation
Model regions & roads	Graph	Roads are connections with costs
Find fastest route	Dijkstra	Minimizes time and resource cost
Prevent starvation	Aging mechanism	Fairness over time
Avoid recomputation	LRU Cache	Performance optimization

Nothing here is accidental.
Nothing here is decorative.

⚖️ Priority as a Policy Decision

Each request receives a priority score:

priority = (severity × 3) + (vulnerability × 2) + waitingTime


This formula is not neutral.

The weights are chosen deliberately to explore an important idea:

Algorithms don’t just compute — they encode values and policy decisions.

Changing these weights changes who suffers and who is helped first, even if the system remains “correct.”

⏳ Aging and Fairness

Without aging, low-priority requests can starve forever.

This system explicitly increases the priority of waiting requests over time to ensure:

Long-waiting regions are eventually served

Fairness is enforced deliberately

Efficiency does not silently become injustice

Fairness is not automatic.
It must be engineered.

🧪 Experiments Performed (And What They Proved)

This project is not just implemented — it is experimented on.

❌ Removing the Cache

Performance degraded significantly

Demonstrated that repetition kills scalability

Lesson: Optimization is survival, not luxury.

⚖️ Changing Priority Weights

System remained technically correct

Outcomes became unfair

Lesson: Correctness and justice are different concerns.

⏳ Adding Aging

Starvation disappeared

Lesson: Fairness must be intentional.

⏱️ Performance Characteristics

Priority insertion: O(log n)

Priority polling: O(log n)

Shortest path (Dijkstra): O(E log V)

Cache hit: O(1)

The system was stress-tested with 1000+ requests and execution time was measured to observe scaling behavior.

❓ Expected Interview Questions (Answered Honestly)

What breaks if scale increases?
Shortest-path computation becomes the bottleneck. This would require better caching, preprocessing, or routing strategies.

What if priorities are wrong?
The system still works technically, but outcomes become unjust. This project demonstrates that distinction clearly.

Is this production-ready?
No. This is an educational DSA system designed to study trade-offs. Production would require persistence, concurrency handling, fault tolerance, and monitoring.

🎤 How to Explain This Project in One Breath

If asked to explain the project, say only this:

“This project simulates a crisis-response system where limited aid must be prioritized and routed efficiently. I used a priority queue to decide who gets help first, a graph with Dijkstra to compute shortest routes, caching to improve performance, and aging to prevent starvation. By modifying weights and removing optimizations, I studied how fairness and performance are affected.”

Stop there.
Anything more is noise.

🚫 What This Project Is Not

No database

No REST APIs

No UI

No frameworks

This is a DSA-first system, built to understand how algorithmic choices shape real outcomes, not a CRUD application.

🧠 Core Insight

Data structures don’t just optimize code —
they encode priorities, fairness, and power.

This project exists to make that truth visible.


▶️ How to Run and Test This Project

This project is a pure Java + DSA system.
It does not require any framework, database, or external dependency.

All you need is:

Java JDK 8 or higher

A terminal (Command Prompt / PowerShell / Bash)

📥 Step 1: Clone the Repository

Clone the project from GitHub to your local machine.

git clone https://github.com/abbyyyydabby/Complete-DSA-based-crisis-aid-allocation-system.git


Move into the project directory:

cd Complete-DSA-based-crisis-aid-allocation-system

☕ Step 2: Verify Java Installation

Make sure Java is installed:

java -version


If Java is not found, install a JDK and try again.

🔨 Step 3: Compile the Project

The source code is located under:

src/main/java


All classes use proper Java packages, so compilation must be done from the project root.

✅ Windows (PowerShell / Command Prompt)
javac -d out ^
src/main/java/crisisaid/Main.java ^
src/main/java/crisisaid/model/AidRequest.java ^
src/main/java/crisisaid/priority/AidPriorityQueue.java ^
src/main/java/crisisaid/graph/Graph.java ^
src/main/java/crisisaid/graph/Dijkstra.java ^
src/main/java/crisisaid/cache/LRUCache.java ^
src/main/java/crisisaid/service/CrisisEngine.java ^
src/main/java/crisisaid/utils/Timer.java


This command:

Compiles all source files

Places .class files into the out/ directory

Preserves package structure

✅ macOS / Linux / Git Bash
javac -d out src/main/java/crisisaid/**/*.java

▶️ Step 4: Run the Program

After successful compilation, run the program using:

java -cp out crisisaid.Main

🧪 What You Should See (Expected Output)

When the program runs, you will observe:

Multiple lines like:

Dispatching aid to REQ123 | Region: B | Route Cost: 5 | Priority: 27


A final line showing execution time:

Time taken (ns): 12345678


This confirms that:

Requests are being prioritized

Routes are computed correctly

Caching and aging are active

Performance is measured






👤 Author

GitHub: https://github.com/abbyyyydabby
