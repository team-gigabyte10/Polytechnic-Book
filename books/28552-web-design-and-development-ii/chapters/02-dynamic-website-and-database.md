# অধ্যায় ২: ডায়নামিক ওয়েবসাইট, ফ্রেমওয়ার্ক ও SQL (Dynamic Website & Database)

## ২.১ স্ট্যাটিক বনাম ডায়নামিক ওয়েবসাইট (Static vs Dynamic Website)

| বৈশিষ্ট্য | স্ট্যাটিক ওয়েবসাইট (Static) | ডায়নামিক ওয়েবসাইট (Dynamic) |
| :--- | :--- | :--- |
| **বিষয়বস্তু** | সকল ব্যবহারকারীর জন্য একই থাকে | ব্যবহারকারী ও ডেটাবেস অনুযায়ী পরিবর্তিত হয় |
| **প্রযুক্তি** | কেবল HTML, CSS, Client-side JS | PHP/Laravel, Node.js, Django, MySQL/PostgreSQL |
| **ডেটাবেস** | ডেটাবেস প্রয়োজন হয় না | ডেটাবেস অপরিহার্য |
| **উদাহরণ** | পোর্টফোলিও, সাধারণ তথ্যমূলক সাইট | ই-কমার্স, স্টুডেন্ট পোর্টাল, ফেসবুক |

![চিত্র ২.১: স্ট্যাটিক বনাম ডায়নামিক ওয়েব আর্কিটেকচার ও SQL অপারেশন](../figures/fig-03-static-vs-dynamic-web-architecture.svg)

---

## ২.২ সার্ভার-সাইড ফ্রেমওয়ার্ক ও ডেটাবেস (DDL & DML)
- **সার্ভার-সাইড ফ্রেমওয়ার্ক:** PHP (Laravel), Python (Django), JavaScript (Express.js / Next.js)। এগুলো MVC (Model-View-Controller) প্যাটার্ন অনুসরণ করে।
- **SQL (Structured Query Language):**
  1. **DDL (Data Definition Language):** টেবিল ও ডেটাবেসের কাঠামো তৈরি/পরিবর্তন করে — `CREATE`, `ALTER`, `DROP`, `TRUNCATE`।
  2. **DML (Data Manipulation Language):** টেবিলের ডেটা পরিচালনা করে — `INSERT`, `UPDATE`, `DELETE`, `SELECT`।

```sql
-- DDL: টেবিল তৈরি
CREATE TABLE products (id INT PRIMARY KEY AUTO_INCREMENT, name VARCHAR(100), price DECIMAL(10,2));
-- DML: ডেটা যোগ ও অনুসন্ধান
INSERT INTO products (name, price) VALUES ('Polytechnic Book', 250.00);
SELECT * FROM products WHERE price > 100;
```

---

## অনুশীলনী (Questions)
1. স্ট্যাটিক ও ডায়নামিক ওয়েবসাইটের মধ্যে ৫টি পার্থক্য লেখো।
2. DDL এবং DML কমান্ডগুলোর নাম ও কাজ উদাহরণসহ লেখো।
3. ডায়নামিক ওয়েবসাইটে MVC আর্কিটেকচার কীভাবে কাজ করে?
