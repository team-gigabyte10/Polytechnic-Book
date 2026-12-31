package com.example.data.local

import com.example.data.local.entity.AcademicTaxonomyEntity
import com.example.data.local.entity.BookEntity
import com.example.data.local.entity.OrderEntity
import com.example.data.local.entity.PurchasedBookEntity
import com.example.data.local.entity.ReadingProgressEntity
import com.example.data.local.entity.UserEntity

object PolyBookSeedData {

    val bangladeshPolytechnics = listOf(
        "Dhaka Polytechnic Institute",
        "Chattogram Polytechnic Institute",
        "Rajshahi Polytechnic Institute",
        "Khulna Polytechnic Institute",
        "Sylhet Polytechnic Institute",
        "Bogura Polytechnic Institute",
        "Cumilla Polytechnic Institute",
        "Mymensingh Polytechnic Institute",
        "Barishal Polytechnic Institute",
        "Rangpur Polytechnic Institute"
    )

    val semesters = listOf(
        "1st Semester",
        "2nd Semester",
        "3rd Semester",
        "4th Semester",
        "5th Semester",
        "6th Semester",
        "7th Semester",
        "8th Semester"
    )

    fun seedTaxonomy(): List<AcademicTaxonomyEntity> = listOf(
        AcademicTaxonomyEntity(
            department = "Engineering",
            technology = "Computer Science & Technology",
            semester = "4th Semester",
            subjectCode = "28541",
            subjectName = "Data Structure & Algorithm"
        ),
        AcademicTaxonomyEntity(
            department = "Engineering",
            technology = "Computer Science & Technology",
            semester = "5th Semester",
            subjectCode = "28552",
            subjectName = "Operating System Application"
        ),
        AcademicTaxonomyEntity(
            department = "Engineering",
            technology = "Computer Science & Technology",
            semester = "6th Semester",
            subjectCode = "28561",
            subjectName = "Principles of Software Engineering"
        ),
        AcademicTaxonomyEntity(
            department = "Engineering",
            technology = "Electrical Technology",
            semester = "4th Semester",
            subjectCode = "26741",
            subjectName = "Electrical Installation Planning & Estimating"
        ),
        AcademicTaxonomyEntity(
            department = "Engineering",
            technology = "Electrical Technology",
            semester = "5th Semester",
            subjectCode = "26751",
            subjectName = "Generation of Electrical Power"
        ),
        AcademicTaxonomyEntity(
            department = "Engineering",
            technology = "Electronics Technology",
            semester = "4th Semester",
            subjectCode = "26841",
            subjectName = "Digital Electronics-1"
        ),
        AcademicTaxonomyEntity(
            department = "Engineering",
            technology = "Civil Technology",
            semester = "5th Semester",
            subjectCode = "26451",
            subjectName = "Theory of Structure"
        ),
        AcademicTaxonomyEntity(
            department = "Engineering",
            technology = "Civil Technology",
            semester = "4th Semester",
            subjectCode = "26442",
            subjectName = "Surveying-2"
        ),
        AcademicTaxonomyEntity(
            department = "Engineering",
            technology = "Mechanical Technology",
            semester = "4th Semester",
            subjectCode = "27041",
            subjectName = "Thermodynamics & Heat Engine"
        ),
        AcademicTaxonomyEntity(
            department = "Textile & Apparel",
            technology = "Textile Engineering",
            semester = "3rd Semester",
            subjectCode = "21931",
            subjectName = "Yarn Manufacturing-1"
        )
    )

    fun seedUsers(): List<UserEntity> {
        val studentSalt = PasswordHasher.generateSalt()
        val adminSalt = PasswordHasher.generateSalt()
        val student2Salt = PasswordHasher.generateSalt()
        return listOf(
            UserEntity(
                id = "student_demo_01",
                fullName = "Tanvir Ahmed",
                email = "student@polybook.edu.bd",
                passwordHash = PasswordHasher.hashPassword("student123", studentSalt),
                passwordSalt = studentSalt,
                role = "STUDENT",
                polytechnicName = "Dhaka Polytechnic Institute",
                department = "Engineering",
                technology = "Computer Science & Technology",
                semester = "4th Semester",
                createdAt = System.currentTimeMillis() - 86_400_000L * 14
            ),
            UserEntity(
                id = "student_demo_02",
                fullName = "Nusrat Jahan",
                email = "nusrat@polybook.edu.bd",
                passwordHash = PasswordHasher.hashPassword("student123", student2Salt),
                passwordSalt = student2Salt,
                role = "STUDENT",
                polytechnicName = "Chattogram Polytechnic Institute",
                department = "Engineering",
                technology = "Electrical Technology",
                semester = "5th Semester",
                createdAt = System.currentTimeMillis() - 86_400_000L * 9
            ),
            UserEntity(
                id = "admin_demo_01",
                fullName = "Dr. Mahfuzur Rahman",
                email = "admin@polybook.edu.bd",
                passwordHash = PasswordHasher.hashPassword("admin123", adminSalt),
                passwordSalt = adminSalt,
                role = "ADMIN",
                polytechnicName = "BTEB Academic Publishing",
                department = "Administration",
                technology = "All Technologies",
                semester = "All Semesters",
                createdAt = System.currentTimeMillis() - 86_400_000L * 30
            )
        )
    }

    fun seedBooks(): List<BookEntity> = listOf(
        BookEntity(
            id = "book_28541",
            title = "Data Structure & Algorithm (BTEB 2022 Probidhan)",
            subjectCode = "28541",
            subjectName = "Data Structure & Algorithm",
            department = "Engineering",
            technology = "Computer Science & Technology",
            semester = "4th Semester",
            author = "Engr. Kamrul Hasan, M.Sc (CSE)",
            priceBdt = 180,
            description = "Comprehensive BTEB 4th Semester CST handbook covering arrays, linked lists, stacks, queues, trees, graphs, sorting, and Big-O complexity with C/Kotlin examples.",
            coverResKey = "computer",
            pageCount = 248,
            rating = 4.9f,
            isFeatured = true,
            previewMarkdown = """
# Chapter 1: Fundamentals of Data Structures

![Computer Science Textbook Artwork](drawable:img_cover_computer)

A **Data Structure** is a specialized format for organizing, processing, retrieving, and storing data efficiently in computer memory.

> **BTEB Exam Focus:** Questions on *Asymptotic Notation (Big-O, Omega, Theta)* and *Linear vs Non-Linear classification* carry 12–16 marks in every 4th Semester final exam.

## 1.1 Complexity Comparison Table

| Data Structure | Access | Search | Insertion | Deletion |
|---|---|---|---|---|
| Array | O(1) | O(n) | O(n) | O(n) |
| Linked List | O(n) | O(n) | O(1) | O(1) |
| Binary Search Tree | O(log n) | O(log n) | O(log n) | O(log n) |
| Hash Table | N/A | O(1) | O(1) | O(1) |

## 1.2 Time Complexity Recurrence

${'$'}${'$'}T(n) = 2T(\frac{n}{2}) + O(n) \Rightarrow T(n) = O(n \log n)$$
            """.trimIndent(),
            fullMarkdown = """
# Chapter 1: Fundamentals of Data Structures

![Computer Science Textbook Artwork](drawable:img_cover_computer)

A **Data Structure** is a specialized format for organizing, processing, retrieving, and storing data efficiently in computer memory.

> **BTEB Exam Focus:** Questions on *Asymptotic Notation (Big-O, Omega, Theta)* and *Linear vs Non-Linear classification* carry 12–16 marks in every 4th Semester final exam.

## 1.1 Complexity Comparison Table

| Data Structure | Access | Search | Insertion | Deletion |
|---|---|---|---|---|
| Array | O(1) | O(n) | O(n) | O(n) |
| Linked List | O(n) | O(n) | O(1) | O(1) |
| Binary Search Tree | O(log n) | O(log n) | O(log n) | O(log n) |
| Hash Table | N/A | O(1) | O(1) | O(1) |

## 1.2 Time Complexity Recurrence

$${'$'}T(n) = 2T(\frac{n}{2}) + O(n) \Rightarrow T(n) = O(n \log n)$$

---

# Chapter 2: Stack & Queue Architecture

A **Stack** follows the `LIFO` (Last-In, First-Out) principle, whereas a **Queue** follows `FIFO` (First-In, First-Out).

```diagram
   PUSH(42) ---> [  42  ]  <--- TOP
                 [  19  ]
                 [  07  ]
                 +------+
                STACK (LIFO)

   ENQUEUE ---> [ 10 | 25 | 38 | 50 ] ---> DEQUEUE
                REAR             FRONT
                    QUEUE (FIFO)
```

## 2.1 Binary Search Implementation (Kotlin)

```kotlin
fun binarySearch(arr: IntArray, target: Int): Int {
    var low = 0
    var high = arr.lastIndex
    while (low <= high) {
        val mid = low + (high - low) / 2
        when {
            arr[mid] == target -> return mid
            arr[mid] < target -> low = mid + 1
            else -> high = mid - 1
        }
    }
    return -1
}
```

## 2.2 Master Theorem Formula

${'$'}${'$'}T(n) = aT\left(\frac{n}{b}\right) + f(n), \quad a \ge 1, \; b > 1$$

- **Case 1:** If ${'$'}f(n) = O(n^{\log_b a - \epsilon})$, then ${'$'}T(n) = \Theta(n^{\log_b a})$.
- **Case 2:** If ${'$'}f(n) = \Theta(n^{\log_b a})$, then ${'$'}T(n) = \Theta(n^{\log_b a} \log n)$.
- **Case 3:** If ${'$'}f(n) = \Omega(n^{\log_b a + \epsilon})$, then ${'$'}T(n) = \Theta(f(n))$.

---

# Chapter 3: Graph Traversal (BFS & DFS)

Breadth-First Search explores nodes level by level using a Queue, making it ideal for finding the shortest path in unweighted graphs.

```diagram
          (A)
         /   \
       (B)   (C)
       / \     \
     (D) (E)   (F)

   BFS Order: A -> B -> C -> D -> E -> F
   DFS Order: A -> B -> D -> E -> C -> F
```

> **Lab Practice Tip:** Always track visited nodes using a `BooleanArray` to prevent infinite cycles in undirected graphs.
            """.trimIndent()
        ),
        BookEntity(
            id = "book_26741",
            title = "Electrical Installation Planning & Estimating",
            subjectCode = "26741",
            subjectName = "Electrical Installation Planning & Estimating",
            department = "Engineering",
            technology = "Electrical Technology",
            semester = "4th Semester",
            author = "Engr. Ashraful Islam, IEB",
            priceBdt = 160,
            description = "Complete practical guide to domestic & industrial electrical wiring, load calculation, earthing systems, BNBC safety standards, and cost estimation.",
            coverResKey = "electrical",
            pageCount = 212,
            rating = 4.8f,
            isFeatured = true,
            previewMarkdown = """
# Chapter 1: Fundamentals of Electrical Wiring

![Electrical Engineering Blueprint](drawable:img_cover_electrical)

Proper **Electrical Installation Planning** guarantees safety against short circuits, voltage drops, and thermal overloading under *Bangladesh National Building Code (BNBC)* rules.

## 1.1 Standard Residential Load Ratings

| Appliance / Point | Standard Load (W) | Circuit Type | MCB Rating |
|---|---|---|---|
| LED Light Point | 20 W | Lighting Sub-circuit | 6 A |
| Ceiling Fan | 80 W | Lighting Sub-circuit | 6 A |
| 5A Wall Socket | 100 W | Lighting Sub-circuit | 10 A |
| 15A Power Socket (AC/Geyser) | 1500 W | Power Sub-circuit | 20 A |

## 1.2 Single-Phase Current Calculation

${'$'}${'$'}I = \frac{P}{V \times \cos\theta}$$
            """.trimIndent(),
            fullMarkdown = """
# Chapter 1: Fundamentals of Electrical Wiring

![Electrical Engineering Blueprint](drawable:img_cover_electrical)

Proper **Electrical Installation Planning** guarantees safety against short circuits, voltage drops, and thermal overloading under *Bangladesh National Building Code (BNBC)* rules.

## 1.1 Standard Residential Load Ratings

| Appliance / Point | Standard Load (W) | Circuit Type | MCB Rating |
|---|---|---|---|
| LED Light Point | 20 W | Lighting Sub-circuit | 6 A |
| Ceiling Fan | 80 W | Lighting Sub-circuit | 6 A |
| 5A Wall Socket | 100 W | Lighting Sub-circuit | 10 A |
| 15A Power Socket (AC/Geyser) | 1500 W | Power Sub-circuit | 20 A |

## 1.2 Single-Phase Current Calculation

${'$'}${'$'}I = \frac{P}{V \times \cos\theta}$$

Where ${'$'}V = 220\text{ V}$ (Bangladesh nominal supply) and $\cos\theta = 0.85$ typical power factor.

---

# Chapter 2: Distribution Board Schematic

```diagram
  [220V AC Mains]
         |
   [Energy Meter]
         |
   [Main Switch 32A] --- [RCCB 30mA]
         |
   +-----+------------------+-------------------+
   |                        |                   |
 [MCB 6A]               [MCB 10A]           [MCB 20A]
 Lights & Fans          Wall Sockets        AC / Motor
```

## 2.1 Voltage Drop Permissible Limit

According to IEE & BNBC standards, maximum allowable voltage drop from consumer terminals to any point shall not exceed **2.5%** of nominal supply voltage:

$$\Delta V = \frac{2 \times I \times L \times \rho}{A} \le 0.025 \times V_{nominal}$$

> **Design Rule:** Never load a lighting sub-circuit beyond **800 Watts** or **10 points**, whichever is reached first.

## 2.2 Three-Phase Power Estimation

${'$'}${'$'}P_{3\phi} = \sqrt{3} \times V_L \times I_L \times \cos\theta$$

```python
import math

def three_phase_current(power_watts: float, line_voltage: float = 400.0, pf: float = 0.85) -> float:
    return power_watts / (math.sqrt(3) * line_voltage * pf)

print(f"Motor Full Load Current: {three_phase_current(7500):.2f} A")
```
            """.trimIndent()
        ),
        BookEntity(
            id = "book_26451",
            title = "Theory of Structure & Structural Mechanics",
            subjectCode = "26451",
            subjectName = "Theory of Structure",
            department = "Engineering",
            technology = "Civil Technology",
            semester = "5th Semester",
            author = "Engr. Farhana Yasmin, BUET",
            priceBdt = 210,
            description = "Master shear force & bending moment diagrams (SFD/BMD), truss analysis, column buckling, and slope-deflection methods tailored for Polytechnic Civil students.",
            coverResKey = "civil",
            pageCount = 296,
            rating = 4.9f,
            isFeatured = true,
            previewMarkdown = """
# Chapter 1: Determinate Beams & Equilibrium

![Civil Structural Blueprint](drawable:img_cover_civil)

A structure is **statically determinate** when all unknown reaction forces can be computed solely using the three equations of static equilibrium.

## 1.1 Equilibrium Conditions

$$\sum F_x = 0, \quad \sum F_y = 0, \quad \sum M_z = 0$$

## 1.2 Standard Beam Maximum Bending Moments

| Beam Type | Loading Condition | Max Shear (V) | Max Moment (M) |
|---|---|---|---|
| Simply Supported | Point Load P at Center | P / 2 | PL / 4 |
| Simply Supported | UDL w over span L | wL / 2 | wL^2 / 8 |
| Cantilever | Point Load P at Free End | P | PL |
| Cantilever | UDL w over span L | wL | wL^2 / 2 |
            """.trimIndent(),
            fullMarkdown = """
# Chapter 1: Determinate Beams & Equilibrium

![Civil Structural Blueprint](drawable:img_cover_civil)

A structure is **statically determinate** when all unknown reaction forces can be computed solely using the three equations of static equilibrium.

## 1.1 Equilibrium Conditions

$$\sum F_x = 0, \quad \sum F_y = 0, \quad \sum M_z = 0$$

## 1.2 Standard Beam Maximum Bending Moments

| Beam Type | Loading Condition | Max Shear (V) | Max Moment (M) |
|---|---|---|---|
| Simply Supported | Point Load P at Center | P / 2 | PL / 4 |
| Simply Supported | UDL w over span L | wL / 2 | wL^2 / 8 |
| Cantilever | Point Load P at Free End | P | PL |
| Cantilever | UDL w over span L | wL | wL^2 / 2 |

---

# Chapter 2: Simply Supported Beam SFD & BMD

```diagram
              P = 20 kN
                 |
                 v
   =====================================
   ^               L = 6m              ^
  Ra = 10 kN                          Rb = 10 kN

   SFD:  +10 kN [=======|       ]
                        |=======] -10 kN

   BMD:           /\  M_max = 30 kN-m
                 /  \
                /    \
```

## 2.1 Flexural Stress Formula

$$\sigma = \frac{M \cdot y}{I} = \frac{M}{Z}$$

- $\sigma$ = Bending stress (MPa)
- ${'$'}M${'$'} = Bending moment (N·mm)
- ${'$'}I${'$'} = Moment of inertia about neutral axis ($\text{mm}^4$)
- ${'$'}Z = I / y_{max}${'$'} = Section modulus ($\text{mm}^3$)

> **Field Note:** For rectangular reinforced concrete beams of width ${'$'}b${'$'} and depth ${'$'}d${'$'}, the moment of inertia is ${'$'}I = \frac{bd^3}{12}${'$'}.

## 2.2 Euler's Critical Buckling Load

${'$'}${'$'}P_{cr} = \frac{\pi^2 E I}{(K L)^2}$$
            """.trimIndent()
        ),
        BookEntity(
            id = "book_28552",
            title = "Operating System Application & Linux Kernel",
            subjectCode = "28552",
            subjectName = "Operating System Application",
            department = "Engineering",
            technology = "Computer Science & Technology",
            semester = "5th Semester",
            author = "Engr. Sajibur Rahman",
            priceBdt = 175,
            description = "Process scheduling, deadlocks, virtual memory paging, Linux shell scripting, and file system architecture with solved BTEB numerical problems.",
            coverResKey = "computer",
            pageCount = 224,
            rating = 4.7f,
            isFeatured = false,
            previewMarkdown = """
# Chapter 1: CPU Process Scheduling

An **Operating System** manages hardware resources and schedules CPU bursts across competing processes to maximize throughput and minimize waiting time.

## 1.1 Scheduling Algorithms Comparison

| Algorithm | Preemptive? | Starvation Risk | Best Metric |
|---|---|---|---|
| FCFS | No | None | Simplicity |
| SJF | Optional | High | Min Avg Waiting Time |
| Round Robin | Yes | None | Fair Response Time |
| Priority | Optional | High (fix: Aging) | Real-Time Criticality |
            """.trimIndent(),
            fullMarkdown = """
# Chapter 1: CPU Process Scheduling

An **Operating System** manages hardware resources and schedules CPU bursts across competing processes to maximize throughput and minimize waiting time.

## 1.1 Scheduling Algorithms Comparison

| Algorithm | Preemptive? | Starvation Risk | Best Metric |
|---|---|---|---|
| FCFS | No | None | Simplicity |
| SJF | Optional | High | Min Avg Waiting Time |
| Round Robin | Yes | None | Fair Response Time |
| Priority | Optional | High (fix: Aging) | Real-Time Criticality |

---

# Chapter 2: Process State Lifecycle

```diagram
   [NEW] ---> [READY] <=====> [RUNNING] ---> [TERMINATED]
                 ^                |
                 |                v
              [WAITING / I/O BLOCKED]
```

## 2.1 Turnaround & Waiting Time Formulas

$$\text{Turnaround Time (TAT)} = \text{Completion Time} - \text{Arrival Time}$$

$$\text{Waiting Time (WT)} = \text{Turnaround Time} - \text{Burst Time}$$

## 2.2 Bash Process Monitoring Script

```bash
#!/bin/bash
echo "Top 5 CPU-Consuming Processes:"
ps -eo pid,comm,%cpu,%mem --sort=-%cpu | head -n 6
```

> **Exam Tip:** Always draw the **Gantt Chart** before computing average waiting time in Round Robin or SRTF scheduling questions.
            """.trimIndent()
        ),
        BookEntity(
            id = "book_26841",
            title = "Digital Electronics-1 & Logic Design",
            subjectCode = "26841",
            subjectName = "Digital Electronics-1",
            department = "Engineering",
            technology = "Electronics Technology",
            semester = "4th Semester",
            author = "Engr. Tarek Mahmud",
            priceBdt = 150,
            description = "Number systems, Boolean algebra, Karnaugh maps (K-Map), combinational adders, multiplexers, and flip-flop design with truth tables.",
            coverResKey = "electrical",
            pageCount = 198,
            rating = 4.8f,
            isFeatured = false,
            previewMarkdown = """
# Chapter 1: Boolean Algebra & Logic Gates

Digital circuits operate on binary voltage levels: **Logic HIGH (1)** and **Logic LOW (0)**.

## 1.1 Universal Gates (NAND & NOR) Truth Table

| Input A | Input B | NAND (A·B)' | NOR (A+B)' | XOR (A ⊕ B) |
|---|---|---|---|---|
| 0 | 0 | 1 | 1 | 0 |
| 0 | 1 | 1 | 0 | 1 |
| 1 | 0 | 1 | 0 | 1 |
| 1 | 1 | 0 | 0 | 0 |
            """.trimIndent(),
            fullMarkdown = """
# Chapter 1: Boolean Algebra & Logic Gates

Digital circuits operate on binary voltage levels: **Logic HIGH (1)** and **Logic LOW (0)**.

## 1.1 Universal Gates (NAND & NOR) Truth Table

| Input A | Input B | NAND (A·B)' | NOR (A+B)' | XOR (A ⊕ B) |
|---|---|---|---|---|
| 0 | 0 | 1 | 1 | 0 |
| 0 | 1 | 1 | 0 | 1 |
| 1 | 0 | 1 | 0 | 1 |
| 1 | 1 | 0 | 0 | 0 |

---

# Chapter 2: De Morgan's Theorems

$$\overline{A \cdot B} = \overline{A} + \overline{B}$$

$$\overline{A + B} = \overline{A} \cdot \overline{B}$$

## 2.1 Half Adder Circuit Diagram

```diagram
   A ---+----[ XOR ]----> SUM (S = A ^ B)
        |      ^
   B ---+--*---+
        |  |
        |  +-[ AND ]----> CARRY (C = A . B)
        +------^
```

## 2.2 Verilog Behavioral Full Adder

```verilog
module full_adder(input a, input b, input cin, output sum, output cout);
    assign sum  = a ^ b ^ cin;
    assign cout = (a & b) | (b & cin) | (a & cin);
endmodule
```
            """.trimIndent()
        ),
        BookEntity(
            id = "book_27041",
            title = "Thermodynamics & Heat Engine",
            subjectCode = "27041",
            subjectName = "Thermodynamics & Heat Engine",
            department = "Engineering",
            technology = "Mechanical Technology",
            semester = "4th Semester",
            author = "Engr. Rafiqul Alam, KUET",
            priceBdt = 195,
            description = "Laws of thermodynamics, ideal gas processes, Carnot, Otto & Diesel cycles, steam boilers, and thermal efficiency calculations.",
            coverResKey = "civil",
            pageCount = 260,
            rating = 4.7f,
            isFeatured = false,
            previewMarkdown = """
# Chapter 1: Laws of Thermodynamics

Thermodynamics governs the conversion of **heat energy** into **mechanical work** in IC engines, turbines, and refrigeration cycles.

## 1.1 First Law of Thermodynamics

$$\Delta Q = \Delta U + \Delta W$$

## 1.2 Carnot Efficiency

$$\eta_{Carnot} = 1 - \frac{T_2}{T_1}$$
            """.trimIndent(),
            fullMarkdown = """
# Chapter 1: Laws of Thermodynamics

Thermodynamics governs the conversion of **heat energy** into **mechanical work** in IC engines, turbines, and refrigeration cycles.

## 1.1 First Law of Thermodynamics

$$\Delta Q = \Delta U + \Delta W$$

## 1.2 Carnot Efficiency

$$\eta_{Carnot} = 1 - \frac{T_2}{T_1}$$

Where ${'$'}T_1${'$'} is source temperature (Kelvin) and ${'$'}T_2${'$'} is sink temperature (Kelvin).

---

# Chapter 2: Otto Cycle P-V Diagram

```diagram
   P ^
     |    3 *
     |     / \
     |  2 *   \  (Isentropic Expansion)
     |    |    * 4
     |  1 *----*
     +-----------------> V
         V2    V1
```

## 2.1 Air Standard Otto Efficiency

$$\eta_{Otto} = 1 - \frac{1}{r^{\gamma - 1}}$$

| Compression Ratio (r) | Specific Heat Ratio (γ) | Thermal Efficiency |
|---|---|---|
| 7 | 1.4 | 54.1% |
| 8 | 1.4 | 56.5% |
| 10 | 1.4 | 60.2% |

> **Engineering Note:** Higher compression ratio increases thermal efficiency, but excessive compression in petrol engines causes knocking.
            """.trimIndent()
        ),
        BookEntity(
            id = "book_28561",
            title = "Principles of Software Engineering & Agile",
            subjectCode = "28561",
            subjectName = "Principles of Software Engineering",
            department = "Engineering",
            technology = "Computer Science & Technology",
            semester = "6th Semester",
            author = "Engr. Nabila Tasnim",
            priceBdt = 190,
            description = "SDLC models, SRS documentation, UML class & sequence diagrams, Clean Architecture, automated testing, and COCOMO effort estimation.",
            coverResKey = "computer",
            pageCount = 234,
            rating = 4.9f,
            isFeatured = true,
            previewMarkdown = """
# Chapter 1: Software Development Life Cycle (SDLC)

Software engineering applies systematic, disciplined, and quantifiable practices to design, develop, test, and maintain reliable software systems.

## 1.1 Basic COCOMO Effort Formula

${'$'}${'$'}E = a_b \times (\text{KLOC})^{b_b}$$
            """.trimIndent(),
            fullMarkdown = """
# Chapter 1: Software Development Life Cycle (SDLC)

Software engineering applies systematic, disciplined, and quantifiable practices to design, develop, test, and maintain reliable software systems.

## 1.1 Basic COCOMO Effort Formula

${'$'}${'$'}E = a_b \times (\text{KLOC})^{b_b}$$

| Project Mode | a_b | b_b | Typical Team Scope |
|---|---|---|---|
| Organic | 2.4 | 1.05 | Small experienced team |
| Semi-Detached | 3.0 | 1.12 | Medium mixed complexity |
| Embedded | 3.6 | 1.20 | Tight real-time constraints |

---

# Chapter 2: Clean Architecture Layers

```diagram
  +-----------------------------------------+
  |   Presentation (Jetpack Compose + VM)   |
  +-----------------------------------------+
                      |
                      v
  +-----------------------------------------+
  |      Domain (Models + UseCases)         |
  +-----------------------------------------+
                      |
                      v
  +-----------------------------------------+
  |   Data (Room / Firestore / Retrofit)    |
  +-----------------------------------------+
```

> **Best Practice:** Dependencies must always point inward toward domain entities, keeping business rules independent of UI frameworks and databases.
            """.trimIndent()
        ),
        BookEntity(
            id = "book_26751",
            title = "Generation of Electrical Power & Grid Systems",
            subjectCode = "26751",
            subjectName = "Generation of Electrical Power",
            department = "Engineering",
            technology = "Electrical Technology",
            semester = "5th Semester",
            author = "Engr. Mizanur Rahman",
            priceBdt = 185,
            description = "Thermal, hydro, nuclear, and solar PV power stations in Bangladesh, load duration curves, diversity factors, and power tariff economics.",
            coverResKey = "electrical",
            pageCount = 240,
            rating = 4.8f,
            isFeatured = false,
            previewMarkdown = """
# Chapter 1: Power Plant Economics & Load Factor

Understanding daily load curves enables utilities like **BPDB** and **PGCB** to dispatch base-load and peak-load stations economically.

## 1.1 Load Factor Formula

$$\text{Load Factor} = \frac{\text{Average Load}}{\text{Maximum Demand}}$$
            """.trimIndent(),
            fullMarkdown = """
# Chapter 1: Power Plant Economics & Load Factor

Understanding daily load curves enables utilities like **BPDB** and **PGCB** to dispatch base-load and peak-load stations economically.

## 1.1 Load Factor Formula

$$\text{Load Factor} = \frac{\text{Average Load}}{\text{Maximum Demand}}$$

## 1.2 Power Station Comparison

| Plant Type | Fuel / Source | Startup Time | Role in Grid |
|---|---|---|---|
| Hydroelectric (Kaptai) | Water Head | Fast (Minutes) | Peak & Base Load |
| Combined Cycle Gas | Natural Gas | Medium | Base Load |
| Nuclear (Rooppur) | Uranium-235 | Slow (Days) | Continuous Base Load |
| Utility Solar PV | Sunlight | Instant | Daytime Peak |

> **Grid Efficiency Rule:** A higher Load Factor reduces per-unit generation cost (BDT/kWh) because fixed capital costs spread over more generated kWh.
            """.trimIndent()
        )
    )

    fun seedOrders(): List<OrderEntity> = listOf(
        OrderEntity(
            id = "ORD-2026-1001",
            userId = "student_demo_01",
            studentName = "Tanvir Ahmed",
            studentEmail = "student@polybook.edu.bd",
            totalAmountBdt = 180,
            gateway = "BKASH",
            paymentMode = "GATEWAY_CHECKOUT",
            senderPhone = "01712345678",
            transactionId = "BKS9X72KL1",
            status = "VERIFIED",
            bookIdsCsv = "book_28541",
            bookTitlesSummary = "Data Structure & Algorithm (BTEB 2022 Probidhan)",
            createdAt = System.currentTimeMillis() - 86_400_000L * 3,
            verifiedAt = System.currentTimeMillis() - 86_400_000L * 3 + 30_000L
        ),
        OrderEntity(
            id = "ORD-2026-1002",
            userId = "student_demo_02",
            studentName = "Nusrat Jahan",
            studentEmail = "nusrat@polybook.edu.bd",
            totalAmountBdt = 345,
            gateway = "NAGAD",
            paymentMode = "GATEWAY_CHECKOUT",
            senderPhone = "01819876543",
            transactionId = "NGD84M2PQ9",
            status = "VERIFIED",
            bookIdsCsv = "book_26741,book_26751",
            bookTitlesSummary = "Electrical Installation Planning & Estimating, Generation of Electrical Power",
            createdAt = System.currentTimeMillis() - 86_400_000L * 2,
            verifiedAt = System.currentTimeMillis() - 86_400_000L * 2 + 25_000L
        ),
        OrderEntity(
            id = "ORD-2026-1003",
            userId = "student_demo_02",
            studentName = "Nusrat Jahan",
            studentEmail = "nusrat@polybook.edu.bd",
            totalAmountBdt = 210,
            gateway = "ROCKET",
            paymentMode = "SEND_MONEY",
            senderPhone = "01911223344",
            transactionId = "RKT5581092",
            status = "PENDING_VERIFICATION",
            bookIdsCsv = "book_26451",
            bookTitlesSummary = "Theory of Structure & Structural Mechanics",
            createdAt = System.currentTimeMillis() - 3_600_000L * 4,
            verifiedAt = null
        )
    )

    fun seedPurchasedBooks(): List<PurchasedBookEntity> = listOf(
        PurchasedBookEntity(
            userId = "student_demo_01",
            bookId = "book_25922",
            orderId = "ORD-2026-1001",
            unlockedAt = System.currentTimeMillis() - 86_400_000L * 2
        ),
        PurchasedBookEntity(
            userId = "student_demo_01",
            bookId = "book_28541",
            orderId = "ORD-2026-1001",
            unlockedAt = System.currentTimeMillis() - 86_400_000L * 3
        ),
        PurchasedBookEntity(
            userId = "student_demo_02",
            bookId = "book_26741",
            orderId = "ORD-2026-1002",
            unlockedAt = System.currentTimeMillis() - 86_400_000L * 2
        ),
        PurchasedBookEntity(
            userId = "student_demo_02",
            bookId = "book_26751",
            orderId = "ORD-2026-1002",
            unlockedAt = System.currentTimeMillis() - 86_400_000L * 2
        )
    )

    fun seedReadingProgress(): List<ReadingProgressEntity> = listOf(
        ReadingProgressEntity(
            userId = "student_demo_01",
            bookId = "book_28541",
            scrollIndex = 5,
            progressPercent = 42,
            lastReadAt = System.currentTimeMillis() - 7_200_000L
        )
    )
}
