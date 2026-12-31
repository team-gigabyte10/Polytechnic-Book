# অধ্যায় ৪: নরমালাইজেশন ও ডেটা ইন্টিগ্রিটি (Normalization & Data Integrity)

## শিখনফল (Learning Outcomes)
এই অধ্যায় পাঠ শেষে শিক্ষার্থীরা:
1. অপরিকল্পিত ডেটাবেসে সৃষ্ট ডেটা রিডানডেন্সি এবং তিন ধরনের অ্যানোম্যালি (Insertion, Update, Deletion) ব্যাখ্যা করতে পারবে।
2. ফাংশনাল ডিপেন্ডেন্সি (Functional Dependency — $X \to Y$) নির্ণয় করতে পারবে।
3. নরমালাইজেশনের ধাপসমূহ (1NF, 2NF, 3NF ও BCNF) ধাপে ধাপে প্রয়োগ করে একটি টেবিলকে নরমালাইজ করতে পারবে।
4. ডেটা ইন্টিগ্রিটি কনস্ট্রেইন্ট (Entity, Referential ও Domain Integrity) এবং ডেটাবেস নিরাপত্তার কৌশল ব্যাখ্যা করতে পারবে।

---

## ৪.১ ডেটাবেস অ্যানোম্যালি ও রিডানডেন্সি (Database Anomalies)
যদি একটি ডেটাবেস টেবিল সঠিকভাবে ডিজাইন না করে সব তথ্য একই বড় টেবিলে রাখা হয়, তবে একই তথ্য বারবার আসে (**Data Redundancy**) এবং ডেটা পরিবর্তনের সময় ৩ ধরনের অসঙ্গতি বা **Anomaly** দেখা দেয়:

ধরি, `Student_Dept(Roll, Name, Dept_ID, Dept_Name, HOD)` একটি একক টেবিল।
1. **Insertion Anomaly (সংযোজন ত্রুটি):** কোনো নতুন বিভাগ (যেমন: `AI & Robotics`) খোলা হলো কিন্তু এখনো কোনো ছাত্র ভর্তি হয়নি—তাহলে `Roll` (Primary Key) `NULL` হওয়ায় ওই নতুন বিভাগের তথ্য টেবিলে যোগ করা যাবে না।
2. **Update Anomaly (হালনাগাদ ত্রুটি):** `CST` বিভাগের বিভাগীয় প্রধান (`HOD`) পরিবর্তিত হলে, CST-এর ৫০০ জন ছাত্রের সব সারিতে `HOD`-এর নাম আপডেট করতে হবে। কোনো একটি সারি বাদ পড়লে তথ্য অসঙ্গত হয়ে যাবে।
3. **Deletion Anomaly (মুছে ফেলা ত্রুটি):** যদি কোনো বিভাগের একমাত্র ছাত্রটি পাস করে চলে যায় এবং তার রেকর্ড ডিলিট করা হয়, তবে ওই বিভাগের (`Dept_ID, Dept_Name, HOD`) তথ্যও সম্পূর্ণ মুছে যাবে।

---

## ৪.২ ফাংশনাল ডিপেন্ডেন্সি (Functional Dependency)
যদি কোনো টেবিলের অ্যাট্রিবিউট $X$-এর মান জানলে অন্য একটি অ্যাট্রিবিউট $Y$-এর মান এককভাবে নির্ণয় করা যায়, তবে বলা হয় **$Y$ ফাংশনালি $X$-এর ওপর নির্ভরশীল** ($X \to Y$)।
- *উদাহরণ:* `Roll -> Name`, `Roll -> Dept_ID`, `Dept_ID -> Dept_Name`।
- **Full Functional Dependency:** যদি $Y$ সম্পূর্ণ $X$-এর ওপর নির্ভরশীল হয় (কম্পোজিট কী-এর আংশিক অংশের ওপর নয়)।
- **Partial Dependency:** যদি কম্পোজিট প্রাইমারি কী $\{A, B\}$-এর কেবল একটি অংশ $A$-এর ওপর কোনো নন-কী অ্যাট্রিবিউট নির্ভর করে ($A \to C$)।
- **Transitive Dependency:** যদি $A \to B$ এবং $B \to C$ হয় (যেখানে $B$ ও $C$ নন-কী), তবে $A \to C$ হলো Transitive Dependency।

---

## ৪.৩ নরমালাইজেশনের ধাপসমূহ (1NF, 2NF, 3NF, BCNF)
**নরমালাইজেশন (Normalization)** হলো ডেটা রিডানডেন্সি ও অ্যানোম্যালি দূর করার জন্য একটি বড় টেবিলকে নিয়মমাফিক একাধিক ছোট ও সম্পর্কযুক্ত টেবিলে বিভক্ত করার প্রক্রিয়া। এটি ই. এফ. কড (E.F. Codd) প্রবর্তন করেন।

### ১. First Normal Form (1NF):
- **শর্ত:** টেবিলের প্রতিটি সেলে কেবল **একক বা অ্যাটমিক (Atomic)** মান থাকবে; কোনো মাল্টি-ভ্যালুড অ্যাট্রিবিউট (যেমন এক ঘরে একাধিক ফোন নম্বর `017..., 018...`) বা রিপিটিং গ্রুপ থাকবে না।
- *সমাধান:* প্রতিটি মানের জন্য আলাদা সারি তৈরি করা বা আলাদা টেবিল করা।

### ২. Second Normal Form (2NF):
- **শর্ত:** টেবিলটি অবশ্যই **1NF**-এ থাকবে এবং এতে কোনো **Partial Dependency** থাকবে না (অর্থাৎ প্রতিটি নন-কী অ্যাট্রিবিউট পূর্ণ Primary Key-এর ওপর নির্ভরশীল হবে)।
- *উদাহরণ:* `Enrollment(Student_ID, Course_ID, Grade, Student_Name)` টেবিলে Primary Key হলো `{Student_ID, Course_ID}`। কিন্তু `Student_Name` কেবল `Student_ID`-এর ওপর নির্ভরশীল (Partial Dependency)।
- *সমাধান:* `Students(Student_ID, Student_Name)` এবং `Enrollment(Student_ID, Course_ID, Grade)` টেবিলে ভাগ করা।

### ৩. Third Normal Form (3NF):
- **শর্ত:** টেবিলটি অবশ্যই **2NF**-এ থাকবে এবং এতে কোনো **Transitive Dependency** থাকবে না (এক নন-কী অ্যাট্রিবিউট অন্য নন-কী অ্যাট্রিবিউটের ওপর নির্ভর করবে না)।
- *উদাহরণ:* `Student(Roll, Name, Dept_ID, Dept_Name)` টেবিলে `Roll -> Dept_ID` এবং `Dept_ID -> Dept_Name` (Transitive)।
- *সমাধান:* `Student(Roll, Name, Dept_ID [FK])` এবং `Department(Dept_ID [PK], Dept_Name)`-এ ভাগ করা।

### ৪. Boyce-Codd Normal Form (BCNF):
- **শর্ত:** এটি 3NF-এর একটি উন্নত ও কঠোর রূপ। টেবিলটি 3NF-এ থাকবে এবং প্রতিটি নন-ট্রিভিয়াল ফাংশনাল ডিপেন্ডেন্সি $X \to Y$-এর জন্য **$X$ অবশ্যই একটি Super Key** হবে।

![চিত্র ৪.১: নরমালাইজেশন ধাপসমূহ (1NF থেকে BCNF) ও ডেটা ইন্টিগ্রিটি](../figures/fig-05-normalization-1nf-to-bcnf.svg)

**চিত্রের ব্যাখ্যা:** উপরের [চিত্র ৪.১](../figures/fig-05-normalization-1nf-to-bcnf.svg)-এ 1NF থেকে BCNF পর্যন্ত প্রতিটি ধাপের মূল শর্ত এবং নিচের অংশে অ্যানোম্যালি প্রতিরোধ ও ইন্টিগ্রিটি কনস্ট্রেইন্টসমূহ দেখানো হয়েছে।

---

## ৪.৪ ডেটা ইন্টিগ্রিটি ও নিরাপত্তা (Data Integrity & Security)
ডেটাবেসের তথ্যের সঠিকতা ও নির্ভরযোগ্যতা নিশ্চিত করার নিয়মকে **Data Integrity** বলে:
1. **Domain Integrity:** প্রতিটি কলামে কেবল অনুমোদিত ডেটা টাইপ ও পরিসীমার মান প্রবেশ নিশ্চিত করা (`NOT NULL`, `CHECK (age >= 18)`, `DEFAULT`)।
2. **Entity Integrity:** প্রতিটি টেবিলে একটি **Primary Key** থাকবে এবং এর মান কখনো `NULL` বা ডুপ্লিকেট হতে পারবে না।
3. **Referential Integrity:** একটি টেবিলের **Foreign Key**-এর মান অবশ্যই প্যারেন্ট টেবিলের **Primary Key**-এ বিদ্যমান থাকতে হবে (অথবা `NULL`)।

**ডেটাবেস নিরাপত্তা (Database Security):**
- **Authentication & Authorization:** ইউজারনেম/পাসওয়ার্ড যাচাই এবং `GRANT`/`REVOKE`-এর মাধ্যমে রোল-ভিত্তিক অনুমতি।
- **Encryption & SQL Injection Prevention:** সংবেদনশীল ডেটা এনক্রিপ্ট করা (TLS/AES) এবং কোডে `PreparedStatement` ব্যবহার করা।

---

## অধ্যায়ের সারসংক্ষেপ (Key Takeaways)
- নরমালাইজেশন ছাড়া টেবিলে **Insertion, Update ও Deletion Anomaly** ঘটে।
- **1NF** = Atomic মান; **2NF** = Partial Dependency মুক্ত; **3NF** = Transitive Dependency মুক্ত; **BCNF** = প্রতিটি Determinant একটি Super Key।
- **Entity, Referential ও Domain Integrity** ডেটাবেসের তথ্যের শুদ্ধতা রক্ষা করে।

---

## অনুশীলনী — পূর্ণাঙ্গ প্রশ্ন ও উত্তর (Solved Exercise Q&A)

### ক. অতি সংক্ষিপ্ত প্রশ্ন ও উত্তর (Very Short Q&A)
**১. নরমালাইজেশন (Normalization) কে প্রবর্তন করেন?**  
**উত্তর:** ড. এডগার এফ. কড (Dr. E.F. Codd)।

**২. অপরিকল্পিত টেবিলে কয় ধরনের অ্যানোম্যালি দেখা দেয়?**  
**উত্তর:** ৩ ধরনের (Insertion, Update ও Deletion Anomaly)।

**৩. 1NF-এর মূল শর্ত কী?**  
**উত্তর:** প্রতিটি সেলে কেবল অ্যাটমিক (একক) মান থাকতে হবে।

**৪. 2NF-এ কোন ধরনের ডিপেন্ডেন্সি দূর করা হয়?**  
**উত্তর:** Partial Dependency।

**৫. 3NF-এ কোন ধরনের ডিপেন্ডেন্সি দূর করা হয়?**  
**উত্তর:** Transitive Dependency।

**৬. BCNF-এর পূর্ণরূপ লেখো।**  
**উত্তর:** Boyce-Codd Normal Form।

**৭. Entity Integrity বলতে কী বোঝায়?**  
**উত্তর:** কোনো টেবিলের Primary Key-এর মান কখনো `NULL` বা ডুপ্লিকেট হতে পারবে না।

**৮. Domain Constraint-এর দুটি উদাহরণ দাও।**  
**উত্তর:** `CHECK` এবং `NOT NULL`।

---

### খ. সংক্ষিপ্ত প্রশ্ন ও উত্তর (Short Q&A)

**১. Data Redundancy ও Data Anomaly-এর মধ্যে সম্পর্ক ব্যাখ্যা করো।**  
**উত্তর:** একই তথ্য অপ্রয়োজনীয়ভাবে একাধিক স্থানে সংরক্ষিত হওয়াকে Data Redundancy বলে। এই Redundancy-এর কারণেই টেবিলে নতুন ডেটা যোগ করা, পুরোনো ডেটা আপডেট করা বা মুছে ফেলার সময় তথ্যের অসঙ্গতি তৈরি হয়, যাকে Data Anomaly বলে।

**২. Functional Dependency বলতে কী বোঝো? উদাহরণ দাও।**  
**উত্তর:** কোনো টেবিলের একটি অ্যাট্রিবিউট $X$-এর মান দ্বারা যদি অপর অ্যাট্রিবিউট $Y$-এর মান এককভাবে নির্ধারণ করা যায়, তবে তাকে Functional Dependency ($X \to Y$) বলে। যেমন: `Student_Roll -> Student_Name` (রোল জানলে ছাত্রের নাম নিশ্চিতভাবে জানা যায়)।

**৩. Partial Dependency এবং Transitive Dependency-এর পার্থক্য লেখো।**  
**উত্তর:**  
- **Partial Dependency:** যখন কোনো নন-কী অ্যাট্রিবিউট কম্পোজিট প্রাইমারি কী-এর সম্পূর্ণ অংশের বদলে কেবল আংশিক অংশের ওপর নির্ভরশীল হয় (এটি 2NF-এ দূর করা হয়)।
- **Transitive Dependency:** যখন কোনো নন-কী অ্যাট্রিবিউট প্রাইমারি কী-এর বদলে অন্য আরেকটি নন-কী অ্যাট্রিবিউটের ওপর নির্ভরশীল হয় (এটি 3NF-এ দূর করা হয়)।

**৪. Referential Integrity কী? উদাহরণসহ লেখো।**  
**উত্তর:** দুটি টেবিলের মধ্যে সম্পর্কযুক্ত ডেটার সামঞ্জস্যতা বজায় রাখার নিয়মকে Referential Integrity বলে। এর নিয়ম অনুযায়ী, চাইল্ড টেবিলের (`Students`) `Foreign Key` (`dept_id`)-এর মান অবশ্যই প্যারেন্ট টেবিলের (`Departments`) `Primary Key` (`dept_id`)-এ থাকতে হবে। ফলে অস্তিত্বহীন কোনো বিভাগের আইডি দিয়ে ছাত্র ভর্তি করা যাবে না।

**৫. ডেটাবেস নিরাপত্তার প্রধান ৪টি কৌশল লেখো।**  
**উত্তর:** (১) Authentication ও Strong Password, (২) Role-Based Access Control (`GRANT`/`REVOKE`), (৩) View-এর মাধ্যমে সংবেদনশীল কলাম লুকানো, এবং (৪) Encryption (SSL/TLS ও AES) ও PreparedStatement ব্যবহার।

---

### গ. রচনামূলক প্রশ্ন ও উত্তর (Descriptive Q&A)

**১. উদাহরণসহ Insertion, Update এবং Deletion Anomaly বিস্তারিত আলোচনা করো।**  
**উত্তর:**  
ধরি, একটি আন-নরমালাইজড টেবিল হলো `Course_Details(Student_ID, Student_Name, Course_ID, Course_Title, Instructor)`। এখানে:
1. **Insertion Anomaly:** বিশ্ববিদ্যালয়ে একটি নতুন কোর্স `CSE-401` চালু হলো, কিন্তু এখনো কোনো ছাত্র তাতে ভর্তি হয়নি। `Student_ID` না থাকায় কোর্সটির তথ্য টেবিলে ইনসার্ট করা যাবে না।
2. **Update Anomaly:** `CSE-101` কোর্সের শিক্ষক (`Instructor`) বদলি হয়ে নতুন শিক্ষক এলে, ওই কোর্সে ভর্তি থাকা ২০০ জন ছাত্রের সবকটি সারিতে শিক্ষকের নাম বদলাতে হবে। একটি সারিতে ভুল হলে ডেটাবেসে অসঙ্গতি দেখা দেবে।
3. **Deletion Anomaly:** কোনো কোর্সের একমাত্র ছাত্রটি কোর্স ড্রপ করলে এবং তার সারি ডিলিট করলে, ওই কোর্সের শিরোনাম ও শিক্ষকের তথ্যও চিরতরে হারিয়ে যাবে।

**২. একটি আন-নরমালাইজড অর্ডার টেবিলকে 1NF, 2NF এবং 3NF-এ রূপান্তর করে দেখাও।**  
**উত্তর:**  
ধরি, একটি আন-নরমালাইজড টেবিল:  
`ORDERS(Order_ID, Order_Date, Cust_ID, Cust_Name, Cust_City, Product_IDs, Product_Names, Qty)`  
- **1NF (Atomic Values):** `Product_IDs` ও `Product_Names` ঘরে একাধিক মান থাকায় প্রতিটি পণ্যের জন্য আলাদা সারি করতে হবে। প্রাইমারি কী হবে `{Order_ID, Product_ID}`।
- **2NF (Remove Partial Dependency):** `Order_Date`, `Cust_ID`, `Cust_Name`, `Cust_City` কেবল `Order_ID`-এর ওপর নির্ভরশীল (`Product_ID`-এর ওপর নয়)। তাই টেবিলটি ভাগ হবে:
  1. `ORDER_HEADER(Order_ID [PK], Order_Date, Cust_ID, Cust_Name, Cust_City)`
  2. `ORDER_ITEMS(Order_ID [PK, FK], Product_ID [PK], Product_Name, Qty)` (এবং `Product_Name` আলাদা `PRODUCTS(Product_ID, Product_Name)` টেবিলে যাবে)।
- **3NF (Remove Transitive Dependency):** `ORDER_HEADER` টেবিলে `Order_ID -> Cust_ID` এবং `Cust_ID -> Cust_Name, Cust_City` (Transitive)। তাই ভাগ করলে চূড়ান্ত 3NF টেবিলগুলো হবে:
  1. `CUSTOMERS(Cust_ID [PK], Cust_Name, Cust_City)`
  2. `ORDERS(Order_ID [PK], Order_Date, Cust_ID [FK])`
  3. `PRODUCTS(Product_ID [PK], Product_Name)`
  4. `ORDER_ITEMS(Order_ID [PK, FK], Product_ID [PK, FK], Qty)`

**৩. 3NF এবং BCNF-এর মধ্যে পার্থক্য কী? উদাহরণসহ ব্যাখ্যা করো।**  
**উত্তর:**  
যদিও 3NF প্রায় সব বাস্তব ডেটাবেসের জন্য যথেষ্ট, তবে কিছু বিশেষ ক্ষেত্রে (যেখানে একাধিক ওভারল্যাপিং Candidate Key থাকে) 3NF-এ থাকার পরও সামান্য Redundancy থাকতে পারে।
- **3NF-এর শর্ত:** $X \to Y$-এর জন্য $X$ একটি Super Key হবে অথবা $Y$ একটি Prime Attribute (Candidate Key-এর অংশ) হবে।
- **BCNF-এর শর্ত:** $X \to Y$-এর জন্য **$X$ অবশ্যই একটি Super Key** হতে হবে (এখানে $Y$ Prime Attribute হওয়ার কোনো ছাড় নেই)।  
তাই প্রতিটি BCNF টেবিল অবশ্যই 3NF-এ থাকে, কিন্তু প্রতিটি 3NF টেবিল BCNF নাও হতে পারে।
