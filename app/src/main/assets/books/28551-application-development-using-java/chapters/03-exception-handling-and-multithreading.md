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

![চিত্র ৩.১: এক্সসেপশন হায়ারার্কি ও থ্রেড লাইফসাইকেল](../figures/fig-04-exception-and-thread-lifecycle.svg)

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
