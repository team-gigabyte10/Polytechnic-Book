# অধ্যায় ৩: SQL কুয়েরি, জয়েন, ভিউ ও PL/SQL (SQL Queries, Joins, Views & PL/SQL)

## শিখনফল (Learning Outcomes)
এই অধ্যায় পাঠ শেষে শিক্ষার্থীরা:
1. SQL-এর ডেটা টাইপ, অপারেটর, `WHERE`, `ORDER BY`, `GROUP BY` ও `HAVING` ক্লজ সঠিকভাবে ব্যবহার করতে পারবে।
2. SQL অ্যাগ্রিগেট ফাংশন (`COUNT`, `SUM`, `AVG`, `MAX`, `MIN`) ও নেস্টেড সাবকুয়েরি (Subquery) লিখতে পারবে।
3. একাধিক টেবিল থেকে তথ্য আনতে `INNER JOIN`, `LEFT JOIN`, `RIGHT JOIN` ও `FULL OUTER JOIN` প্রয়োগ করতে পারবে।
4. ডেটাবেসে `VIEW` এবং `INDEX` তৈরি ও এদের ব্যবহারিক গুরুত্ব ব্যাখ্যা করতে পারবে।
5. PL/SQL ব্লক, Stored Procedure ও Trigger-এর মৌলিক ধারণা ও উদাহরণ লিখতে পারবে।

---

## ৩.১ SQL পরিচিতি, ডেটা টাইপ ও অপারেটর
**SQL (Structured Query Language)** হলো রিলেশনাল ডেটাবেস পরিচালনার আন্তর্জাতিক মানদণ্ড (ANSI/ISO Standard)।

### প্রধান SQL ডেটা টাইপ (Data Types):
- **সংখ্যাবাচক (Numeric):** `INT` (পূর্ণসংখ্যা), `BIGINT`, `DECIMAL(10, 2)` বা `NUMERIC` (দশমিক/টাকার হিসাব), `FLOAT`/`DOUBLE`।
- **বর্ণবাচক (String):** `CHAR(n)` (নির্দিষ্ট দৈর্ঘ্য), `VARCHAR(n)` (পরিবর্তনশীল দৈর্ঘ্য — বেশি সাশ্রয়ী), `TEXT` (দীর্ঘ লেখা)।
- **তারিখ ও সময় (Date/Time):** `DATE` (`YYYY-MM-DD`), `TIME`, `DATETIME`, `TIMESTAMP`।

### SQL অপারেটর ও ফিল্টারিং:
- **তুলনামূলক (Comparison):** `=`, `!=` বা `<>`, `>`, `<`, `>=`, `<=`।
- **যৌক্তিক (Logical):** `AND`, `OR`, `NOT`।
- **বিশেষ অপারেটর:** `BETWEEN ... AND ...` (পরিসীমা), `IN (...)` (তালিকা ম্যাচিং), `LIKE` (`%` ও `_` ওয়াইল্ডকার্ড দিয়ে প্যাটার্ন সার্চ), `IS NULL`।

```sql
-- প্যাটার্ন ও পরিসীমা অনুসন্ধান
SELECT roll, name, cgpa
FROM students
WHERE dept = 'CST' AND cgpa BETWEEN 3.50 AND 4.00 AND name LIKE 'N%'
ORDER BY cgpa DESC;
```

---

## ৩.২ অ্যাগ্রিগেট ফাংশন, GROUP BY ও সাবকুয়েরি (Aggregates & Subqueries)
একাধিক সারির ওপর গাণিতিক হিসাব করে একটি একক ফলাফল পাওয়ার জন্য **Aggregate Functions** ব্যবহৃত হয়:
- `COUNT(*)` — মোট সারির সংখ্যা গণনা করে।
- `SUM(column)` — কলামের মানগুলোর যোগফল বের করে।
- `AVG(column)` — গড় মান নির্ণয় করে।
- `MAX(column)` ও `MIN(column)` — সর্বোচ্চ ও সর্বনিম্ন মান বের করে।

### `WHERE` বনাম `HAVING`:
- **`WHERE` ক্লজ** গ্রুপিংয়ের *আগে* একক সারি (Row) ফিল্টার করে (এতে অ্যাগ্রিগেট ফাংশন ব্যবহার করা যায় না)।
- **`HAVING` ক্লজ** `GROUP BY`-এর *পরে* তৈরি হওয়া গ্রুপগুলোকে ফিল্টার করে।

```sql
-- প্রতিটি বিভাগের গড় CGPA বের করা যেখানে কমপক্ষে ১০ জন ছাত্র আছে
SELECT dept, COUNT(*) AS total_students, AVG(cgpa) AS avg_cgpa
FROM students
GROUP BY dept
HAVING COUNT(*) >= 10;
```

### সাবকুয়েরি (Subquery / Nested Query):
একটি SQL কুয়েরির `WHERE` বা `FROM` অংশের ভেতর আরেকটি `SELECT` কুয়েরি লেখা হলে তাকে **Subquery** বলে।
```sql
-- গড় CGPA-এর চেয়ে বেশি নম্বর পাওয়া ছাত্রদের তালিকা
SELECT name, cgpa
FROM students
WHERE cgpa > (SELECT AVG(cgpa) FROM students);
```

---

## ৩.৩ SQL জয়েন (SQL Joins)
রিলেশনাল ডেটাবেসে তথ্য বিভিন্ন টেবিলে বিভক্ত থাকে। সাধারণ কলাম (যেমন `Primary Key` ও `Foreign Key`)-এর মাধ্যমে একাধিক টেবিলকে একত্রিত করে তথ্য আনার প্রক্রিয়াকে **JOIN** বলে।

1. **INNER JOIN:** উভয় টেবিলে শর্ত অনুযায়ী মিল থাকা (Matching) রেকর্ডগুলো কেবল প্রদর্শিত হয়।
2. **LEFT (OUTER) JOIN:** বাম টেবিলের (Left Table) **সব রেকর্ড** এবং ডান টেবিলের শুধু মিল থাকা রেকর্ড দেখায় (মিল না থাকলে ডান পাশে `NULL` আসে)।
3. **RIGHT (OUTER) JOIN:** ডান টেবিলের (Right Table) **সব রেকর্ড** এবং বাম টেবিলের মিল থাকা রেকর্ড দেখায়।
4. **FULL OUTER JOIN:** উভয় টেবিলের সব রেকর্ড দেখায় (মিল না থাকলে `NULL` বসে)।
5. **SELF JOIN:** একই টেবিলকে নিজের সাথে জয়েন করা (যেমন: কর্মচারীর ম্যানেজারের নাম বের করা)।

```sql
SELECT s.roll, s.name, d.dept_name
FROM students s
INNER JOIN departments d ON s.dept_id = d.dept_id
WHERE s.semester = 6;
```

![চিত্র ৩.১: SQL Joins (Venn Diagrams) ও PL/SQL ব্লক কাঠামো](../figures/fig-04-sql-joins-and-commands.svg)

**চিত্রের ব্যাখ্যা:** উপরের [চিত্র ৩.১](../figures/fig-04-sql-joins-and-commands.svg)-এর উপরের অংশে ভেন ডায়াগ্রামের মাধ্যমে ৪টি SQL Join (`INNER`, `LEFT`, `RIGHT`, `FULL OUTER`) দেখানো হয়েছে এবং নিচের অংশে Views, Indexes, Aggregate ফাংশন ও PL/SQL-এর মূল বৈশিষ্ট্যগুলো প্রদর্শিত হয়েছে।

---

## ৩.৪ ভিউ, ইনডেক্স ও PL/SQL (Views, Indexes, Procedures & Triggers)
- **ভিউ (View):** এটি এক বা একাধিক টেবিলের `SELECT` কুয়েরির ওপর ভিত্তি করে তৈরি একটি **ভার্চুয়াল টেবিল (Virtual Table)**। ভিউ নিজে কোনো ডেটা সংরক্ষণ করে না; বরং নিরাপত্তা বাড়াতে (সংবেদনশীল কলাম লুকানো) এবং জটিল কুয়েরি সহজ করতে ব্যবহৃত হয়।
  ```sql
  CREATE VIEW cst_top_students AS
  SELECT roll, name, cgpa FROM students WHERE dept = 'CST' AND cgpa >= 3.75;
  ```
- **ইনডেক্স (Index):** বইয়ের সূচিপত্রের মতো ডেটাবেস টেবিলের কলামের ওপর **B-Tree** স্ট্রাকচার তৈরি করে, যাতে `SELECT` ও `WHERE` সার্চিং হাজার গুণ দ্রুত হয়। তবে অতিরিক্ত ইনডেক্স `INSERT`/`UPDATE`-এর গতি কিছুটা কমায়।
  ```sql
  CREATE INDEX idx_student_roll ON students(roll);
  ```

### PL/SQL (Procedural Language/SQL), Stored Procedure ও Trigger:
সাধারণ SQL-এ `if-else` বা লুপ থাকে না। **PL/SQL** (Oracle/PostgreSQL) SQL-এর সাথে প্রসিডিউরাল প্রোগ্রামিং ক্ষমতা যুক্ত করে। এর ৩টি অংশ থাকে: `DECLARE` (ঐচ্ছিক), `BEGIN ... END;` (বাধ্যতামূলক) এবং `EXCEPTION` (ঐচ্ছিক)।
- **Stored Procedure:** ডেটাবেসে সংরক্ষিত পুনঃব্যবহারযোগ্য কোড ব্লক যা প্যারামিটার গ্রহণ করে বারবার কল করা যায়।
- **Trigger (ট্রিগার):** কোনো টেবিলে `INSERT`, `UPDATE` বা `DELETE` ইভেন্ট ঘটার আগে (`BEFORE`) বা পরে (`AFTER`) স্বয়ংক্রিয়ভাবে কার্যকর হওয়া বিশেষ কোড ব্লক (যেমন: বেতন পরিবর্তনের অডিট লগ সংরক্ষণ)।

---

## অধ্যায়ের সারসংক্ষেপ (Key Takeaways)
- `WHERE` একক সারি ফিল্টার করে, আর `HAVING` `GROUP BY`-এর পর গ্রুপ ফিল্টার করে।
- চারটি প্রধান জয়েন (`INNER`, `LEFT`, `RIGHT`, `FULL OUTER`) একাধিক টেবিল থেকে সম্পর্কযুক্ত ডেটা সংগ্রহ করে।
- **View** ডেটার নিরাপত্তা ও সহজ অ্যাক্সেস দেয়, **Index** সার্চ গতি বাড়ায় এবং **Trigger** ডেটাবেস ইভেন্টে স্বয়ংক্রিয়ভাবে কাজ করে।

---

## অনুশীলনী — পূর্ণাঙ্গ প্রশ্ন ও উত্তর (Solved Exercise Q&A)

### ক. অতি সংক্ষিপ্ত প্রশ্ন ও উত্তর (Very Short Q&A)
**১. SQL-এর পূর্ণরূপ কী?**  
**উত্তর:** Structured Query Language।

**২. `CHAR` এবং `VARCHAR`-এর মধ্যে মূল পার্থক্য কী?**  
**উত্তর:** `CHAR` হলো Fixed-length (নির্দিষ্ট জায়গা নেয়), আর `VARCHAR` হলো Variable-length (যতটুকু লেখা হয় শুধু ততটুকু জায়গা নেয়)।

**৩. SQL-এ প্যাটার্ন ম্যাচিংয়ের জন্য কোন অপারেটর ও ওয়াইল্ডকার্ড ব্যবহৃত হয়?**  
**উত্তর:** `LIKE` অপারেটর এবং `%` (শূন্য বা একাধিক অক্ষর) ও `_` (একটি অক্ষর) ওয়াইল্ডকার্ড।

**৪. ৫টি SQL অ্যাগ্রিগেট ফাংশনের নাম লেখো।**  
**উত্তর:** `COUNT()`, `SUM()`, `AVG()`, `MAX()`, `MIN()`।

**৫. ভিউ (View) কী?**  
**উত্তর:** `SELECT` কুয়েরির ফলাফলের ওপর ভিত্তি করে তৈরি একটি ভার্চুয়াল টেবিল।

**৬. ইনডেক্স (Index) ব্যবহারের প্রধান সুবিধা কী?**  
**উত্তর:** `SELECT` কুয়েরির ডেটা অনুসন্ধানের (Searching) গতি বহুগুণ বৃদ্ধি করা।

**৭. কোন জয়েন উভয় টেবিল থেকে কেবল মিল থাকা রেকর্ড প্রদর্শন করে?**  
**উত্তর:** `INNER JOIN`।

**৮. PL/SQL ব্লকের বাধ্যতামূলক অংশ কোনটি?**  
**উত্তর:** `BEGIN ... END;` অংশ।

---

### খ. সংক্ষিপ্ত প্রশ্ন ও উত্তর (Short Q&A)

**১. `WHERE` এবং `HAVING` ক্লজের মধ্যে ৪টি পার্থক্য লেখো।**  
**উত্তর:**  
1. `WHERE` একক সারির (Row) ওপর শর্ত আরোপ করে; `HAVING` `GROUP BY`-এর পর গ্রুপের ওপর শর্ত আরোপ করে।
2. `WHERE` গ্রুপিংয়ের আগে কাজ করে; `HAVING` গ্রুপিংয়ের পরে কাজ করে।
3. `WHERE`-এ অ্যাগ্রিগেট ফাংশন (`SUM`, `COUNT`) সরাসরি ব্যবহার করা যায় না; `HAVING`-এ যায়।
4. `WHERE` `SELECT`, `UPDATE`, `DELETE` সব কুয়েরিতে ব্যবহার করা যায়; `HAVING` কেবল `SELECT`-এ ব্যবহৃত হয়।

**২. Subquery বলতে কী বোঝো? একটি উদাহরণ দাও।**  
**উত্তর:** একটি SQL কুয়েরির ভেতরে অবস্থিত আরেকটি SQL কুয়েরিকে Subquery বা Nested Query বলে। ভেতরের কুয়েরিটি আগে রান হয় এবং এর ফলাফল বাইরের কুয়েরিতে ইনপুট হিসেবে ব্যবহৃত হয়। যেমন: `SELECT name FROM employees WHERE salary > (SELECT AVG(salary) FROM employees);`।

**৩. View এবং সাধারণ Table-এর মধ্যে পার্থক্য লেখো।**  
**উত্তর:**  
- **Table:** এটি ডেটাবেসে ভৌতভাবে (Physically) প্রকৃত ডেটা সংরক্ষণ করে এবং স্টোরেজ জায়গা নেয়।
- **View:** এটি একটি লজিক্যাল বা ভার্চুয়াল টেবিল, যা নিজে ডেটা ধরে রাখে না বরং মূল টেবিলের `SELECT` কুয়েরি সংরক্ষণ করে। ভিউয়ের মাধ্যমে নিরাপত্তা ও জটিল কুয়েরি সহজ করা হয়।

**৪. Trigger কী? এটি কোথায় ব্যবহৃত হয়?**  
**উত্তর:** Trigger হলো এমন একটি Stored PL/SQL প্রোগ্রাম যা কোনো টেবিলে `INSERT`, `UPDATE` বা `DELETE` অপারেশন ঘটলে স্বয়ংক্রিয়ভাবে কার্যকর হয়। এটি অডিট লগ সংরক্ষণ, ডেটা ভ্যালিডেশন এবং ডেরাইভড কলাম স্বয়ংক্রিয়ভাবে আপডেট করতে ব্যবহৃত হয়।

**৫. `LEFT JOIN` এবং `RIGHT JOIN`-এর মধ্যে পার্থক্য লেখো।**  
**উত্তর:** `LEFT JOIN` বাম পাশের টেবিলের সব রেকর্ড এবং ডান পাশের টেবিলের কেবল মিল থাকা রেকর্ডগুলো আনে (মিল না থাকলে ডান পাশে `NULL` দেখায়)। অপরদিকে `RIGHT JOIN` ডান পাশের টেবিলের সব রেকর্ড এবং বাম পাশের মিল থাকা রেকর্ডগুলো আনে।

---

### গ. রচনামূলক প্রশ্ন ও উত্তর (Descriptive Q&A)

**১. SQL-এর বিভিন্ন প্রকার Join (INNER, LEFT, RIGHT, FULL OUTER) ভেন ডায়াগ্রাম ও SQL উদাহরণসহ বর্ণনা করো।**  
**উত্তর:**  
ধরি, আমাদের দুটি টেবিল আছে: `Students(id, name, dept_id)` এবং `Departments(dept_id, dept_name)`।
1. **INNER JOIN:** উভয় টেবিলে `dept_id` মিলে যাওয়া সারিগুলোই কেবল দেখাবে।  
   `SELECT s.name, d.dept_name FROM Students s INNER JOIN Departments d ON s.dept_id = d.dept_id;`
2. **LEFT JOIN:** `Students` (বাম) টেবিলের সব ছাত্র দেখাবে; কারো `dept_id` না থাকলে বা না মিললে `dept_name` হবে `NULL`।  
   `SELECT s.name, d.dept_name FROM Students s LEFT JOIN Departments d ON s.dept_id = d.dept_id;`
3. **RIGHT JOIN:** `Departments` (ডান) টেবিলের সব বিভাগ দেখাবে; কোনো বিভাগে ছাত্র না থাকলে ছাত্রের নাম হবে `NULL`।  
   `SELECT s.name, d.dept_name FROM Students s RIGHT JOIN Departments d ON s.dept_id = d.dept_id;`
4. **FULL OUTER JOIN:** উভয় টেবিলের সব ছাত্র ও সব বিভাগ দেখাবে। (চিত্র ৩.১-এর ভেন ডায়াগ্রাম দ্রষ্টব্য)।

**২. `Employees(emp_id, name, dept, salary)` টেবিলের ওপর নিচের SQL কুয়েরিগুলো লেখো:**  
**(ক) প্রতিটি বিভাগের গড় বেতন বের করো যেখানে গড় বেতন ৩০,০০০ টাকার বেশি।**  
**(খ) সর্বোচ্চ বেতন পাওয়া কর্মচারীর নাম ও বেতন বের করো।**  
**(গ) 'IT' বিভাগের কর্মচারীদের বেতন ১০% বৃদ্ধি করো।**  
**উত্তর:**  
- **(ক)** `SELECT dept, AVG(salary) AS avg_sal FROM Employees GROUP BY dept HAVING AVG(salary) > 30000;`
- **(খ)** `SELECT name, salary FROM Employees WHERE salary = (SELECT MAX(salary) FROM Employees);`
- **(গ)** `UPDATE Employees SET salary = salary * 1.10 WHERE dept = 'IT';`

**৩. PL/SQL ব্লকের কাঠামো বর্ণনা করো এবং Stored Procedure ও Trigger-এর সুবিধা লেখো।**  
**উত্তর:**  
PL/SQL-এর মৌলিক ব্লক ৪টি অংশে গঠিত:
```sql
DECLARE
   v_count INT;
BEGIN
   SELECT COUNT(*) INTO v_count FROM students;
   DBMS_OUTPUT.PUT_LINE('Total: ' || v_count);
EXCEPTION
   WHEN OTHERS THEN
      DBMS_OUTPUT.PUT_LINE('Error occurred');
END;
```
**Stored Procedure ও Trigger-এর সুবিধা:**
1. **পুনঃব্যবহারযোগ্যতা ও গতি:** একবার কম্পাইল হয়ে ডেটাবেসে থাকে বলে অ্যাপ্লিকেশন থেকে বারবার কল করলে নেটওয়ার্ক ট্রাফিক কমে ও দ্রুত চলে।
2. **কেন্দ্রীয় নিরাপত্তা ও অটোমেশন:** Trigger ব্যবহার করে যেকোনো পরিবর্তনের স্বয়ংক্রিয় অডিট লগ রাখা যায় এবং জটিল বিজনেস রুল সার্ভার-সাইডে নিরাপদে প্রয়োগ করা যায়।
