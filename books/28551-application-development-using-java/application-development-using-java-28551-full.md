# অ্যাপ্লিকেশন ডেভেলপমেন্ট ইউজিং জাভা (Application Development Using Java)
**বিষয় কোড:** `28551` | **প্রবিধান:** ২০২২ (বাংলাদেশ কারিগরি শিক্ষা বোর্ড - BTEB)  
**বিভাগ:** কম্পিউটার সায়েন্স অ্যান্ড টেকনোলজি (CST — ৫ম সেমিস্টার)  
**T-P-C:** `2 - 3 - 3` (তত্ত্বীয় ২ ঘণ্টা, ব্যবহারিক ৩ ঘণ্টা, ক্রেডিট ৩)  
**মোট নম্বর:** ১৫০ (তত্ত্বীয় ১০০ [ধারাবাহিক ৪০ + ফাইনাল ৬০] + ব্যবহারিক ৫০ [ধারাবাহিক ২৫ + ফাইনাল ২৫])

---

## ১. বই পরিচিতি (Book Overview)
৪র্থ সেমিস্টারে `28541 Java Programming`-এর মৌলিক ধারণা অর্জনের পর, ৫ম সেমিস্টারে **`28551 Application Development Using Java`** বিষয়ের মাধ্যমে শিক্ষার্থীরা বাস্তবমুখী ডেস্কটপ ও ডেটাবেস-নির্ভর অ্যাপ্লিকেশন তৈরির পূর্ণাঙ্গ দক্ষতা অর্জন করে। এতে OOP-এর উন্নত প্রয়োগ, মাল্টিথ্রেডিং, ফাইল স্ট্রিম, কালেকশন ফ্রেমওয়ার্ক, Swing GUI এবং JDBC দিয়ে ডেটাবেস সংযোগ অন্তর্ভুক্ত রয়েছে।

![চিত্র ০.১: জাভা অ্যাপ্লিকেশন ডেভেলপমেন্ট (২৮৫৫১) সিলেবাস মানচিত্র](figures/fig-01-java-syllabus-map.svg)

---

## ২. নম্বর বণ্টন (Marks Distribution)

| মূল্যায়নের ধরন | উপাদান | নম্বর | পাস নম্বর |
| :--- | :--- | :---: | :---: |
| **তত্ত্বীয় ধারাবাহিক (TC)** | ক্লাস টেস্ট, অ্যাসাইনমেন্ট, কুইজ, মিড-টার্ম | ৪০ | ১৬ |
| **তত্ত্বীয় সমাপনী (TF)** | বোর্ড ফাইনাল পরীক্ষা | ৬০ | ২৪ |
| **ব্যবহারিক ধারাবাহিক (PC)** | ল্যাব ওয়ার্ক, জব শিট, প্রজেক্ট | ২৫ | ১০ |
| **ব্যবহারিক সমাপনী (PF)** | বোর্ড ব্যবহারিক পরীক্ষা ও ভাইভা | ২৫ | ১০ |
| **সর্বমোট** | — | **১৫০** | **ক্রেডিট: ৩** |

---

## ৩. অধ্যায়ভিত্তিক সূচিপত্র (Table of Contents)

1. **অধ্যায় ১:** জাভা আর্কিটেকচার, JVM ও মৌলিক সিনট্যাক্স (*Java Architecture & Basics*)
2. **অধ্যায় ২:** অবজেক্ট-ওরিয়েন্টেড প্রোগ্রামিং (*OOP: Classes, Inheritance & Interfaces*)
3. **অধ্যায় ৩:** এক্সসেপশন হ্যান্ডলিং ও মাল্টিথ্রেডিং (*Exception Handling & Multithreading*)
4. **অধ্যায় ৪:** ফাইল I/O ও কালেকশন ফ্রেমওয়ার্ক (*File I/O & Collections Framework*)
5. **অধ্যায় ৫:** সুইং (Swing) GUI ও ইভেন্ট হ্যান্ডলিং (*Swing GUI & Event Handling*)
6. **অধ্যায় ৬:** JDBC ও ডেটাবেস অ্যাপ্লিকেশন ডেভেলপমেন্ট (*JDBC & Database Apps*)
7. **অধ্যায় ৭:** ব্যবহারিক ল্যাব, প্রজেক্ট ও মডেল প্রশ্নাবলি (*Practicals & Model Questions*)

---

# অধ্যায় ১: জাভা আর্কিটেকচার, JVM ও মৌলিক সিনট্যাক্স (Java Architecture & Basics)

## ১.১ জাভা প্ল্যাটফর্মের বৈশিষ্ট্য ও WORA নীতি
**জাভা (Java)** হলো সান মাইক্রোসিস্টেমস (বর্তমানে Oracle) কর্তৃক ১৯৯৫ সালে প্রবর্তিত একটি প্ল্যাটফর্ম-স্বাধীন, অবজেক্ট-ওরিয়েন্টেড প্রোগ্রামিং ভাষা। এর মূল নীতি হলো **WORA (Write Once, Run Anywhere)** — অর্থাৎ একবার কোড লিখে কম্পাইল করলে তা Windows, Linux বা macOS-এ থাকা যেকোনো JVM-এ রান করা যায়।

## ১.২ JDK, JRE এবং JVM এর পার্থক্য
1. **JVM (Java Virtual Machine):** এটি একটি অ্যাবস্ট্রাক্ট মেশিন যা কম্পাইল করা **বাইটকোড (`.class` ফাইল)**-কে নির্দিষ্ট অপারেটিং সিস্টেমের মেশিন কোডে রূপান্তর করে রান করে। JVM-ই জাভাকে প্ল্যাটফর্ম-স্বাধীন করে।
2. **JRE (Java Runtime Environment):** `JRE = JVM + Core Class Libraries`। কেবল জাভা প্রোগ্রাম রান করার জন্য JRE যথেষ্ট।
3. **JDK (Java Development Kit):** `JDK = JRE + Development Tools (javac, java, javadoc, jar)`। জাভা অ্যাপ্লিকেশন ডেভেলপ ও কম্পাইল করার জন্য JDK প্রয়োজন।

![চিত্র ১.১: জাভা কম্পাইলেশন প্রক্রিয়া ও JDK-JRE-JVM আর্কিটেকচার](figures/fig-02-jvm-jdk-jre-architecture.svg)

---

## ১.৩ ডেটা টাইপ, ভেরিয়েবল ও কন্ট্রোল স্টেটমেন্ট
- **প্রিমিটিভ ডেটা টাইপ (Primitive Data Types — ৮টি):** `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`।
- **নন-প্রিমিটিভ (Reference Types):** `String`, `Array`, `Class`, `Interface`।

```java
public class AppIntro {
    public static void main(String[] args) {
        String course = "28551 Java App Dev";
        int semester = 5;
        System.out.println("Course: " + course + " | Semester: " + semester);
    }
}
```

---

## অনুশীলনী (Questions)
1. জাভাকে প্ল্যাটফর্ম-স্বাধীন ভাষা বলা হয় কেন? WORA নীতিটি ব্যাখ্যা করো।
2. `JDK`, `JRE` ও `JVM`-এর মধ্যে সম্পর্ক ও পার্থক্য চিত্রসহ লেখো।
3. `.java` সোর্স ফাইল থেকে আউটপুট পাওয়া পর্যন্ত কম্পাইলেশন ধাপগুলো লেখো।

---

# অধ্যায় ২: অবজেক্ট-ওরিয়েন্টেড প্রোগ্রামিং (OOP: Classes, Inheritance & Interfaces)

## ২.১ ক্লাস, অবজেক্ট ও কনস্ট্রাক্টর
- **ক্লাস (Class):** এটি একটি ব্লু-প্রিন্ট বা টেমপ্লেট যা ডেটা (Fields) ও আচরণ (Methods) ধারণ করে।
- **অবজেক্ট (Object):** ক্লাসের বাস্তব উদাহরণ বা ইনস্ট্যান্স (`new` কীওয়ার্ড দিয়ে তৈরি হয়)।
- **কনস্ট্রাক্টর (Constructor):** ক্লাসের নামের সমান নামবিশিষ্ট বিশেষ মেথড, যা অবজেক্ট তৈরির সময় স্বয়ংক্রিয়ভাবে কল হয় এবং কোনো রিটার্ন টাইপ থাকে না।

## ২.২ OOP-এর ৪টি মূল স্তম্ভ (Four Pillars of OOP)
1. **এনক্যাপসুলেশন (Encapsulation):** ডেটা (`private` ফিল্ড) ও মেথডকে একত্রে একটি ক্লাসে আবদ্ধ রাখা এবং `getter`/`setter` দিয়ে অ্যাক্সেস নিয়ন্ত্রণ করা।
2. **ইনহেরিটেন্স (Inheritance):** `extends` কীওয়ার্ড ব্যবহার করে একটি সাবক্লাস (Subclass) প্যারেন্ট ক্লাসের (Superclass) বৈশিষ্ট্য অর্জন করে। এতে কোডের পুনঃব্যবহারযোগ্যতা (Reusability) বাড়ে।
3. **পলিমরফিজম (Polymorphism):** একই নামের মেথডের ভিন্ন ভিন্ন আচরণ —
   - **Compile-time (Method Overloading):** একই ক্লাসে একই নামে ভিন্ন প্যারামিটারের মেথড।
   - **Runtime (Method Overriding):** সাবক্লাসে প্যারেন্ট ক্লাসের মেথডকে `@Override` করে নতুনভাবে লেখা।
4. **অ্যাবস্ট্রাকশন (Abstraction):** অভ্যন্তরীণ জটিলতা লুকিয়ে রেখে কেবল প্রয়োজনীয় কার্যকারিতা প্রদর্শন (`abstract class` ও `interface`)।

![চিত্র ২.১: জাভা OOP-এর ৪টি স্তম্ভ ও ইন্টারফেস কাঠামো](figures/fig-03-java-oop-pillars.svg)

---

## ২.৩ অ্যাবস্ট্রাক্ট ক্লাস বনাম ইন্টারফেস (Abstract Class vs Interface)
- **Abstract Class:** `abstract` এবং সাধারণ (concrete) উভয় মেথড থাকতে পারে; একটি ক্লাস কেবল **একটি** অ্যাবস্ট্রাক্ট ক্লাসকে `extends` করতে পারে।
- **Interface:** এটি সম্পূর্ণ অ্যাবস্ট্রাকশনের জন্য ব্যবহৃত হয় (`implements` কীওয়ার্ড)। জাভাতে **মাল্টিপল ইনহেরিটেন্স (Multiple Inheritance)** অর্জনের জন্য ইন্টারফেস ব্যবহার করা হয়।

```java
interface Printable {
    void printReceipt();
}

class Invoice implements Printable {
    @Override
    public void printReceipt() {
        System.out.println("Printing Invoice Receipt...");
    }
}
```

---

## অনুশীলনী (Questions)
1. Method Overloading ও Method Overriding-এর মধ্যে পার্থক্য উদাহরণসহ লেখো।
2. জাভাতে `interface` কেন ব্যবহার করা হয়? Abstract Class-এর সাথে এর পার্থক্য কী?
3. `super` এবং `this` কীওয়ার্ডের ব্যবহার লেখো।

---

# অধ্যায় ৩: এক্সসেপশন হ্যান্ডলিং ও মাল্টিথ্রেডিং (Exception Handling & Multithreading)

## ৩.১ এক্সসেপশন হ্যান্ডলিং (Exception Handling)
প্রোগ্রাম চলাকালীন অনাকাঙ্ক্ষিত ত্রুটি (Runtime Error) ঘটলে প্রোগ্রাম যেন হঠাৎ ক্র্যাশ না করে স্বাভাবিক প্রবাহ বজায় রাখে, তার জন্য **এক্সসেপশন হ্যান্ডলিং** ব্যবহৃত হয়।

- **Checked Exception:** কম্পাইল-টাইমে পরীক্ষা হয় (যেমন: `IOException`, `SQLException`)।
- **Unchecked Exception:** রান-টাইমে ঘটে (যেমন: `ArithmeticException`, `NullPointerException`, `ArrayIndexOutOfBoundsException`)।

**৫টি প্রধান কীওয়ার্ড:** `try`, `catch`, `finally`, `throw`, `throws`।

```java
try {
    int result = 100 / 0;
} catch (ArithmeticException e) {
    System.out.println("শূন্য দিয়ে ভাগ করা যায় না: " + e.getMessage());
} finally {
    System.out.println("রিসোর্স ক্লোজ করা হলো (সর্বদা রান হয়)।");
}
```

![চিত্র ৩.১: এক্সসেপশন হায়ারার্কি ও থ্রেড লাইফসাইকেল](figures/fig-04-exception-and-thread-lifecycle.svg)

---

## ৩.২ মাল্টিথ্রেডিং ও থ্রেড লাইফসাইকেল (Multithreading)
একই প্রোগ্রামের ভেতর একাধিক ছোট কাজ (**Thread**) একসাথে সমান্তরালে (Concurrently) চালানোর প্রক্রিয়াকে **মাল্টিথ্রেডিং** বলে।
জাভাতে থ্রেড তৈরির ২টি উপায়:
1. **`Thread` ক্লাস `extends` করে** `run()` মেথড ওভাররাইড করা।
2. **`Runnable` ইন্টারফেস `implements` করে** (এটি বেশি সুপারিশকৃত কারণ এতে অন্য ক্লাস ইনহেরিট করা যায়)।

**থ্রেড লাইফসাইকেলের ৫টি ধাপ:** `New` -> `Runnable` -> `Running` -> `Blocked / Waiting` -> `Terminated`।

```java
class WorkerTask implements Runnable {
    public void run() {
        System.out.println("ব্যাকগ্রাউন্ড থ্রেড চলছে: " + Thread.currentThread().getName());
    }
}
// Thread t = new Thread(new WorkerTask()); t.start();
```

---

## অনুশীলনী (Questions)
1. Checked ও Unchecked Exception-এর মধ্যে পার্থক্য উদাহরণসহ লেখো।
2. `try-catch-finally` ব্লকের কাজ ব্যাখ্যা করো। `throw` ও `throws`-এর পার্থক্য কী?
3. থ্রেড লাইফসাইকেলের ধাপগুলো চিত্রসহ বর্ণনা করো।

---

# অধ্যায় ৪: ফাইল I/O ও কালেকশন ফ্রেমওয়ার্ক (File I/O & Collections Framework)

## ৪.১ জাভা ফাইল ইনপুট ও আউটপুট (Java I/O Streams)
জাভাতে `java.io` প্যাকেজের মাধ্যমে ফাইল পড়া ও লেখার কাজ **স্ট্রিম (Stream)**-এর সাহায্যে করা হয়:
- **Byte Streams:** `FileInputStream` ও `FileOutputStream` (ছবি, অডিও, বাইনারি ডেটার জন্য, ৮-বিট)।
- **Character Streams:** `FileReader`, `FileWriter`, `BufferedReader`, `BufferedWriter` (টেক্সট ফাইলের জন্য, ১৬-বিট Unicode)।

```java
try (BufferedWriter bw = new BufferedWriter(new FileWriter("notes.txt"))) {
    bw.write("BTEB CST 5th Semester - Java 28551");
}
```

![চিত্র ৪.১: জাভা I/O স্ট্রিম ও কালেকশন ফ্রেমওয়ার্ক হায়ারার্কি](figures/fig-05-io-streams-and-collections.svg)

---

## ৪.২ জাভা কালেকশন ফ্রেমওয়ার্ক (Collections Framework)
অ্যারের (Array) আকার নির্দিষ্ট (Fixed Size), কিন্তু **Collection Framework (`java.util`)** ডাইনামিক আকারের ডেটা সংরক্ষণ ও ম্যানিপুলেশনের জন্য ব্যবহৃত হয়:
1. **`List` (Ordered, Duplicates Allowed):** `ArrayList` (দ্রুত রিড), `LinkedList` (দ্রুত ইনসার্ট/ডিলিট)।
2. **`Set` (Unordered, Unique Elements Only):** `HashSet`, `TreeSet` (সর্টেড)।
3. **`Queue` (FIFO):** `PriorityQueue`, `LinkedList`।
4. **`Map` (Key-Value Pairs, Unique Keys):** `HashMap`, `TreeMap`।

```java
ArrayList<String> subjects = new ArrayList<>();
subjects.add("Java (28551)");
subjects.add("Web Dev-II (28552)");

HashMap<String, Integer> marks = new HashMap<>();
marks.put("Theory", 100);
marks.put("Practical", 50);
```

---

## অনুশীলনী (Questions)
1. Byte Stream ও Character Stream-এর মধ্যে পার্থক্য লেখো।
2. `ArrayList` এবং `HashSet`-এর মধ্যে প্রধান পার্থক্য কী কী?
3. `HashMap` ব্যবহার করে ছাত্রের রোল ও নাম সংরক্ষণের একটি জাভা প্রোগ্রাম লেখো।

---

# অধ্যায় ৫: সুইং (Swing) GUI ও ইভেন্ট হ্যান্ডলিং (Swing GUI & Event Handling)

## ৫.১ AWT বনাম Swing (Desktop GUI)
- **AWT (Abstract Window Toolkit):** হেভিওয়েট (Heavyweight) ও অপারেটিং সিস্টেম-নির্ভর।
- **Swing (`javax.swing`):** লাইটওয়েট (Lightweight), প্ল্যাটফর্ম-স্বাধীন এবং MVC (Model-View-Controller) আর্কিটেকচার সমর্থিত। Swing কম্পোনেন্টগুলোর নামের শুরুতে `J` থাকে।

**প্রধান Swing কম্পোনেন্টসমূহ:**
- **কন্টেইনার:** `JFrame` (মূল উইন্ডো), `JPanel`, `JDialog`।
- **কন্ট্রোলস:** `JLabel`, `JTextField`, `JPasswordField`, `JButton`, `JCheckBox`, `JRadioButton`, `JComboBox`, `JTable`।

![চিত্র ৫.১: সুইং GUI কম্পোনেন্ট ও ডেলিগেশন ইভেন্ট মডেল](figures/fig-06-swing-gui-event-model.svg)

---

## ৫.২ লেআউট ম্যানেজার ও ডেলিগেশন ইভেন্ট মডেল
- **Layout Managers:** `FlowLayout`, `BorderLayout` (North, South, East, West, Center), `GridLayout`।
- **Event Handling:** ইউজার যখন বাটনে ক্লিক করে (**Event Source**), তখন একটি **Event Object** (`ActionEvent`) তৈরি হয় এবং তা নিবন্ধিত **Event Listener** (`ActionListener`)-এর `actionPerformed()` মেথডে পাঠানো হয়।

```java
JFrame frame = new JFrame("Login App");
JButton btn = new JButton("Submit");
btn.addActionListener(e -> System.out.println("Button Clicked!"));
frame.add(btn);
frame.setSize(300, 200);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setVisible(true);
```

---

## অনুশীলনী (Questions)
1. AWT এবং Swing-এর মধ্যে ৪টি পার্থক্য লেখো।
2. `BorderLayout` এবং `GridLayout`-এর কাজ ব্যাখ্যা করো।
3. `ActionListener` ব্যবহার করে একটি বাটন ক্লিক ইভেন্ট হ্যান্ডলিং প্রোগ্রাম লেখো।

---

# অধ্যায় ৬: JDBC ও ডেটাবেস অ্যাপ্লিকেশন ডেভেলপমেন্ট (JDBC & Database Apps)

## ৬.১ JDBC কী ও এর আর্কিটেকচার
**JDBC (Java Database Connectivity)** হলো জাভার একটি স্ট্যান্ডার্ড API (`java.sql`), যা জাভা অ্যাপ্লিকেশনকে MySQL, PostgreSQL, Oracle বা SQLite ডেটাবেসের সাথে সংযুক্ত করে SQL কুয়েরি চালানোর সুবিধা দেয়।

**JDBC-এর প্রধান ইন্টারফেস ও ক্লাস:**
1. `DriverManager` — ডেটাবেস ড্রাইভার লোড ও কানেকশন তৈরি করে।
2. `Connection` — ডেটাবেসের সাথে সেশন স্থাপন করে।
3. `Statement` / `PreparedStatement` — SQL কুয়েরি (`SELECT`, `INSERT`, `UPDATE`, `DELETE`) চালায়। (`PreparedStatement` SQL Injection প্রতিরোধ করে)।
4. `ResultSet` — `SELECT` কুয়েরি থেকে প্রাপ্ত টেবিলের ডেটা ধারণ করে।

![চিত্র ৬.১: JDBC আর্কিটেকচার ও ডেটাবেস সংযোগের ৫টি ধাপ](figures/fig-07-jdbc-architecture-flow.svg)

---

## ৬.২ JDBC কানেকশনের ৫টি ধাপ (5 Steps of JDBC)
1. ড্রাইভার রেজিস্টার করা (`Class.forName("com.mysql.cj.jdbc.Driver")`)
2. কানেকশন তৈরি (`DriverManager.getConnection(url, user, pass)`)
3. স্টেটমেন্ট তৈরি (`conn.prepareStatement(sql)`)
4. কুয়েরি এক্সিকিউট (`executeQuery()` / `executeUpdate()`)
5. কানেকশন বন্ধ (`conn.close()`)

```java
String url = "jdbc:mysql://localhost:3306/polytechnic_db";
try (Connection conn = DriverManager.getConnection(url, "root", "");
     PreparedStatement ps = conn.prepareStatement("INSERT INTO students(name, roll) VALUES(?, ?)")) {
    ps.setString(1, "Nayem");
    ps.setInt(2, 101);
    ps.executeUpdate();
}
```

---

## অনুশীলনী (Questions)
1. JDBC কী? এর মাধ্যমে ডেটাবেসে সংযোগ স্থাপনের ৫টি ধাপ লেখো।
2. `Statement` এবং `PreparedStatement`-এর মধ্যে পার্থক্য কী? কোনটি বেশি নিরাপদ এবং কেন?
3. `ResultSet`-এর কাজ কী? `executeQuery()` ও `executeUpdate()`-এর পার্থক্য লেখো।

---

# অধ্যায় ৭: ব্যবহারিক ল্যাব, প্রজেক্ট ও মডেল প্রশ্নাবলি (Practicals & Model Questions)

## ৭.১ নির্ধারিত ব্যবহারিক ল্যাবসমূহ (Practicals — ৫০ নম্বর)
1. **Lab 1:** JDK ও IDE (NetBeans/IntelliJ/VS Code) সেটআপ এবং কমান্ড-লাইন থেকে জাভা প্রোগ্রাম কম্পাইল ও রান করা।
2. **Lab 2:** ক্লাস, অবজেক্ট, কনস্ট্রাক্টর, ইনহেরিটেন্স এবং ইন্টারফেস ব্যবহার করে OOP প্রোগ্রাম তৈরি।
3. **Lab 3:** কাস্টম এক্সসেপশন (`try-catch-finally`) ও `Runnable` দিয়ে মাল্টিথ্রেডিং অ্যাপ্লিকেশন তৈরি।
4. **Lab 4:** `BufferedReader`/`BufferedWriter` দিয়ে ফাইল হ্যান্ডলিং এবং `ArrayList`/`HashMap` দিয়ে ডেটা ম্যানেজমেন্ট।
5. **Lab 5:** Java Swing (`JFrame`, `JTextField`, `JButton`, `JTable`) ব্যবহার করে ক্যালকুলেটর বা লগইন ফর্ম তৈরি।
6. **Lab 6 (Mini Project):** Swing + MySQL (JDBC) ব্যবহার করে পূর্ণাঙ্গ **Student Management / Library Management CRUD Application** তৈরি।

![চিত্র ৭.১: জাভা ল্যাব ও CRUD প্রজেক্ট ডেভেলপমেন্ট পাইপলাইন](figures/fig-08-java-lab-and-project-pipeline.svg)

---

## ৭.২ BTEB বোর্ড ফাইনাল পরীক্ষার মডেল প্রশ্ন (৬০ নম্বর)

### ক. অতি সংক্ষিপ্ত প্রশ্ন (১ × ১০ = ১০ নম্বর)
1. WORA-এর পূর্ণরূপ কী? *(উত্তর: Write Once, Run Anywhere)*
2. জাভা সোর্স কোড কম্পাইল করলে কোন ফাইল তৈরি হয়? *(উত্তর: `.class` বাইটকোড ফাইল)*
3. জাভাতে মাল্টিপল ইনহেরিটেন্স কীভাবে বাস্তবায়ন করা হয়? *(উত্তর: `interface`-এর মাধ্যমে)*
4. `try` ব্লকের পর কোন ব্লক সর্বদা এক্সিকিউট হয়? *(উত্তর: `finally`)*
5. `ResultSet` কোন প্যাকেজের অন্তর্গত? *(উত্তর: `java.sql`)*

### খ. সংক্ষিপ্ত প্রশ্ন (২ × ১০ = ২০ নম্বর)
1. JDK, JRE ও JVM-এর মধ্যে সম্পর্ক লেখো।
2. Method Overloading ও Overriding-এর পার্থক্য লেখো।
3. Checked ও Unchecked Exception উদাহরণসহ লেখো।
4. `ArrayList` ও `HashMap`-এর ব্যবহার লেখো।
5. JDBC-তে `PreparedStatement` ব্যবহারের সুবিধা কী?

### গ. রচনামূলক প্রশ্ন (৬ × ৫ = ৩০ নম্বর)
1. জাভা OOP-এর চারটি স্তম্ভ উদাহরণসহ ব্যাখ্যা করো।
2. থ্রেড লাইফসাইকেল চিত্রসহ বর্ণনা করো এবং `Runnable` দিয়ে একটি থ্রেড প্রোগ্রাম লেখো।
3. Swing GUI ব্যবহার করে দুটি সংখ্যা যোগ করার একটি পূর্ণাঙ্গ উইন্ডো প্রোগ্রাম লেখো।
4. JDBC ব্যবহার করে ডেটাবেসে ডেটা `INSERT` ও `SELECT` করার ধাপগুলো কোডসহ লেখো।
5. ফাইল I/O স্ট্রিমের শ্রেণিবিভাগ চিত্রসহ আলোচনা করো।
