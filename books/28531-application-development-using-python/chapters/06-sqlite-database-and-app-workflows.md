# অধ্যায় ৬: ডেটাবেজ সংযোগ ও অ্যাপ্লিকেশন ডেভেলপমেন্ট
## (SQLite Database and CRUD Application Workflows)

### ৬.১ অ্যাপ্লিকেশন সফটওয়্যার পরিচিতি
বাস্তব জীবনের সমস্যা সমাধানে নির্মিত সফটওয়্যারকে **অ্যাপ্লিকেশন সফটওয়্যার** বলে—যেমন: ইনভেন্টরি ম্যানেজমেন্ট, সেলস ও বিলিং, স্টুডেন্ট ইনফরমেশন সিস্টেম এবং অ্যাকাউন্টিং সফটওয়্যার।

![Python SQLite App Architecture](../figures/fig-05-python-sqlite-app-architecture.svg)

---

### ৬.২ পাইথনের বিল্ট-ইন `sqlite3` ডেটাবেজ ও CRUD অপারেশন
পাইথনের স্ট্যান্ডার্ড লাইব্রেরিতে থাকা **`sqlite3`** ব্যবহার করে কোনো আলাদা সার্ভার ছাড়াই হালকা ও দ্রুতগতির রিলেশনাল ডেটাবেজ অ্যাপ্লিকেশন তৈরি করা যায়।
* **CRUD:** **C**reate (`INSERT`), **R**ead (`SELECT`), **U**pdate (`UPDATE`), **D**elete (`DELETE`)।

```python
import sqlite3

# ১. সংযোগ তৈরি ও কার্সর নেওয়া
conn = sqlite3.connect("inventory.db")
cur = conn.cursor()

# ২. টেবিল তৈরি (Create Table)
cur.execute("""
CREATE TABLE IF NOT EXISTS products (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    price REAL NOT NULL,
    qty INTEGER DEFAULT 0
)
""")

# ৩. ডেটা ইনসার্ট (Create) - SQL Injection রোধে '?' প্লেসহোল্ডার ব্যবহার
cur.execute("INSERT INTO products (name, price, qty) VALUES (?, ?, ?)", ("Arduino Uno", 850.0, 25))
conn.commit()

# ৪. ডেটা পড়া (Read)
cur.execute("SELECT id, name, price, qty FROM products")
for row in cur.fetchall():
    print(row)

# ৫. ডেটা আপডেট ও ডিলিট
cur.execute("UPDATE products SET qty = ? WHERE name = ?", (30, "Arduino Uno"))
conn.commit()
conn.close()
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. CRUD বলতে কী বোঝায়? প্রতিটি অপারেশনের SQL কমান্ড লেখো।
2. SQLite ডেটাবেজে SQL Injection রোধে কেন `?` প্লেসহোল্ডার (Parameterized Query) ব্যবহার করা হয়?
3. একটি স্টুডেন্ট টেবিল তৈরি করে ২টি রেকর্ড ইনসার্ট ও প্রিন্ট করার পাইথন কোড লেখো।
