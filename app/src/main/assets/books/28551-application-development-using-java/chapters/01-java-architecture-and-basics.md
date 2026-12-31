# অধ্যায় ১: জাভা আর্কিটেকচার, JVM ও মৌলিক সিনট্যাক্স (Java Architecture & Basics)

## ১.১ জাভা প্ল্যাটফর্মের বৈশিষ্ট্য ও WORA নীতি
**জাভা (Java)** হলো সান মাইক্রোসিস্টেমস (বর্তমানে Oracle) কর্তৃক ১৯৯৫ সালে প্রবর্তিত একটি প্ল্যাটফর্ম-স্বাধীন, অবজেক্ট-ওরিয়েন্টেড প্রোগ্রামিং ভাষা। এর মূল নীতি হলো **WORA (Write Once, Run Anywhere)** — অর্থাৎ একবার কোড লিখে কম্পাইল করলে তা Windows, Linux বা macOS-এ থাকা যেকোনো JVM-এ রান করা যায়।

## ১.২ JDK, JRE এবং JVM এর পার্থক্য
1. **JVM (Java Virtual Machine):** এটি একটি অ্যাবস্ট্রাক্ট মেশিন যা কম্পাইল করা **বাইটকোড (`.class` ফাইল)**-কে নির্দিষ্ট অপারেটিং সিস্টেমের মেশিন কোডে রূপান্তর করে রান করে। JVM-ই জাভাকে প্ল্যাটফর্ম-স্বাধীন করে।
2. **JRE (Java Runtime Environment):** `JRE = JVM + Core Class Libraries`। কেবল জাভা প্রোগ্রাম রান করার জন্য JRE যথেষ্ট।
3. **JDK (Java Development Kit):** `JDK = JRE + Development Tools (javac, java, javadoc, jar)`। জাভা অ্যাপ্লিকেশন ডেভেলপ ও কম্পাইল করার জন্য JDK প্রয়োজন।

![চিত্র ১.১: জাভা কম্পাইলেশন প্রক্রিয়া ও JDK-JRE-JVM আর্কিটেকচার](../figures/fig-02-jvm-jdk-jre-architecture.svg)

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
