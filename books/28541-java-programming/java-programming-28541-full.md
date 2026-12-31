# জাভা প্রোগ্রামিং (Java Programming — 28541)
## বাংলাদেশ কারিগরি শিক্ষা বোর্ড (BTEB) — প্রবিধান ২০২২

### বিষয় পরিচিতি (Subject Overview)
* **টেকনোলজি:** কম্পিউটার সায়েন্স অ্যান্ড টেকনোলজি (CST — ৪র্থ সেমিস্টার)
* **বিষয় কোড (Subject Code):** `28541`
* **T-P-C:** `2 - 3 - 3` (তত্ত্বীয় ২ পিরিয়ড, ব্যবহারিক ৩ পিরিয়ড, ক্রেডিট ৩)
* **সর্বমোট নম্বর (Total Marks):** `150`
  * **তত্ত্বীয় (Theory):** `100` নম্বর (TC `40` + TF `60`)
  * **ব্যবহারিক (Practical):** `50` নম্বর (PC `25` + PF `25`)

![28541 Java Programming Syllabus Map](figures/fig-01-java-syllabus-map.svg)

---

### লক্ষ্য ও উদ্দেশ্য (Aims & Objectives)
১. জাভার প্ল্যাটফর্ম-স্বাধীনতা (WORA — Write Once, Run Anywhere), JDK, JRE এবং JVM-এর কার্যপ্রণালি বোঝা।
২. জাভার ৮টি প্রিমিটিভ ডেটা টাইপ, ভেরিয়েবল, অপারেটর, কন্ট্রোল স্টেটমেন্ট ও ১ডি/২ডি অ্যারে ব্যবহার করে প্রোগ্রাম লেখা।
৩. ক্লাস, অবজেক্ট, মেথড ওভারলোডিং, কনস্ট্রাক্টর ও `this` কিওয়ার্ডের সঠিক প্রয়োগ করা।
৪. ইনহেরিট্যান্স (`extends`), `super`, মেথড ওভাররাইডিং, ডাইনামিক মেথড ডিসপ্যাচ, `abstract` ক্লাস ও `final` কিওয়ার্ড আয়ত্ত করা।
৫. কাস্টম প্যাকেজ তৈরি, অ্যাক্সেস মডিফায়ার এবং ইন্টারফেসের (`implements`) মাধ্যমে মাল্টিপল ইনহেরিট্যান্স বাস্তবায়ন করা।

---

### অধ্যায়ভিত্তিক সূচিপত্র (Table of Contents)
| অধ্যায় | শিরোনাম | মূল আলোচ্য বিষয় |
| :---: | :--- | :--- |
| **১** | জাভা পরিচিতি, JDK, JRE ও JVM | ইতিহাস, বৈশিষ্ট্য, বাইটকোড, JDK/JRE/JVM, প্রথম প্রোগ্রাম |
| **২** | ডেটা টাইপ, ভেরিয়েবল ও অপারেটর | ৮টি প্রিমিটিভ টাইপ, টাইপ কাস্টিং, অপারেটর ও প্রিসিডেন্স |
| **৩** | কন্ট্রোল স্টেটমেন্ট ও অ্যারে | `if-else`, `switch`, `for/while/do-while`, 1D ও 2D অ্যারে |
| **৪** | ক্লাস, অবজেক্ট ও কনস্ট্রাক্টর | ক্লাস ও অবজেক্ট, `this`, মেথড ওভারলোডিং, কনস্ট্রাক্টর |
| **৫** | ইনহেরিট্যান্স ও পলিমরফিজম | `extends`, `super`, ওভাররাইডিং, `abstract`, `final` |
| **৬** | প্যাকেজ ও ইন্টারফেস | কাস্টম প্যাকেজ, ৪টি অ্যাক্সেস মডিফায়ার, `interface` |
| **৭** | ব্যবহারিক ও বোর্ড মডেল প্রশ্নোত্তর | IDE ল্যাব প্রোগ্রাম ও ৬০ নম্বরের বোর্ড মডেল প্রশ্নপত্র |

---

# অধ্যায় ১: জাভা পরিচিতি, JDK, JRE ও JVM
## (Overview of Java, JDK, JRE and JVM Architecture)

### ১.১ জাভা প্রোগ্রামিং ভাষার ইতিহাস ও বৈশিষ্ট্য
১৯৯১ সালে সান মাইক্রোসিস্টেমসে **জেমস গসলিং (James Gosling)** ও তাঁর দল জাভা তৈরি করেন (প্রথম নাম ছিল *Oak*, ১৯৯৫ সালে *Java* নামকরণ হয়)।
* **জাভার প্রধান বৈশিষ্ট্য:**
  1. **প্ল্যাটফর্ম স্বাধীন (Platform Independent / WORA):** *Write Once, Run Anywhere* — একবার কম্পাইল করলে যেকোনো OS-এ রান করা যায়।
  2. **অবজেক্ট-ওরিয়েন্টেড (Object-Oriented):** সবকিছুই ক্লাস ও অবজেক্টের মাধ্যমে গঠিত।
  3. **নিরাপদ ও শক্তিশালী (Secure & Robust):** পয়েন্টার নেই এবং অটোমেটিক গার্বেজ কালেকশন (Garbage Collection) আছে।
  4. **মাল্টিথ্রেডেড (Multithreaded):** একসাথে একাধিক কাজ পরিচালনা করতে পারে।

---

### ১.২ JDK, JRE ও JVM-এর সম্পর্ক (Java Architecture)
1. **JVM (Java Virtual Machine):** এটি একটি ভার্চুয়াল মেশিন, যা কম্পাইল করা **বাইটকোড (`.class`)**-কে অপারেটিং সিস্টেমের মেশিন কোডে রূপান্তর করে রান করে।
2. **JRE (Java Runtime Environment):** $\text{JRE} = \text{JVM} + \text{Core Libraries}$। জাভা প্রোগ্রাম রান করার জন্য এটি প্রয়োজন।
3. **JDK (Java Development Kit):** $\text{JDK} = \text{JRE} + \text{Development Tools}$ (`javac` কম্পাইলার, `java`, `javadoc`)। প্রোগ্রাম লেখা ও কম্পাইল করার জন্য এটি প্রয়োজন।

![JDK JRE JVM Architecture](figures/fig-02-jdk-jre-jvm-architecture.svg)

---

### ১.৩ জাভা প্রোগ্রামের মৌলিক গঠন (First Java Program)
```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, Polytechnic!");
    }
}
```
* কম্পাইল: `javac HelloWorld.java` $\rightarrow$ তৈরি হয় `HelloWorld.class` (Bytecode)।
* রান: `java HelloWorld`।

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. জাভাকে প্ল্যাটফর্ম-স্বাধীন (Platform Independent) ভাষা বলা হয় কেন?
2. JDK, JRE এবং JVM-এর মধ্যে সম্পর্ক চিত্রসহ ব্যাখ্যা করো।
3. `public static void main(String[] args)`-এ প্রতিটি শব্দের অর্থ লেখো।

---

# অধ্যায় ২: ডেটা টাইপ, ভেরিয়েবল ও অপারেটর
## (Data Types, Variables and Operators in Java)

### ২.১ জাভার ডেটা টাইপ (Primitive vs Non-Primitive)
জাভা একটি **Strongly Typed** ভাষা; অর্থাৎ প্রতিটি ভেরিয়েবল ব্যবহারের আগে তার ডেটা টাইপ ঘোষণা করতে হয়।
* **প্রিমিটিভ ডেটা টাইপ (৮টি):** `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`।
* **নন-প্রিমিটিভ ডেটা টাইপ:** `String`, `Array`, `Class`, `Interface`।

![Java Primitive Data Types](figures/fig-03-java-primitive-data-types.svg)

---

### ২.২ ভেরিয়েবল ও টাইপ কাস্টিং (Variables & Type Casting)
```java
int age = 19;
double gpa = 3.88;
char grade = 'A';
boolean isPassed = true;
String dept = "CST";
```
* **Widening Casting (Automatic):** ছোট টাইপ $\rightarrow$ বড় টাইপ (`int` $\rightarrow$ `double`)।
* **Narrowing Casting (Manual):** বড় টাইপ $\rightarrow$ ছোট টাইপ (`int x = (int) 9.78;`)।

---

### ২.৩ জাভার অপারেটরসমূহ (Operators)
1. **গাণিতিক (Arithmetic):** `+`, `-`, `*`, `/`, `%`।
2. **ইউনারি (Unary):** `++` (Increment), `--` (Decrement), `!`।
3. **তুলনামূলক (Relational):** `==`, `!=`, `>`, `<`, `>=`, `<=`।
4. **লজিক্যাল (Logical):** `&&` (AND), `||` (OR), `!` (NOT)।
5. **অ্যাসাইনমেন্ট (Assignment):** `=`, `+=`, `-=`, `*=`।
6. **বিটওয়াইজ (Bitwise):** `&`, `|`, `^`, `~`, `<<`, `>>`।
7. **টার্নারি অপারেটর (Ternary):** `condition ? expr1 : expr2;`
   ```java
   int max = (a > b) ? a : b;
   ```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. জাভার ৮টি প্রিমিটিভ ডেটা টাইপের নাম ও মেমোরি সাইজ লেখো।
2. Widening এবং Narrowing টাইপ কাস্টিংয়ের মধ্যে পার্থক্য উদাহরণসহ লেখো।
3. টার্নারি অপারেটর ব্যবহার করে দুটি সংখ্যার মধ্যে বড়টি নির্ণয়ের জাভা স্টেটমেন্ট লেখো।

---

# অধ্যায় ৩: কন্ট্রোল স্টেটমেন্ট ও অ্যারে
## (Control Statements and Arrays in Java)

### ৩.১ সিদ্ধান্ত গ্রহণ ও লুপ স্টেটমেন্ট (Branching & Loops)
* **সিদ্ধান্ত গ্রহণ:** `if`, `if-else`, `if-else-if` ল্যাডার এবং `switch-case`।
* **লুপ (Iteration):**
  1. `for` লুপ (Entry-controlled, নির্দিষ্ট সংখ্যক বার)।
  2. `while` লুপ (Entry-controlled, শর্তসাপেক্ষ)।
  3. `do-while` লুপ (Exit-controlled — শর্ত মিথ্যা হলেও অন্তত **১ বার** চলে)।
* **জাম্প স্টেটমেন্ট:** `break` (লুপ/সুইচ থেকে বের হয়), `continue` (বর্তমান ধাপ স্কিপ করে), `return`।

![Java Loops and 2D Array](figures/fig-04-java-loops-and-2d-array.svg)

---

### ৩.২ জাভায় অ্যারে (1D & 2D Arrays)
একই ডেটা টাইপের একাধিক মান ক্রমিকভাবে সংরক্ষণের জন্য **Array** ব্যবহৃত হয়। ইনডেক্স `0` থেকে শুরু হয়।

#### ১. এক-মাত্রিক অ্যারে (1D Array):
```java
int[] marks = {80, 85, 90, 75};
for (int i = 0; i < marks.length; i++) {
    System.out.println(marks[i]);
}
```

#### ২. দ্বি-মাত্রিক অ্যারে (2D Array / Matrix):
```java
int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6}
};
System.out.println(matrix[1][2]); // Output: 6
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. `while` এবং `do-while` লুপের মধ্যে মূল পার্থক্য কী?
2. `switch-case` স্টেটমেন্টে `break` না দিলে কী ঘটে?
3. ৩×৩ ম্যাট্রিক্স যোগ করার জন্য 2D অ্যারে ব্যবহার করে একটি জাভা প্রোগ্রাম লেখো।

---

# অধ্যায় ৪: ক্লাস, অবজেক্ট, মেথড ও কনস্ট্রাক্টর
## (Classes, Objects, Methods and Constructors)

### ৪.১ ক্লাস, অবজেক্ট ও `this` কিওয়ার্ড
* **ক্লাস (Class):** অবজেক্ট তৈরির নকশা (Template), যাতে ফিল্ড (Variables) ও মেথড (Methods) থাকে।
* **অবজেক্ট (Object):** `new` কিওয়ার্ড ব্যবহার করে ক্লাস থেকে মেমোরিতে (Heap) তৈরি করা বাস্তব ইনস্ট্যান্স।
* **`this` কিওয়ার্ড:** বর্তমান অবজেক্টকে নির্দেশ করে (ইনস্ট্যান্স ভেরিয়েবল ও লোকাল প্যারামিটারের নাম এক হলে পার্থক্য করতে ব্যবহৃত হয়)।

![Class Object and Heap Memory](figures/fig-05-class-object-heap-memory.svg)

---

### ৪.২ মেথড ওভারলোডিং ও কনস্ট্রাক্টর (Overloading & Constructors)
1. **মেথড ওভারলোডিং (Method Overloading — Compile-time Polymorphism):** একই ক্লাসে **একই নামের** একাধিক মেথড থাকা, যাদের প্যারামিটারের সংখ্যা বা টাইপ ভিন্ন।
2. **কনস্ট্রাক্টর (Constructor):** ক্লাসের নামের সমান নামের বিশেষ মেথড, যার কোনো রিটার্ন টাইপ (`void`-ও না) থাকে না। অবজেক্ট তৈরির সময় স্বয়ংক্রিয়ভাবে কল হয়।
   * **Default Constructor** (প্যারামিটারহীন) এবং **Parameterized Constructor** (প্যারামিটারযুক্ত)।

```java
class Box {
    double width, height;

    Box() { width = height = 1.0; }                  // Default Constructor
    Box(double w, double h) { this.width = w; this.height = h; } // Overloaded

    double area() { return width * height; }
}
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. ক্লাস ও অবজেক্টের মধ্যে পার্থক্য উদাহরণসহ লেখো।
2. কনস্ট্রাক্টরের ৩টি বৈশিষ্ট্য লেখো। সাধারণ মেথডের সাথে এর পার্থক্য কী?
3. মেথড ওভারলোডিংয়ের একটি জাভা প্রোগ্রাম লেখো।

---

# অধ্যায় ৫: ইনহেরিট্যান্স ও পলিমরফিজম
## (Inheritance, Polymorphism, Abstract Class and Final)

### ৫.১ ইনহেরিট্যান্স (`extends`) ও `super` কিওয়ার্ড
একটি ক্লাস (Subclass / Child) যখন **`extends`** কিওয়ার্ড ব্যবহার করে অন্য একটি ক্লাসের (Superclass / Parent) বৈশিষ্ট্য ও মেথড উত্তরাধিকার সূত্রে পায়, তখন তাকে **ইনহেরিট্যান্স** বলে।
* **প্রকারভেদ (ক্লাসের ক্ষেত্রে):** Single, Multilevel এবং Hierarchical। *(নোট: জাভায় ক্লাস দিয়ে Multiple Inheritance সরাসরি সমর্থিত নয়, এর জন্য Interface ব্যবহৃত হয়।)*
* **`super` কিওয়ার্ড:** প্যারেন্ট ক্লাসের কনস্ট্রাক্টর (`super()`), মেথড বা ভেরিয়েবল কল করতে ব্যবহৃত হয়।

![Java Inheritance and Polymorphism](figures/fig-06-java-inheritance-and-polymorphism.svg)

---

### ৫.২ মেথড ওভাররাইডিং ও ডাইনামিক মেথড ডিসপ্যাচ
প্যারেন্ট ক্লাসের কোনো মেথডকে চাইল্ড ক্লাসে **একই নাম ও একই প্যারামিটারসহ** পুনরায় লিখলে তাকে **মেথড ওভাররাইডিং (Method Overriding — Runtime Polymorphism)** বলে। প্যারেন্ট রেফারেন্সে চাইল্ড অবজেক্ট রেখে কল করলে রানটাইমে চাইল্ডের মেথড নির্বাহ হয় (**Dynamic Method Dispatch**)।

```java
class Shape {
    void draw() { System.out.println("Drawing Shape"); }
}
class Circle extends Shape {
    @Override
    void draw() { System.out.println("Drawing Circle"); }
}
```

---

### ৫.৩ `abstract` ক্লাস এবং `final` কিওয়ার্ড
* **`abstract` ক্লাস:** এমন ক্লাস যার অবজেক্ট তৈরি করা যায় না (`new` করা যায় না) এবং এতে বডি-বিহীন `abstract` মেথড থাকতে পারে।
* **`final` কিওয়ার্ড:**
  * `final` ভেরিয়েবল $\rightarrow$ ধ্রুবক (Constant, মান পরিবর্তন করা যায় না)।
  * `final` মেথড $\rightarrow$ ওভাররাইড করা যায় না।
  * `final` ক্লাস $\rightarrow$ ইনহেরিট (`extends`) করা যায় না।

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. মেথড ওভারলোডিং ও মেথড ওভাররাইডিংয়ের মধ্যে পার্থক্য লেখো।
2. জাভায় `super` ও `final` কিওয়ার্ডের ব্যবহার উদাহরণসহ লেখো।
3. `abstract` ক্লাস কী? এর অবজেক্ট তৈরি করা যায় কি?

---

# অধ্যায় ৬: প্যাকেজ, অ্যাক্সেস মডিফায়ার ও ইন্টারফেস
## (Packages, Access Modifiers and Interfaces)

### ৬.১ প্যাকেজ (Packages) ও অ্যাক্সেস মডিফায়ার
সম্পর্কিত ক্লাস ও ইন্টারফেসগুলোকে সুশৃঙ্খলভাবে সাজিয়ে রাখার ফোল্ডার বা নেমস্পেসকে **প্যাকেজ (Package)** বলে (যেমন: বিল্ট-ইন `java.util`, `java.io`, `java.lang`)।
* **কাস্টম প্যাকেজ:** ফাইলের শুরুতে `package mypack;` লিখে এবং `import mypack.*;` দিয়ে অন্য ক্লাসে ব্যবহার করা যায়।

**৪টি অ্যাক্সেস মডিফায়ার (Access Modifiers):**
1. `private`: কেবল একই ক্লাসের ভিতরে অ্যাক্সেসযোগ্য।
2. `default` (কোনো কিওয়ার্ড নেই): একই প্যাকেজের মধ্যে অ্যাক্সেসযোগ্য।
3. `protected`: একই প্যাকেজ এবং অন্য প্যাকেজের সাবক্লাসে অ্যাক্সেসযোগ্য।
4. `public`: যেকোনো স্থান থেকে অ্যাক্সেসযোগ্য।

![Packages, Access Modifiers and Interfaces](figures/fig-07-packages-access-modifiers-interfaces.svg)

---

### ৬.২ ইন্টারফেস (`interface`) ও মাল্টিপল ইনহেরিট্যান্স
**ইন্টারফেস** হলো ক্লাসের একটি সম্পূর্ণ অ্যাবস্ট্রাক্ট নকশা (Blueprint), যাতে কেবল অ্যাবস্ট্রাক্ট মেথড ও `public static final` ধ্রুবক থাকে। একটি ক্লাস **`implements`** কিওয়ার্ড ব্যবহার করে **একাধিক ইন্টারফেস** একসাথে বাস্তবায়ন করতে পারে—এভাবেই জাভায় **Multiple Inheritance** অর্জন করা হয়।

```java
interface Printable { void print(); }
interface Scannable { void scan(); }

class AllInOnePrinter implements Printable, Scannable {
    public void print() { System.out.println("Printing..."); }
    public void scan()  { System.out.println("Scanning..."); }
}
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. জাভার ৪টি অ্যাক্সেস মডিফায়ারের অ্যাক্সেস সীমা টেবিল আকারে লেখো।
2. ইন্টারফেস ও অ্যাবস্ট্রাক্ট ক্লাসের মধ্যে ৪টি পার্থক্য লেখো।
3. ইন্টারফেস ব্যবহার করে জাভায় কীভাবে মাল্টিপল ইনহেরিট্যান্স বাস্তবায়ন করা হয়? উদাহরণ দাও।

---

# অধ্যায় ৭: ব্যবহারিক ও বোর্ড মডেল প্রশ্নোত্তর
## (Practicals & BTEB Board Model Questions)

### ৭.১ ব্যবহারিক ল্যাব নির্দেশিকা (Practical Syllabus — 50 Marks)
১. JDK ইনস্টল, `PATH` সেটআপ এবং IntelliJ IDEA / NetBeans / Eclipse-এ প্রথম জাভা প্রোগ্রাম রান করা।
২. ডেটা টাইপ, অপারেটর ও `Scanner` ক্লাস দিয়ে ইউজার ইনপুট নেওয়া।
৩. `if-else`, `switch-case` এবং লুপ (`for`, `while`, `do-while`) দিয়ে ফ্যাক্টোরিয়াল, প্রাইম নম্বর ও ফিবোনাচ্চি ধারা প্রিন্ট করা।
৪. ১ডি ও ২ডি অ্যারে ব্যবহার করে দুটি ম্যাট্রিক্সের যোগফল নির্ণয়।
৫. ক্লাস, অবজেক্ট, কনস্ট্রাক্টর ও মেথড ওভারলোডিংয়ের প্রোগ্রাম।
৬. ইনহেরিট্যান্স (`extends`, `super`) ও মেথড ওভাররাইডিং প্রদর্শন।
৭. কাস্টম প্যাকেজ তৈরি এবং `interface` দিয়ে মাল্টিপল ইনহেরিট্যান্স বাস্তবায়ন।

![Java IDE Workflow and Lab Cycle](figures/fig-08-java-ide-workflow-and-lab.svg)

---

### ৭.২ বোর্ড পরীক্ষার মডেল প্রশ্নপত্র (পূর্ণমান: 60 | সময়: 3 ঘণ্টা)

#### **ক-বিভাগ: অতি-সংক্ষিপ্ত প্রশ্ন (১০ × ১ = ১০ নম্বর)**
১. জাভার জনক কে?
   * **উত্তর:** জেমস গসলিং (James Gosling)।
২. JVM-এর পূর্ণরূপ লেখো।
   * **উত্তর:** Java Virtual Machine।
৩. জাভা কম্পাইলার কোন ধরনের কোড তৈরি করে?
   * **উত্তর:** বাইটকোড (`.class` ফাইল)।
৪. জাভায় কয়টি প্রিমিটিভ ডেটা টাইপ আছে?
   * **উত্তর:** ৮টি।
৫. `boolean` ও `char` টাইপের ডিফল্ট/সাইজ মান কত?
   * **উত্তর:** `char` = 16-bit (2 bytes); `boolean` = 1-bit logical (`false` default)।
৬. কোন লুপ শর্ত মিথ্যা হলেও অন্তত একবার চলে?
   * **উত্তর:** `do-while` লুপ।
৭. অবজেক্ট তৈরি করতে কোন অপারেটর ব্যবহৃত হয়?
   * **উত্তর:** `new`।
৮. কনস্ট্রাক্টরের রিটার্ন টাইপ কী হয়?
   * **উত্তর:** কনস্ট্রাক্টরের কোনো রিটার্ন টাইপ থাকে না।
৯. ইনহেরিট্যান্সের জন্য কোন কিওয়ার্ড ব্যবহৃত হয়?
   * **উত্তর:** `extends`।
১০. ইন্টারফেস বাস্তবায়ন করতে কোন কিওয়ার্ড ব্যবহৃত হয়?
    * **উত্তর:** `implements`।

---

#### **খ-বিভাগ: সংক্ষিপ্ত প্রশ্ন (১০ × ২ = ২০ নম্বর)**
১. JDK, JRE এবং JVM-এর মধ্যে পার্থক্য লেখো।
২. Widening ও Narrowing টাইপ কাস্টিং উদাহরণসহ লেখো।
৩. `break` ও `continue` স্টেটমেন্টের কাজ উদাহরণসহ লেখো।
৪. `for` লুপ ব্যবহার করে ১ থেকে ৫০ পর্যন্ত জোড় সংখ্যার যোগফল নির্ণয়ের জাভা কোড লেখো।
৫. `this` ও `super` কিওয়ার্ডের কাজ লেখো।
৬. মেথড ওভারলোডিং কী? একটি উদাহরণ দাও।
৭. `abstract` ক্লাস ও `final` ক্লাসের মধ্যে পার্থক্য কী?
৮. প্যাকেজ কী? কাস্টম প্যাকেজ তৈরি ও ইমপোর্ট করার নিয়ম লেখো।
৯. `private` ও `protected` অ্যাক্সেস মডিফায়ারের পার্থক্য লেখো।
১০. ইন্টারফেসের ৩টি বৈশিষ্ট্য লেখো।

---

#### **গ-বিভাগ: রচনামূলক প্রশ্ন (৫ × ৬ = ৩০ নম্বর)**
১. জাভার বৈশিষ্ট্যসমূহ এবং JDK-JRE-JVM আর্কিটেকচার চিত্রসহ বর্ণনা করো।
২. জাভার ৮টি প্রিমিটিভ ডেটা টাইপ এবং কন্ট্রোল স্টেটমেন্ট (`if-else`, `switch`, `for`, `while`, `do-while`) উদাহরণসহ আলোচনা করো।
৩. ক্লাস, অবজেক্ট, কনস্ট্রাক্টর ওভারলোডিং এবং `this` কিওয়ার্ড ব্যবহার করে একটি পূর্ণাঙ্গ `Student` ক্লাসের জাভা প্রোগ্রাম লেখো।
৪. ইনহেরিট্যান্স ও পলিমরফিজম কী? মেথড ওভাররাইডিং ও ডাইনামিক মেথড ডিসপ্যাচ উদাহরণসহ ব্যাখ্যা করো।
৫. ইন্টারফেস ও অ্যাবস্ট্রাক্ট ক্লাসের তুলনা করো এবং দুটি ইন্টারফেস ব্যবহার করে মাল্টিপল ইনহেরিট্যান্সের একটি পূর্ণাঙ্গ জাভা প্রোগ্রাম লেখো।

---

