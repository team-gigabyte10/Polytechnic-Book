# অধ্যায় ৩: কন্ট্রোল স্টেটমেন্ট ও অ্যারে
## (Control Statements and Arrays in Java)

### ৩.১ সিদ্ধান্ত গ্রহণ ও লুপ স্টেটমেন্ট (Branching & Loops)
* **সিদ্ধান্ত গ্রহণ:** `if`, `if-else`, `if-else-if` ল্যাডার এবং `switch-case`।
* **লুপ (Iteration):**
  1. `for` লুপ (Entry-controlled, নির্দিষ্ট সংখ্যক বার)।
  2. `while` লুপ (Entry-controlled, শর্তসাপেক্ষ)।
  3. `do-while` লুপ (Exit-controlled — শর্ত মিথ্যা হলেও অন্তত **১ বার** চলে)।
* **জাম্প স্টেটমেন্ট:** `break` (লুপ/সুইচ থেকে বের হয়), `continue` (বর্তমান ধাপ স্কিপ করে), `return`।

![Java Loops and 2D Array](../figures/fig-04-java-loops-and-2d-array.svg)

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
