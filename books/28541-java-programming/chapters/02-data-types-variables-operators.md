# অধ্যায় ২: ডেটা টাইপ, ভেরিয়েবল ও অপারেটর
## (Data Types, Variables and Operators in Java)

### ২.১ জাভার ডেটা টাইপ (Primitive vs Non-Primitive)
জাভা একটি **Strongly Typed** ভাষা; অর্থাৎ প্রতিটি ভেরিয়েবল ব্যবহারের আগে তার ডেটা টাইপ ঘোষণা করতে হয়।
* **প্রিমিটিভ ডেটা টাইপ (৮টি):** `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`।
* **নন-প্রিমিটিভ ডেটা টাইপ:** `String`, `Array`, `Class`, `Interface`।

![Java Primitive Data Types](../figures/fig-03-java-primitive-data-types.svg)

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
