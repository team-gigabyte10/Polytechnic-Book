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

![JDK JRE JVM Architecture](../figures/fig-02-jdk-jre-jvm-architecture.svg)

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
