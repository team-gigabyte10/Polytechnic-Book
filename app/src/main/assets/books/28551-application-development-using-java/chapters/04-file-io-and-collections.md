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

![চিত্র ৪.১: জাভা I/O স্ট্রিম ও কালেকশন ফ্রেমওয়ার্ক হায়ারার্কি](../figures/fig-05-io-streams-and-collections.svg)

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
