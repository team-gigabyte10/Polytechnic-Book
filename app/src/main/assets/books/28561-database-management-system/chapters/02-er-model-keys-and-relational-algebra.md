# অধ্যায় ২: ER ডায়াগ্রাম, কী (Keys) ও রিলেশনাল অ্যালজেব্রা (ER Model, Keys & Relational Algebra)

## শিখনফল (Learning Outcomes)
এই অধ্যায় পাঠ শেষে শিক্ষার্থীরা:
1. ER (Entity-Relationship) মডেলের মৌলিক উপাদান—এনটিটি, অ্যাট্রিবিউট ও রিলেশনশিপ—ব্যাখ্যা করতে পারবে।
2. বিভিন্ন প্রকার এনটিটি (Strong/Weak), অ্যাট্রিবিউট ও ম্যাপিং কার্ডিনালিটি (`1:1`, `1:N`, `M:N`) চিহ্নিত করতে পারবে।
3. রিলেশনাল ডেটাবেসের সকল প্রকার কী (Super, Candidate, Primary, Alternate, Foreign Key) উদাহরণসহ ব্যাখ্যা করতে পারবে।
4. Generalization, Specialization ও Aggregation-এর ধারণা ও ER ডায়াগ্রাম থেকে রিলেশনাল টেবিল তৈরির নিয়ম প্রয়োগ করতে পারবে।
5. রিলেশনাল অ্যালজেব্রার মৌলিক অপারেশন ($\sigma, \pi, \cup, -, \times, \bowtie$) ব্যবহার করে কুয়েরি প্রকাশ করতে পারবে।

---

## ২.১ ER মডেল পরিচিতি ও প্রতীকসমূহ (Entity-Relationship Model)
১৯৭৬ সালে **পিটার চেন (Peter Chen)** কর্তৃক উদ্ভাবিত **ER (Entity-Relationship) Model** হলো একটি উচ্চস্তরের কনসেপচুয়াল ডেটা মডেল। ডেটাবেস তৈরির শুরুতে বাস্তব জগতের তথ্য ও তাদের মধ্যকার সম্পর্ক কাগজে বা সফটওয়্যারে চিত্রায়িত করার জন্য **ER Diagram (ERD)** ব্যবহার করা হয়।

### ER মডেলের প্রধান ৩টি উপাদান:
1. **এনটিটি (Entity) ও এনটিটি সেট:** বাস্তব জগতের যেকোনো স্বতন্ত্র বস্তু বা ধারণা, যার সম্পর্কে তথ্য সংরক্ষণ করা যায়, তাকে Entity বলে (যেমন: একজন নির্দিষ্ট ছাত্র, একটি বই)। একই ধরনের এনটিটির সমষ্টিকে **Entity Set** বলে (যেমন: `STUDENT`, `DEPARTMENT`)। ERD-তে একে **আয়তক্ষেত্র (Rectangle)** দিয়ে প্রকাশ করা হয়।
   - **Strong Entity:** যার নিজস্ব Primary Key আছে।
   - **Weak Entity:** যার নিজস্ব Primary Key নেই এবং অস্তিত্বের জন্য Strong Entity-এর ওপর নির্ভরশীল (যেমন: `Employee`-এর ওপর নির্ভরশীল `Dependent`)। একে **ডাবল আয়তক্ষেত্র (Double Rectangle)** দিয়ে দেখানো হয়।
2. **অ্যাট্রিবিউট (Attribute):** এনটিটির বৈশিষ্ট্য বা গুণাবলিকে অ্যাট্রিবিউট বলে (যেমন: `STUDENT`-এর `Roll`, `Name`, `Age`)। একে **উপবৃত্ত (Ellipse/Oval)** দিয়ে প্রকাশ করা হয়:
   - **Key Attribute:** যা এনটিটিকে এককভাবে শনাক্ত করে (নিচে আন্ডারলাইন থাকে, যেমন: <u>`Roll`</u>)।
   - **Composite Attribute:** যাকে আরও ছোট অংশে ভাগ করা যায় (যেমন: `Name` -> `First_Name`, `Last_Name`)।
   - **Multivalued Attribute:** যার একাধিক মান থাকতে পারে (যেমন: `Phone_No`) — **ডাবল উপবৃত্ত**।
   - **Derived Attribute:** যা অন্য অ্যাট্রিবিউট থেকে হিসাব করে পাওয়া যায় (যেমন: `Date_of_Birth` থেকে `Age`) — **ড্যাশড উপবৃত্ত (Dashed Ellipse)**।
3. **রিলেশনশিপ (Relationship):** দুটি বা ততোধিক এনটিটি সেটের মধ্যকার যৌক্তিক সম্পর্ককে Relationship বলে (যেমন: `STUDENT` *Belongs To* `DEPARTMENT`)। একে **হীরক (Diamond)** প্রতীক দিয়ে প্রকাশ করা হয়।

---

## ২.২ ম্যাপিং কার্ডিনালিটি ও এনহ্যান্সড ER ধারণা (Cardinality & EER)
একটি এনটিটি সেটের কতগুলো রেকর্ড অন্য এনটিটি সেটের কতগুলো রেকর্ডের সাথে যুক্ত হতে পারে, তাকে **Mapping Cardinality** বলে:
1. **One-to-One (1:1):** একটি এনটিটি অপরটির কেবল একটি এনটিটির সাথে যুক্ত (যেমন: একটি `Country` <-> একটি `Capital`)।
2. **One-to-Many (1:N):** এক প্রান্তের একটি এনটিটি অপর প্রান্তের একাধিক এনটিটির সাথে যুক্ত (যেমন: একটি `Department`-এ অনেক `Student` থাকে)।
3. **Many-to-One (N:1):** অনেকগুলো এনটিটি অপর প্রান্তের একটির সাথে যুক্ত (যেমন: অনেক `Student` -> একটি `Department`)।
4. **Many-to-Many (M:N):** উভয় দিকের একাধিক এনটিটি পরস্পরের সাথে যুক্ত (যেমন: অনেক `Student` <-> অনেক `Course`)।

### Generalization, Specialization ও Aggregation:
- **Specialization (Top-Down):** একটি সাধারণ এনটিটি থেকে বৈশিষ্ট্য অনুযায়ী একাধিক বিশেষায়িত সাব-এনটিটি তৈরি করা (যেমন: `Account` থেকে `Savings_Account` ও `Current_Account`)।
- **Generalization (Bottom-Up):** একাধিক এনটিটির সাধারণ বৈশিষ্ট্যগুলো নিয়ে একটি উচ্চতর সুপার-এনটিটি তৈরি করা (যেমন: `Car` ও `Bus` থেকে `Vehicle`)।
- **Aggregation:** যখন একটি রিলেশনশিপকে অপর একটি রিলেশনশিপের সাথে যুক্ত করার জন্য একক এনটিটি হিসেবে বিবেচনা করা হয়।

![চিত্র ২.১: ER ডায়াগ্রাম প্রতীক, কী (Keys) ও রিলেশনাল অ্যালজেব্রা](../figures/fig-03-er-diagram-and-keys.svg)

**চিত্রের ব্যাখ্যা:** উপরের [চিত্র ২.১](../figures/fig-03-er-diagram-and-keys.svg)-এ `STUDENT` (আয়তক্ষেত্র) ও `DEPARTMENT` (আয়তক্ষেত্র)-এর মধ্যে `N:1` *Belongs To* (হীরক) সম্পর্ক দেখানো হয়েছে। নিচের অংশে RDBMS-এর ৪টি মূল কী ও রিলেশনাল অ্যালজেব্রার প্রধান অপারেটরগুলো প্রদর্শিত হয়েছে।

---

## ২.৩ ডেটাবেস কীসমূহ (Keys in RDBMS)
রিলেশনাল ডেটাবেসে প্রতিটি সারি (Tuple) স্বতন্ত্রভাবে শনাক্ত করতে এবং টেবিলগুলোর মধ্যে সম্পর্ক স্থাপন করতে **Keys** ব্যবহৃত হয়:
1. **Super Key (সুপার কী):** এক বা একাধিক অ্যাট্রিবিউটের যেকোনো সেট, যা একটি টেবিলের প্রতিটি সারিকে স্বতন্ত্রভাবে শনাক্ত করতে পারে। যেমন: `{Roll}`, `{Roll, Name}`, `{NID}`।
2. **Candidate Key (ক্যান্ডিডেট কী):** যে ন্যূনতম (Minimal) সুপার কী-এর কোনো অংশ বাদ দিলে সেটি আর স্বতন্ত্রভাবে রেকর্ড শনাক্ত করতে পারে না। একটি টেবিলে একাধিক Candidate Key থাকতে পারে (যেমন: `{Roll}` ও `{NID}`)।
3. **Primary Key (প্রাইমারি কী):** ডিজাইনার কর্তৃক নির্বাচিত প্রধান Candidate Key, যা প্রতিটি রেকর্ডকে এককভাবে চিহ্নিত করে। এর মান **কখনো `NULL` হতে পারে না** এবং **পুনরাবৃত্তি (Duplicate) হয় না**। যেমন: `Students` টেবিলে `Roll`।
4. **Alternate Key:** Primary Key নির্বাচনের পর অবশিষ্ট Candidate Key-গুলোকে Alternate Key বলে (যেমন: `NID`)।
5. **Composite Key:** একাধিক কলাম মিলে তৈরি Primary Key (যেমন: `{Student_ID, Course_ID}`)।
6. **Foreign Key (ফরেন কী):** একটি টেবিলের এমন একটি কলাম যা অন্য (অথবা একই) টেবিলের Primary Key-কে রেফারেন্স করে। এটি দুটি টেবিলের মধ্যে **Referential Integrity** বজায় রাখে।

### ER ডায়াগ্রাম থেকে রিলেশনাল টেবিলে রূপান্তর:
- প্রতিটি Strong Entity একটি পৃথক টেবিল হয় এবং তার Key Attribute হয় Primary Key।
- `1:N` সম্পর্কে `1` প্রান্তের Primary Key-টি `N` প্রান্তের টেবিলে **Foreign Key** হিসেবে যুক্ত হয়।
- `M:N` সম্পর্কে দুটি টেবিলের Primary Key নিয়ে একটি নতুন **Junction Table** তৈরি হয়।

---

## ২.৪ রিলেশনাল অ্যালজেব্রা (Relational Algebra)
**রিলেশনাল অ্যালজেব্রা** হলো একটি প্রসিডিউরাল কুয়েরি ভাষা, যা এক বা দুটি রিলেশন (টেবিল)-এর ওপর অপারেশন চালিয়ে নতুন একটি রিলেশন তৈরি করে। এর প্রধান অপারেশনগুলো হলো:

1. **Select ($\sigma$ — Unary):** শর্ত সাপেক্ষে টেবিল থেকে নির্দিষ্ট সারি (Row/Tuple) নির্বাচন করে।  
   *উদাহরণ:* $\sigma_{\text{dept}='CST' \land \text{sem}=6}(\text{STUDENTS})$ — CST ৬ষ্ঠ সেমিস্টারের সকল ছাত্রের সারি দেখাবে।
2. **Project ($\pi$ — Unary):** টেবিল থেকে নির্দিষ্ট কলাম (Column/Attribute) নির্বাচন করে এবং ডুপ্লিকেট সারি বাদ দেয়।  
   *উদাহরণ:* $\pi_{\text{name}, \text{roll}}(\text{STUDENTS})$ — কেবল নাম ও রোল কলাম দেখাবে।
3. **Union ($\cup$ — Binary):** দুটি সামঞ্জস্যপূর্ণ (Union-Compatible) টেবিলের সকল স্বতন্ত্র সারি একত্রিত করে ($R \cup S$)।
4. **Set Difference ($-$ — Binary):** প্রথম টেবিলে আছে কিন্তু দ্বিতীয় টেবিলে নেই এমন সারি দেখায় ($R - S$)।
5. **Cartesian Product ($\times$ — Binary):** প্রথম টেবিলের প্রতিটি সারির সাথে দ্বিতীয় টেবিলের প্রতিটি সারির সমন্বয় ঘটায়।
6. **Join ($\bowtie$ — Binary):** সাধারণ অ্যাট্রিবিউটের শর্তের ওপর ভিত্তি করে দুটি টেবিলকে যুক্ত করে (যেমন: $\text{STUDENTS} \bowtie_{\text{STUDENTS.dept\_id}=\text{DEPT.id}} \text{DEPT}$)।

---

## অধ্যায়ের সারসংক্ষেপ (Key Takeaways)
- **ER Diagram** ডেটাবেসের কনসেপচুয়াল ব্লু-প্রিন্ট, যেখানে Entity (আয়তক্ষেত্র), Attribute (উপবৃত্ত) ও Relationship (হীরক) ব্যবহৃত হয়।
- **Primary Key** রেকর্ডকে এককভাবে শনাক্ত করে (`NOT NULL` ও `UNIQUE`), আর **Foreign Key** দুটি টেবিলকে যুক্ত করে।
- **Relational Algebra** SQL কুয়েরির গাণিতিক ভিত্তি ($\sigma$ = সারি ফিল্টার, $\pi$ = কলাম নির্বাচন, $\bowtie$ = টেবিল জয়েন)।

---

## অনুশীলনী — পূর্ণাঙ্গ প্রশ্ন ও উত্তর (Solved Exercise Q&A)

### ক. অতি সংক্ষিপ্ত প্রশ্ন ও উত্তর (Very Short Q&A)
**১. ER-এর পূর্ণরূপ কী এবং এর প্রবক্তা কে?**  
**উত্তর:** Entity-Relationship; এর প্রবক্তা পিটার চেন (Peter Chen, ১৯৭৬)।

**২. ERD-তে Entity, Attribute ও Relationship কোন প্রতীক দিয়ে প্রকাশ করা হয়?**  
**উত্তর:** Entity = আয়তক্ষেত্র, Attribute = উপবৃত্ত এবং Relationship = হীরক (Diamond)।

**৩. Weak Entity কী প্রতীক দিয়ে দেখানো হয়?**  
**উত্তর:** ডাবল আয়তক্ষেত্র (Double Rectangle)।

**৪. Derived Attribute-এর একটি উদাহরণ দাও।**  
**উত্তর:** জন্ম তারিখ (`Date_of_Birth`) থেকে প্রাপ্ত বয়স (`Age`)।

**৫. Primary Key-এর দুটি প্রধান শর্ত কী?**  
**উত্তর:** এটি অবশ্যই Unique (অদ্বিতীয়) এবং `NOT NULL` (ফাঁকা হতে পারবে না) হতে হবে।

**৬. Foreign Key-এর প্রধান কাজ কী?**  
**উত্তর:** দুটি টেবিলের মধ্যে সম্পর্ক (Relationship) স্থাপন করা এবং Referential Integrity বজায় রাখা।

**৭. রিলেশনাল অ্যালজেব্রায় Select ও Project-এর প্রতীক কী?**  
**উত্তর:** Select = $\sigma$ (সিগমা) এবং Project = $\pi$ (পাই)।

**৮. `M:N` রিলেশনশিপকে টেবিলে রূপান্তর করলে কয়টি টেবিল তৈরি হয়?**  
**উত্তর:** ৩টি টেবিল (মূল দুটি টেবিল এবং মধ্যবর্তী একটি Junction Table)।

---

### খ. সংক্ষিপ্ত প্রশ্ন ও উত্তর (Short Q&A)

**১. Strong Entity এবং Weak Entity-এর মধ্যে পার্থক্য লেখো।**  
**উত্তর:**  
- **Strong Entity:** এর নিজস্ব Primary Key থাকে এবং এটি অন্য কোনো এনটিটির ওপর নির্ভরশীল নয় (যেমন: `Employee`)। একে একক আয়তক্ষেত্র দিয়ে আঁকা হয়।
- **Weak Entity:** এর নিজস্ব কোনো পূর্ণাঙ্গ Primary Key থাকে না; এটি অস্তিত্বের জন্য একটি Strong Entity-এর ওপর নির্ভরশীল (যেমন: কর্মচারীর পরিবারের সদস্য `Dependent`)। একে ডাবল আয়তক্ষেত্র দিয়ে আঁকা হয়।

**২. Super Key, Candidate Key ও Primary Key উদাহরণসহ ব্যাখ্যা করো।**  
**উত্তর:** ধরি, `Students(Roll, NID, Name, Phone)` একটি টেবিল।  
- **Super Key:** `{Roll}`, `{NID}`, `{Roll, Name}`—যেগুলো প্রতিটি ছাত্রকে আলাদাভাবে চিনতে পারে।
- **Candidate Key:** ন্যূনতম সুপার কী, এখানে `{Roll}` এবং `{NID}` (এদের থেকে কোনো অংশ বাদ দেওয়া যায় না)।
- **Primary Key:** Candidate Key-গুলোর মধ্য থেকে নির্বাচিত মূল কী, যেমন `{Roll}`।

**৩. Multivalued ও Derived Attribute উদাহরণসহ লেখো।**  
**উত্তর:**  
- **Multivalued Attribute:** যে অ্যাট্রিবিউটের একটি এনটিটির জন্য একাধিক মান থাকতে পারে (যেমন: একজন ছাত্রের একাধিক `Phone_No` বা `Email`)। ERD-তে ডাবল উপবৃত্ত দিয়ে আঁকা হয়।
- **Derived Attribute:** যে অ্যাট্রিবিউটের মান ডেটাবেসে সরাসরি না রেখে অন্য অ্যাট্রিবিউট থেকে গণনা করা হয় (যেমন: `Date_of_Birth` থেকে `Age`)। ERD-তে ড্যাশড উপবৃত্ত দিয়ে আঁকা হয়।

**৪. Generalization এবং Specialization-এর মধ্যে পার্থক্য লেখো।**  
**উত্তর:**  
- **Generalization (Bottom-Up):** একাধিক নিম্নস্তরের এনটিটির সাধারণ বৈশিষ্ট্যগুলোকে একত্রিত করে একটি উচ্চস্তরের সুপার-এনটিটি তৈরি করা (যেমন: `Teacher` ও `Student` থেকে `Person`)।
- **Specialization (Top-Down):** একটি উচ্চস্তরের এনটিটিকে তার বিশেষ বৈশিষ্ট্য অনুযায়ী একাধিক সাব-এনটিটিতে ভাগ করা (যেমন: `Person` থেকে `Teacher` ও `Student`)।

**৫. রিলেশনাল অ্যালজেব্রায় Select ($\sigma$) ও Project ($\pi$)-এর কাজ উদাহরণসহ লেখো।**  
**উত্তর:**  
- **Select ($\sigma$):** এটি শর্ত অনুযায়ী টেবিলের সারি (Row) ফিল্টার করে। যেমন: $\sigma_{\text{cgpa}>3.5}(\text{Students})$ লিখলে ৩.৫-এর বেশি CGPA পাওয়া ছাত্রদের সকল তথ্য দেখাবে।
- **Project ($\pi$):** এটি টেবিলের নির্দিষ্ট কলাম (Column) বেছে নেয়। যেমন: $\pi_{\text{name},\text{roll}}(\text{Students})$ লিখলে কেবল নাম ও রোল কলাম প্রদর্শিত হবে।

---

### গ. রচনামূলক প্রশ্ন ও উত্তর (Descriptive Q&A)

**১. একটি পলিটেকনিক কলেজ বা লাইব্রেরি ম্যানেজমেন্ট সিস্টেমের জন্য ER ডায়াগ্রাম অঙ্কন করো এবং সেটিকে রিলেশনাল টেবিলে রূপান্তর করে দেখাও।**  
**উত্তর:**  
একটি কলেজ সিস্টেমে প্রধান তিনটি এনটিটি হলো `DEPARTMENT`, `STUDENT` এবং `COURSE`।
- **সম্পর্কসমূহ:**
  - একটি `DEPARTMENT`-এ অনেক `STUDENT` থাকে (`1:N` — `Belongs_To`)।
  - অনেক `STUDENT` অনেক `COURSE` গ্রহণ করতে পারে (`M:N` — `Enrolls`)।
- **অ্যাট্রিবিউটসমূহ:**
  - `DEPARTMENT`: <u>`dept_id`</u>, `dept_name`, `head_name`
  - `STUDENT`: <u>`student_id`</u>, `name`, `semester`, `phone`
  - `COURSE`: <u>`course_code`</u>, `title`, `credit`

**রিলেশনাল টেবিলে রূপান্তর (Relational Schema):**
1. `DEPARTMENT (dept_id [PK], dept_name, head_name)`
2. `STUDENT (student_id [PK], name, semester, phone, dept_id [FK])` — যেহেতু `1:N` সম্পর্ক, তাই `dept_id` ফরেন কী হিসেবে `STUDENT` টেবিলে এসেছে।
3. `COURSE (course_code [PK], title, credit)`
4. `ENROLLMENT (student_id [PK, FK], course_code [PK, FK], enroll_date)` — `M:N` সম্পর্কের জন্য নতুন Junction টেবিল।

**২. রিলেশনাল ডেটাবেসের সকল প্রকার Key (Super, Candidate, Primary, Alternate, Composite ও Foreign Key) উদাহরণসহ বিস্তারিত আলোচনা করো।**  
**উত্তর:**  
একটি টেবিল `EMPLOYEE (emp_id, nid_no, email, name, dept_id)` বিবেচনা করি:
1. **Super Key:** যেকোনো কলাম বা কলামসমষ্টি যা প্রতিটি কর্মচারীকে আলাদা করে, যেমন `{emp_id}`, `{nid_no}`, `{emp_id, name}`।
2. **Candidate Key:** ন্যূনতম সুপার কী যাতে কোনো অপ্রয়োজনীয় কলাম নেই, যেমন `{emp_id}`, `{nid_no}`, `{email}`।
3. **Primary Key:** Candidate Key-গুলোর মধ্যে সবচেয়ে সংক্ষিপ্ত ও স্থায়ী একটি কী, যেমন `emp_id`। এটি কখনো `NULL` বা ডুপ্লিকেট হতে পারবে না।
4. **Alternate Key:** `emp_id` কে Primary Key ধরলে বাকি Candidate Key-গুলো (`nid_no`, `email`) হলো Alternate Key।
5. **Composite Key:** যখন একটি একক কলাম দিয়ে রেকর্ড আলাদা করা যায় না, তখন দুটি কলাম মিলে Primary Key হয়, যেমন `ORDER_ITEMS` টেবিলে `{order_id, product_id}`।
6. **Foreign Key:** `EMPLOYEE` টেবিলের `dept_id` কলামটি `DEPARTMENT` টেবিলের Primary Key `dept_id`-কে নির্দেশ করে। এটিই Foreign Key, যা দুটি টেবিলের মধ্যে বৈধ সম্পর্ক নিশ্চিত করে।

**৩. রিলেশনাল অ্যালজেব্রার ৬টি মৌলিক অপারেশন ($\sigma, \pi, \cup, -, \times, \bowtie$) উদাহরণসহ ব্যাখ্যা করো।**  
**উত্তর:**  
ধরি, আমাদের দুটি টেবিল আছে: `CST_STUDENTS(roll, name, cgpa)` এবং `ET_STUDENTS(roll, name, cgpa)` এবং `DEPT(dept_id, dept_name)`।
1. **Select ($\sigma$):** $\sigma_{\text{cgpa} \ge 3.75}(\text{CST\_STUDENTS})$ — ৩.৭৫ বা তার বেশি CGPA-ধারী ছাত্রদের সারি বের করে।
2. **Project ($\pi$):** $\pi_{\text{name}, \text{cgpa}}(\text{CST\_STUDENTS})$ — কেবল `name` ও `cgpa` কলাম প্রদর্শন করে।
3. **Union ($\cup$):** $\pi_{\text{name}}(\text{CST\_STUDENTS}) \cup \pi_{\text{name}}(\text{ET\_STUDENTS})$ — উভয় বিভাগের সকল ছাত্রের নামের তালিকা (ডুপ্লিকেট ছাড়া)।
4. **Set Difference ($-$):** প্রথম সেটে আছে কিন্তু দ্বিতীয় সেটে নেই এমন রেকর্ড বের করে ($R - S$)।
5. **Cartesian Product ($\times$):** $R \times S$ করলে প্রথম টেবিলের $m$টি সারির সাথে দ্বিতীয় টেবিলের $n$টি সারির $m \times n$টি সমন্বয় তৈরি হয়।
6. **Join ($\bowtie$):** Cartesian Product-এর পর শর্ত প্রয়োগ করে দুটি টেবিলের সম্পর্কযুক্ত রেকর্ডগুলো যুক্ত করে (যেমন: $\text{STUDENTS} \bowtie \text{DEPT}$)।
