# অধ্যায় ৭: ব্যবহারিক ল্যাব ও মডেল প্রশ্নাবলি (Practicals & Model Questions)

## শিখনফল (Learning Outcomes)
এই অধ্যায় পাঠ শেষে শিক্ষার্থীরা:
1. MySQL / PostgreSQL-এ বাস্তব ল্যাব জব (DDL, DML, Joins, Views, Triggers) সম্পূর্ণ SQL কোডসহ বাস্তবায়ন করতে পারবে।
2. একটি সম্পূর্ণ প্রজেক্টের (যেমন: Library Management System) ER মডেল থেকে 3NF নরমালাইজড টেবিল তৈরি করতে পারবে।
3. BTEB বোর্ড ফাইনাল পরীক্ষার (৬০ নম্বর) প্রশ্ন কাঠামো অনুযায়ী অতি সংক্ষিপ্ত, সংক্ষিপ্ত ও রচনামূলক প্রশ্নের পূর্ণাঙ্গ উত্তর দিতে পারবে।

---

## ৭.১ ব্যবহারিক ল্যাব ম্যানুয়াল (Practical Lab Jobs — ৫০ নম্বর)

### জব ০১: MySQL-এ ডেটাবেস, টেবিল ও Constraints তৈরি (DDL)
**উদ্দেশ্য:** একটি কলেজ ডেটাবেস তৈরি করে `departments` ও `students` টেবিলের মধ্যে `PRIMARY KEY` ও `FOREIGN KEY` সংযোগ স্থাপন।
```sql
CREATE DATABASE polytechnic_db;
USE polytechnic_db;

CREATE TABLE departments (
    dept_id INT PRIMARY KEY AUTO_INCREMENT,
    dept_code VARCHAR(10) UNIQUE NOT NULL,
    dept_name VARCHAR(100) NOT NULL
);

CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    roll INT UNIQUE NOT NULL,
    name VARCHAR(80) NOT NULL,
    semester INT CHECK (semester BETWEEN 1 AND 8),
    cgpa DECIMAL(3, 2) DEFAULT 0.00,
    dept_id INT,
    FOREIGN KEY (dept_id) REFERENCES departments(dept_id)
);
```

### জব ০২: DML, অ্যাগ্রিগেট ফাংশন ও `JOIN` কুয়েরি অনুশীলন
```sql
INSERT INTO departments (dept_code, dept_name) VALUES ('CST', 'Computer Science & Technology'), ('ET', 'Electrical Technology');
INSERT INTO students (roll, name, semester, cgpa, dept_id) VALUES (601001, 'Nayem', 6, 3.88, 1), (601002, 'Rafiq', 6, 3.65, 1);

-- INNER JOIN ও GROUP BY
SELECT d.dept_code, COUNT(s.student_id) AS total_students, AVG(s.cgpa) AS avg_cgpa
FROM departments d
LEFT JOIN students s ON d.dept_id = s.dept_id
GROUP BY d.dept_code;
```

### জব ০৩: View, Index এবং Audit Trigger তৈরি
```sql
-- ভিউ তৈরি
CREATE VIEW vw_cst_students AS
SELECT roll, name, cgpa FROM students WHERE dept_id = 1;

-- ইনডেক্স তৈরি
CREATE INDEX idx_roll ON students(roll);

-- অডিট লগ টেবিল ও ট্রিগার
CREATE TABLE student_audit (audit_id INT PRIMARY KEY AUTO_INCREMENT, roll INT, action_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP);

DELIMITER //
CREATE TRIGGER after_student_insert
AFTER INSERT ON students
FOR EACH ROW
BEGIN
    INSERT INTO student_audit (roll) VALUES (NEW.roll);
END //
DELIMITER ;
```

![চিত্র ৭.১: DBMS SQL ল্যাব ও বোর্ড পরীক্ষার প্রশ্নবিন্যাস](../figures/fig-08-dbms-lab-and-exam-blueprint.svg)

**চিত্রের ব্যাখ্যা:** উপরের [চিত্র ৭.১](../figures/fig-08-dbms-lab-and-exam-blueprint.svg)-এ ৫০ নম্বরের ব্যবহারিক ল্যাব জবসমূহ (DDL/DML, Joins, Views/Triggers ও ER-to-3NF মিনি প্রজেক্ট) এবং ৬০ নম্বরের BTEB বোর্ড ফাইনাল পরীক্ষার প্রশ্নবিন্যাস দেখানো হয়েছে।

---

## ৭.২ BTEB বোর্ড ফাইনাল পরীক্ষার পূর্ণাঙ্গ মডেল প্রশ্ন ও উত্তর (৬০ নম্বর)

### ক. অতি সংক্ষিপ্ত প্রশ্ন ও উত্তর (১ × ১০ = ১০ নম্বর)
1. **RDBMS-এর পূর্ণরূপ কী?** — *উত্তর:* Relational Database Management System।
2. **দুটি DCL কমান্ডের নাম লেখো।** — *উত্তর:* `GRANT` এবং `REVOKE`।
3. **ERD-তে Weak Entity কীভাবে আঁকা হয়?** — *উত্তর:* ডাবল আয়তক্ষেত্র (Double Rectangle) দিয়ে।
4. **রিলেশনাল অ্যালজেব্রায় Select ও Project-এর প্রতীক কী?** — *উত্তর:* $\sigma$ (সিগমা) এবং $\pi$ (পাই)।
5. **`LIKE` অপারেটরে যেকোনো সংখ্যক অক্ষরের জন্য কোন ওয়াইল্ডকার্ড বসে?** — *উত্তর:* `%`।
6. **কোন নরমাল ফর্মে Transitive Dependency দূর করা হয়?** — *উত্তর:* 3NF (Third Normal Form)।
7. **Primary Key কখনো `NULL` হতে পারে না—এটি কোন ইন্টিগ্রিটি?** — *উত্তর:* Entity Integrity।
8. **ACID-এর `A` ও `D` দ্বারা কী বোঝায়?** — *উত্তর:* `A` = Atomicity, `D` = Durability।
9. **RAID 5-এর জন্য ন্যূনতম কয়টি ডিস্ক লাগে?** — *উত্তর:* ৩টি ডিস্ক।
10. **কোনটি কেবল Read অপারেশনের জন্য লক দেয়?** — *উত্তর:* Shared Lock (S-Lock)।

---

### খ. সংক্ষিপ্ত প্রশ্ন ও উত্তর (২ × ১০ = ২০ নম্বর)
1. **Schema ও Instance-এর মধ্যে পার্থক্য লেখো।**  
   *উত্তর:* ডেটাবেসের মূল কাঠামো/নকশাকে Schema বলে (স্থির থাকে), আর নির্দিষ্ট মুহূর্তে থাকা প্রকৃত ডেটাকে Instance বলে (পরিবর্তনশীল)।
2. **Primary Key ও Foreign Key উদাহরণসহ লেখো।**  
   *উত্তর:* Primary Key টেবিলের রেকর্ডকে এককভাবে শনাক্ত করে (`Students.roll`), আর Foreign Key অন্য টেবিলের Primary Key-কে রেফারেন্স করে সম্পর্ক তৈরি করে (`Students.dept_id`)।
3. **`WHERE` ও `HAVING` ক্লজের পার্থক্য কী?**  
   *উত্তর:* `WHERE` গ্রুপিংয়ের আগে একক সারি ফিল্টার করে; `HAVING` `GROUP BY`-এর পর অ্যাগ্রিগেট গ্রুপ ফিল্টার করে।
4. **`INNER JOIN` ও `LEFT JOIN`-এর পার্থক্য লেখো।**  
   *উত্তর:* `INNER JOIN` শুধু উভয় টেবিলে মিলে যাওয়া সারি দেখায়; `LEFT JOIN` বাম টেবিলের সব সারি এবং ডান টেবিলের মিল থাকা সারি দেখায়।
5. **View ও Trigger-এর কাজ কী?**  
   *উত্তর:* View হলো নিরাপত্তার জন্য তৈরি ভার্চুয়াল টেবিল; Trigger হলো `INSERT`/`UPDATE`/`DELETE`-এ স্বয়ংক্রিয়ভাবে চলা কোড ব্লক।
6. **Partial Dependency ও Transitive Dependency কী?**  
   *উত্তর:* কম্পোজিট কী-এর আংশিক অংশের ওপর নির্ভরতা হলো Partial (2NF-এ দূর হয়), আর নন-কী-এর মাধ্যমে পরোক্ষ নির্ভরতা হলো Transitive (3NF-এ দূর হয়)।
7. **Entity ও Referential Integrity ব্যাখ্যা করো।**  
   *উত্তর:* Entity Integrity অনুযায়ী PK `NULL` হতে পারবে না; Referential Integrity অনুযায়ী FK অবশ্যই প্যারেন্ট PK-এর সাথে মিলতে হবে।
8. **Dirty Read ও Lost Update কী?**  
   *উত্তর:* `COMMIT`-এর আগে অস্থায়ী ডেটা পড়ে ফেলা হলো Dirty Read; আর দুটি কনকারেন্ট আপডেটে একটি হারিয়ে যাওয়া হলো Lost Update।
9. **RAID 1 ও RAID 5-এর মধ্যে পার্থক্য লেখো।**  
   *উত্তর:* RAID 1 সম্পূর্ণ মিররিং করে (৫০% স্টোরেজ ব্যবহার); RAID 5 ডিস্ট্রিবিউটেড প্যারিটি ব্যবহার করে (অধিক স্টোরেজ সাশ্রয়ী)।
10. **Distributed Database-এ Replication ও Fragmentation কী?**  
    *উত্তর:* একাধিক সার্ভারে ডেটার কপি রাখা হলো Replication, আর টেবিলকে সারি/কলামে ভাগ করে রাখা হলো Fragmentation।

---

### গ. রচনামূলক প্রশ্ন (৬ × ৫ = ৩০ নম্বর — যেকোনো ৫টি, অধ্যায় ১–৬ থেকে পূর্ণাঙ্গ উত্তরসহ)
1. **Three-Schema Architecture চিত্রসহ বর্ণনা করো এবং Data Independence ও DBA-এর দায়িত্ব লেখো।** *(অধ্যায় ১-এর রচনামূলক প্রশ্ন ২ ও ৩ দ্রষ্টব্য)*
2. **একটি কলেজ বা লাইব্রেরির ER Diagram এঁকে সেটিকে রিলেশনাল টেবিলে রূপান্তর করো এবং Keys বর্ণনা করো।** *(অধ্যায় ২-এর রচনামূলক প্রশ্ন ১ ও ২ দ্রষ্টব্য)*
3. **উদাহরণসহ 1NF, 2NF, 3NF ও BCNF নরমালাইজেশন প্রক্রিয়া আলোচনা করো।** *(অধ্যায় ৪-এর রচনামূলক প্রশ্ন ২ ও ৩ দ্রষ্টব্য)*
4. **ট্রানজেকশনের ACID প্রোপার্টি, ৫-স্তরের স্টেট ডায়াগ্রাম এবং 2PL কনকারেন্সি কন্ট্রোল বিস্তারিত লেখো।** *(অধ্যায় ৫-এর রচনামূলক প্রশ্ন ১, ২ ও ৩ দ্রষ্টব্য)*
5. **RAID 0, 1, 5, 10 এবং Centralized বনাম Distributed ডেটাবেস আর্কিটেকচার তুলনা করো।** *(অধ্যায় ৬-এর রচনামূলক প্রশ্ন ১ ও ২ দ্রষ্টব্য)*
