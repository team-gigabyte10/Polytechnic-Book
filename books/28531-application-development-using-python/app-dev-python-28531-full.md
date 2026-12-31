# অ্যাপ্লিকেশন ডেভেলপমেন্ট ইউজিং পাইথন (28531)
## বাংলাদেশ কারিগরি শিক্ষা বোর্ড (BTEB) — প্রবিধান ২০২২

### বিষয় পরিচিতি (Subject Overview)
* **টেকনোলজি:** কম্পিউটার সায়েন্স অ্যান্ড টেকনোলজি (CST — ৩য় সেমিস্টার)
* **বিষয় কোড (Subject Code):** `28531`
* **T-P-C:** `2 - 3 - 3` (তত্ত্বীয় ২ পিরিয়ড, ব্যবহারিক ৩ পিরিয়ড, ক্রেডিট ৩)
* **সর্বমোট নম্বর (Total Marks):** `150`
  * **তত্ত্বীয় (Theory):** `100` নম্বর (TC `40` + TF `60`)
  * **ব্যবহারিক (Practical):** `50` নম্বর (PC `25` + PF `25`)

![28531 App Dev Using Python Syllabus Map](figures/fig-01-python-appdev-syllabus-map.svg)

---

### লক্ষ্য ও উদ্দেশ্য (Aims & Objectives)
১. অ্যাডভান্সড ফাংশন (`*args`, `**kwargs`, Lambda, Recursion) এবং কাস্টম মডিউল ও প্যাকেজ (`__init__.py`) তৈরি করে মডুলার সফটওয়্যার গঠন করা।
২. অবজেক্ট-ওরিয়েন্টেড প্রোগ্রামিংয়ের (OOP) চারটি স্তম্ভ—Encapsulation, Abstraction, Inheritance এবং Polymorphism বাস্তবায়ন করা।
৩. এক্সেপশন হ্যান্ডলিং (`try-except-finally`), রেগুলার এক্সপ্রেশন (`re`), ইটারেটর, জেনারেটর (`yield`) এবং ডেকোরেটর ব্যবহার করা।
৪. `sqlite3` ডেটাবেজ ব্যবহার করে ইনভেন্টরি বা স্টুডেন্ট ম্যানেজমেন্টের মতো বাস্তব CRUD অ্যাপ্লিকেশন তৈরি করা।
৫. সফটওয়্যারের মান নিশ্চিত করতে `logging` এবং `unittest` ফ্রেমওয়ার্ক প্রয়োগ করা।

---

### অধ্যায়ভিত্তিক সূচিপত্র (Table of Contents)
| অধ্যায় | শিরোনাম | মূল আলোচ্য বিষয় |
| :---: | :--- | :--- |
| **১** | অ্যাডভান্সড ফাংশন ও রিকার্সন | `*args`, `**kwargs`, `lambda`, রিকার্সিভ ফাংশন |
| **২** | মডিউল, প্যাকেজ ও ফাইল অপারেশন | `import`, কাস্টম প্যাকেজ, টেক্সট ও বাইনারি/CSV ফাইল |
| **৩** | অবজেক্ট-ওরিয়েন্টেড প্রোগ্রামিং (OOP) | Class, Object, `__init__`, Inheritance, Polymorphism |
| **৪** | এক্সেপশন হ্যান্ডলিং ও RegEx | `try-except-else-finally`, `raise`, `re.search/findall` |
| **৫** | ইটারেটর, জেনারেটর ও ডেকোরেটর | `__iter__`, `__next__`, `yield`, `@decorator` |
| **৬** | ডেটাবেজ ও অ্যাপ্লিকেশন ডেভেলপমেন্ট | `sqlite3` সংযোগ, CRUD অপারেশন, ইনভেন্টরি ওয়ার্কফ্লো |
| **৭** | লগিং ও ইউনিট টেস্টিং | `logging` লেভেল, `unittest.TestCase`, অ্যাসার্শন |
| **৮** | ব্যবহারিক ও বোর্ড মডেল প্রশ্নোত্তর | ল্যাব প্রজেক্ট ও ৬০ নম্বরের বোর্ড মডেল প্রশ্নপত্র |

---

# অধ্যায় ১: অ্যাডভান্সড ফাংশন ও রিকার্সন
## (Advanced Functions and Recursion)

### ১.১ ফাংশন আর্গুমেন্টের প্রকারভেদ (Types of Arguments)
পাইথনে ফাংশনে ডেটা পাঠানোর ৪টি প্রধান পদ্ধতি রয়েছে:
1. **পজিশনাল আর্গুমেন্ট (Positional):** ক্রম অনুসারে মান পাস হয়।
2. **কিওয়ার্ড আর্গুমেন্ট (Keyword):** প্যারামিটারের নাম উল্লেখ করে মান দেওয়া (`greet(age=20, name="Ali")`)।
3. **ডিফল্ট আর্গুমেন্ট (Default):** মান না দিলে পূর্বনির্ধারিত মান নেয় (`def power(x, n=2):`)।
4. **ভ্যারিয়েবল-লেংথ আর্গুমেন্ট (`*args` ও `**kwargs`):**
   * `*args`: অনির্দিষ্ট সংখ্যক পজিশনাল আর্গুমেন্টকে **Tuple** হিসেবে গ্রহণ করে।
   * `**kwargs`: অনির্দিষ্ট সংখ্যক কিওয়ার্ড আর্গুমেন্টকে **Dictionary** হিসেবে গ্রহণ করে।

```python
def total_marks(*marks, **info):
    print("Student:", info)
    return sum(marks)

print(total_marks(85, 90, 78, name="Hasan", dept="CST"))
```

---

### ১.২ ল্যামডা ফাংশন (Lambda / Anonymous Function)
নামহীন এক-লাইনের সংক্ষিপ্ত ফাংশনকে **Lambda Function** বলে। সিনট্যাক্স: `lambda arguments: expression`।
```python
square = lambda x: x ** 2
print(square(6))  # Output: 36

# map() ও filter() এর সাথে ব্যবহার
nums = [1, 2, 3, 4, 5]
evens = list(filter(lambda n: n % 2 == 0, nums))  # [2, 4]
```

---

### ১.৩ রিকার্সন (Recursion)
যখন কোনো ফাংশন নির্দিষ্ট বেস কেস (Base Case) পূরণ না হওয়া পর্যন্ত **নিজেকেই নিজে কল করে**, তখন তাকে **রিকার্সন** বলে।

```python
def factorial(n):
    if n <= 1:          # Base Case (থামার শর্ত)
        return 1
    return n * factorial(n - 1)  # Recursive Case

print("5! =", factorial(5))  # Output: 120
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. `*args` ও `**kwargs`-এর মধ্যে পার্থক্য উদাহরণসহ লেখো।
2. Lambda ফাংশন কী? `filter()`-এর সাথে একটি উদাহরণ দাও।
3. রিকার্সন কাকে বলে? বেস কেস না দিলে কী সমস্যা হবে?

---

# অধ্যায় ২: মডিউল, প্যাকেজ ও ফাইল অপারেশন
## (Modules, Packages and File Operations)

### ২.১ মডিউল (Module) ও প্যাকেজ (Package)
* **মডিউল (Module):** `.py` এক্সটেনশনযুক্ত একটি পাইথন ফাইল, যাতে ফাংশন, ক্লাস ও ভেরিয়েবল সংরক্ষিত থাকে (যেমন: `math`, `random`, `datetime`)।
* **প্যাকেজ (Package):** একাধিক সম্পর্কিত মডিউলের সমষ্টি বা ফোল্ডার, যার মধ্যে অবশ্যই একটি `__init__.py` ফাইল থাকে।

```python
# কাস্টম মডিউল math_utils.py ব্যবহার
import math
from math import sqrt, pi

print(sqrt(25), pi)
```

![Modules and Packages Structure](figures/fig-02-modules-and-packages-structure.svg)

---

### ২.২ টেক্সট ও বাইনারি ফাইল (Text vs Binary Files)
* **টেক্সট ফাইল (`.txt`, `.csv`, `.json`):** মানুষের পাঠযোগ্য ASCII/UTF-8 ক্যারেক্টার সংরক্ষণ করে।
* **বাইনারি ফাইল (`.bin`, `.dat`, `.jpg`):** `0` ও `1` বাইট ফরম্যাটে ডেটা সংরক্ষণ করে (`'rb'`, `'wb'` মোড)। অবজেক্ট সিরিয়ালাইজেশনের জন্য **`pickle`** মডিউল এবং API ডেটার জন্য **`json`** মডিউল ব্যবহৃত হয়।

```python
import json

data = {"app": "PolyBook", "version": 1.0, "courses": ["28521", "28531"]}
with open("config.json", "w", encoding="utf-8") as f:
    json.dump(data, f, indent=2)

with open("config.json", "r", encoding="utf-8") as f:
    loaded = json.load(f)
    print(loaded["app"])
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. পাইথনে মডিউল ও প্যাকেজের মধ্যে পার্থক্য লেখো। `__init__.py` ফাইলের কাজ কী?
2. টেক্সট ফাইল ও বাইনারি ফাইল হ্যান্ডলিং মোডের তালিকা লেখো।
3. `json.dump()` এবং `json.load()` ফাংশনের কাজ কী?

---

# অধ্যায় ৩: অবজেক্ট-ওরিয়েন্টেড প্রোগ্রামিং (OOP)
## (Object-Oriented Programming in Python)

### ৩.১ ক্লাস, অবজেক্ট ও কনস্ট্রাক্টর (`__init__`)
* **ক্লাস (Class):** অবজেক্ট তৈরির নকশা বা ব্লু-প্রিন্ট (Blueprint)।
* **অবজেক্ট (Object):** ক্লাসের বাস্তব উদাহরণ (Instance), যার নিজস্ব অ্যাট্রিবিউট (Data) ও মেথড (Behavior) থাকে।
* **কনস্ট্রাক্টর (`__init__`):** অবজেক্ট তৈরি হওয়ার সাথে সাথে স্বয়ংক্রিয়ভাবে কল হয় এবং প্রাথমিক মান সেট করে। `self` হলো বর্তমান অবজেক্টের রেফারেন্স।

```python
class Student:
    def __init__(self, name, roll):
        self.name = name
        self.roll = roll

    def display(self):
        print(f"Name: {self.name}, Roll: {self.roll}")

s1 = Student("Tariq", 601234)
s1.display()
```

---

### ৩.২ OOP-এর চারটি প্রধান স্তম্ভ (Four Pillars of OOP)

![Four Pillars of OOP](figures/fig-03-oop-four-pillars.svg)

1. **এনক্যাপসুলেশন (Encapsulation):** ডেটা ও মেথডকে একটি ক্লাসের মধ্যে আবদ্ধ রাখা এবং প্রাইভেট অ্যাট্রিবিউট (`__balance`) ব্যবহার করে সরাসরি অ্যাক্সেস নিয়ন্ত্রণ করা।
2. **অ্যাবস্ট্রাকশন (Abstraction):** জটিল অভ্যন্তরীণ কোড লুকিয়ে কেবল প্রয়োজনীয় ইন্টারফেস প্রদর্শন করা (`abc` মডিউল ও `@abstractmethod`)।
3. **ইনহেরিট্যান্স (Inheritance):** একটি প্যারেন্ট/বেস ক্লাসের বৈশিষ্ট্য চাইল্ড/সাব ক্লাসে উত্তরাধিকার সূত্রে পাওয়া (যেমন: Single, Multilevel, Multiple Inheritance)।
4. **পলিমরফিজম (Polymorphism):** একই মেথড নামের ভিন্ন ভিন্ন রূপে কাজ করা (যেমন: **Method Overriding**)।

```python
class Animal:
    def speak(self):
        return "Sound"

class Dog(Animal):          # Inheritance
    def speak(self):        # Method Overriding (Polymorphism)
        return "Woof!"

print(Dog().speak())        # Output: Woof!
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. ক্লাস, অবজেক্ট এবং `__init__()` কনস্ট্রাক্টরের ভূমিকা উদাহরণসহ লেখো।
2. OOP-এর ৪টি স্তম্ভ সংক্ষেপে ব্যাখ্যা করো।
3. এনক্যাপসুলেশনে প্রাইভেট ভেরিয়েবল (`__var`) কীভাবে তৈরি ও অ্যাক্সেস করা হয়?

---

# অধ্যায় ৪: এক্সেপশন হ্যান্ডলিং ও রেগুলার এক্সপ্রেশন
## (Exception Handling and Regular Expressions)

### ৪.১ এক্সেপশন হ্যান্ডলিং (`try - except - else - finally`)
প্রোগ্রাম চলাকালীন (Runtime) সৃষ্ট ত্রুটি যেমন `ZeroDivisionError`, `ValueError`, `FileNotFoundError` ইত্যাদিকে **এক্সেপশন (Exception)** বলে। এগুলো হ্যান্ডেল না করলে প্রোগ্রাম ক্র্যাশ করে।

* `try`: যে কোডে এরর হতে পারে তা এখানে লেখা হয়।
* `except`: এরর ঘটলে কী ব্যবস্থা নেওয়া হবে তা এখানে থাকে।
* `else`: কোনো এরর না ঘটলে এই ব্লক চলে।
* `finally`: এরর হোক বা না হোক, সবসময় নির্বাহ হয় (ফাইল বা ডেটাবেজ ক্লোজ করার জন্য)।
* `raise`: ইচ্ছাকৃতভাবে কাস্টম এরর ছুড়ে দেওয়ার জন্য।

![Exception Handling Flow](figures/fig-04-exception-handling-flow.svg)

```python
try:
    a = int(input("Enter divisor: "))
    res = 100 / a
except ZeroDivisionError:
    print("Error: শূন্য দিয়ে ভাগ করা যায় না!")
except ValueError:
    print("Error: সঠিক পূর্ণসংখ্যা দিন।")
else:
    print("Result:", res)
finally:
    print("Execution completed.")
```

---

### ৪.২ রেগুলার এক্সপ্রেশন (Regular Expressions — `re` Module)
টেক্সট বা স্ট্রিংয়ের মধ্যে নির্দিষ্ট প্যাটার্ন খোঁজা, যাচাই করা (যেমন: ইমেইল, মোবাইল নম্বর ভ্যালিডেশন) এবং প্রতিস্থাপনের জন্য **`re`** মডিউল ব্যবহৃত হয়:
* `re.search(pattern, text)`: প্রথম ম্যাচ খুঁজে দেয়।
* `re.findall(pattern, text)`: সব ম্যাচ লিস্ট আকারে দেয়।
* `re.sub(pattern, repl, text)`: প্যাটার্ন অনুযায়ী টেক্সট প্রতিস্থাপন করে।

```python
import re
phone = "01712-345678"
if re.match(r"^01[3-9]\d{2}-\d{6}$", phone):
    print("Valid BD Mobile Number")
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. সিনট্যাক্স এরর ও এক্সেপশনের মধ্যে পার্থক্য লেখো।
2. `try`, `except`, `else` এবং `finally` ব্লকের কাজ উদাহরণসহ লেখো।
3. `re.search()` ও `re.findall()`-এর মধ্যে পার্থক্য কী?

---

# অধ্যায় ৫: ইটারেটর, জেনারেটর ও ডেকোরেটর
## (Iterators, Generators and Decorators)

### ৫.১ ইটারেটর (Iterator)
যে অবজেক্টের উপাদানগুলো একে একে অ্যাক্সেস করা যায়, তাকে **ইটারেটর** বলে। এটি দুটি ডান্ডার (Dunder) মেথড বাস্তবায়ন করে:
* `__iter__()`: ইটারেটর অবজেক্ট রিটার্ন করে।
* `__next__()`: পরবর্তী মান রিটার্ন করে; শেষ হলে `StopIteration` এক্সেপশন তোলে।

```python
nums = [10, 20, 30]
it = iter(nums)
print(next(it))  # 10
print(next(it))  # 20
```

---

### ৫.২ জেনারেটর (Generator) ও `yield`
**জেনারেটর** হলো এক ধরনের বিশেষ ফাংশন, যা `return`-এর পরিবর্তে **`yield`** ব্যবহার করে এবং একসাথে সব মান মেমোরিতে না রেখে প্রয়োজন অনুযায়ী একটি করে মান উৎপন্ন করে (Lazy Evaluation)। বড় ডেটাসেটে এটি প্রচুর মেমোরি সাশ্রয় করে।

```python
def even_gen(limit):
    for n in range(2, limit + 1, 2):
        yield n

for val in even_gen(6):
    print(val, end=" ")  # Output: 2 4 6
```

---

### ৫.৩ ডেকোরেটর (Decorator)
যে ফাংশন অন্য একটি ফাংশনকে আর্গুমেন্ট হিসেবে গ্রহণ করে এবং মূল কোড পরিবর্তন না করেই তাতে **নতুন আচরণ বা বৈশিষ্ট্য যোগ করে**, তাকে **ডেকোরেটর** বলে। এটি `@decorator_name` সিনট্যাক্সে ব্যবহৃত হয় (যেমন: লগিং, অথেনটিকেশন চেক)।

```python
def log_call(func):
    def wrapper():
        print("Before calling function...")
        func()
        print("After calling function.")
    return wrapper

@log_call
def say_hello():
    print("Hello Polytechnic!")

say_hello()
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. ইটারেবল (Iterable) ও ইটারেটরের (Iterator) মধ্যে পার্থক্য কী?
2. জেনারেটর ফাংশনে `return`-এর বদলে `yield` ব্যবহারের সুবিধা কী?
3. পাইথনে ডেকোরেটর কীভাবে কাজ করে? একটি উদাহরণ দাও।

---

# অধ্যায় ৬: ডেটাবেজ সংযোগ ও অ্যাপ্লিকেশন ডেভেলপমেন্ট
## (SQLite Database and CRUD Application Workflows)

### ৬.১ অ্যাপ্লিকেশন সফটওয়্যার পরিচিতি
বাস্তব জীবনের সমস্যা সমাধানে নির্মিত সফটওয়্যারকে **অ্যাপ্লিকেশন সফটওয়্যার** বলে—যেমন: ইনভেন্টরি ম্যানেজমেন্ট, সেলস ও বিলিং, স্টুডেন্ট ইনফরমেশন সিস্টেম এবং অ্যাকাউন্টিং সফটওয়্যার।

![Python SQLite App Architecture](figures/fig-05-python-sqlite-app-architecture.svg)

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

---

# অধ্যায় ৭: লগিং ও ইউনিট টেস্টিং
## (Logging and Unit Testing in Python)

### ৭.১ লগিং (`logging` Module)
বড় অ্যাপ্লিকেশনে `print()` ব্যবহারের বদলে প্রোগ্রামের ইভেন্ট, ওয়ার্নিং ও ত্রুটি ফাইলে রেকর্ড করার জন্য **`logging`** মডিউল ব্যবহৃত হয়।

**লগিং-এর ৫টি স্ট্যান্ডার্ড লেভেল (Severity Order):**
1. `DEBUG` (10) — ডিবাগিংয়ের বিস্তারিত তথ্য।
2. `INFO` (20) — স্বাভাবিক কার্যক্রমের তথ্য।
3. `WARNING` (30) — সতর্কবার্তা (ডিফল্ট লেভেল)।
4. `ERROR` (40) — গুরুতর ত্রুটি, তবে প্রোগ্রাম চলছে।
5. `CRITICAL` (50) — মারাত্মক ত্রুটি, প্রোগ্রাম বন্ধ হতে পারে।

```python
import logging

logging.basicConfig(filename="app.log", level=logging.INFO,
                    format="%(asctime)s - %(levelname)s - %(message)s")
logging.info("Application started successfully")
logging.error("Database connection timeout")
```

---

### ৭.২ ইউনিট টেস্টিং (`unittest` Module)
সফটওয়্যারের প্রতিটি ছোট অংশ (ফাংশন বা মেথড) সঠিকভাবে কাজ করছে কি না তা স্বয়ংক্রিয়ভাবে যাচাই করার প্রক্রিয়াকে **ইউনিট টেস্টিং (Unit Testing)** বলে।

```python
import unittest

def add(a, b):
    return a + b

class TestMath(unittest.TestCase):
    def test_add(self):
        self.assertEqual(add(3, 4), 7)
        self.assertNotEqual(add(2, 2), 5)

if __name__ == "__main__":
    unittest.main()
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. সফটওয়্যার ডেভেলপমেন্টে `print()`-এর চেয়ে `logging` ব্যবহার করা উত্তম কেন?
2. লগিং-এর ৫টি লেভেল ক্রমানুসারে লেখো।
3. ইউনিট টেস্টিং কী? `unittest`-এ `assertEqual()` এবং `assertTrue()` মেথডের কাজ লেখো।

---

# অধ্যায় ৮: ব্যবহারিক ও বোর্ড মডেল প্রশ্নোত্তর
## (Practicals & BTEB Board Model Questions)

### ৮.১ ব্যবহারিক ল্যাব নির্দেশিকা (Practical Syllabus — 50 Marks)
১. `*args`, `**kwargs`, Lambda এবং রিকার্সন ব্যবহার করে ফাংশন তৈরি।
২. কাস্টম মডিউল ও প্যাকেজ (`__init__.py`) তৈরি করে মূল প্রোগ্রামে ইমপোর্ট করা।
৩. JSON ও CSV ফাইল পড়া ও লেখার অ্যাপ্লিকেশন।
৪. OOP (Class, Inheritance, Polymorphism) ব্যবহার করে ব্যাংক অ্যাকাউন্ট বা লাইব্রেরি সিস্টেম তৈরি।
৫. `try-except-finally` ও RegEx ব্যবহার করে ইউজার রেজিস্ট্রেশন ভ্যালিডেশন।
৬. `sqlite3` ডেটাবেজ ব্যবহার করে ইনভেন্টরি/স্টুডেন্ট CRUD কনসোল অ্যাপ্লিকেশন তৈরি।
৭. `unittest` দিয়ে মূল ফাংশনগুলোর অটোমেটেড টেস্ট লেখা।

---

### ৮.২ বোর্ড পরীক্ষার মডেল প্রশ্নপত্র (পূর্ণমান: 60 | সময়: 3 ঘণ্টা)

#### **ক-বিভাগ: অতি-সংক্ষিপ্ত প্রশ্ন (১০ × ১ = ১০ নম্বর)**
১. `*args` ও `**kwargs` কী ধরনের ডেটা গ্রহণ করে?
   * **উত্তর:** `*args` Tuple এবং `**kwargs` Dictionary।
২. ল্যামডা ফাংশনের সিনট্যাক্স লেখো।
   * **উত্তর:** `lambda arguments: expression`।
৩. পাইথনে প্যাকেজ চেনার জন্য ফোল্ডারে কোন ফাইল থাকতে হয়?
   * **উত্তর:** `__init__.py`।
৪. OOP-এ কনস্ট্রাক্টর মেথডের নাম কী?
   * **উত্তর:** `__init__(self, ...)`।
৫. পাইথনে প্রাইভেট অ্যাট্রিবিউট কীভাবে লেখা হয়?
   * **উত্তর:** নামের আগে ডাবল আন্ডারস্কোর (`__name`) দিয়ে।
৬. এক্সেপশন হ্যান্ডলিংয়ে কোন ব্লক সবসময় নির্বাহ হয়?
   * **উত্তর:** `finally` ব্লক।
৭. রেগুলার এক্সপ্রেশনের জন্য কোন মডিউল ইমপোর্ট করতে হয়?
   * **উত্তর:** `import re`।
৮. জেনারেটর ফাংশনে কোন কিওয়ার্ড ব্যবহৃত হয়?
   * **উত্তর:** `yield`।
৯. SQLite ডেটাবেজে পরিবর্তন স্থায়ী করতে কোন মেথড কল করতে হয়?
   * **উত্তর:** `conn.commit()`।
১০. `logging`-এর সর্বোচ্চ সিভিয়ারিটি লেভেল কোনটি?
    * **উত্তর:** `CRITICAL`।

---

#### **খ-বিভাগ: সংক্ষিপ্ত প্রশ্ন (১০ × ২ = ২০ নম্বর)**
১. রিকার্সন কী? রিকার্সিভ ফাংশন ব্যবহার করে ফিবোনাচ্চি সংখ্যা নির্ণয়ের কোড লেখো।
২. মডিউল ও প্যাকেজের মধ্যে পার্থক্য লেখো।
৩. ক্লাস ও অবজেক্টের মধ্যে পার্থক্য উদাহরণসহ লেখো।
৪. এনক্যাপসুলেশন ও অ্যাবস্ট্রাকশন বলতে কী বোঝায়?
৫. `try-except-else-finally` ব্লকের প্রবাহচিত্র বর্ণনা করো।
৬. ইমেইল বা মোবাইল নম্বর যাচাইয়ের জন্য একটি RegEx উদাহরণ লেখো।
৭. জেনারেটর ও সাধারণ ফাংশনের মধ্যে পার্থক্য লেখো।
৮. ডেকোরেটর কী এবং কোথায় ব্যবহৃত হয়?
৯. `sqlite3` দিয়ে একটি টেবিল তৈরি ও ডেটা ইনসার্ট করার কোড লেখো।
১০. `unittest.TestCase` ব্যবহার করে একটি ফাংশন টেস্ট করার কোড লেখো।

---

#### **গ-বিভাগ: রচনামূলক প্রশ্ন (৫ × ৬ = ৩০ নম্বর)**
১. OOP-এর চারটি স্তম্ভ (Encapsulation, Abstraction, Inheritance, Polymorphism) পাইথন কোডের উদাহরণসহ আলোচনা করো।
২. পাইথনে ফাইল হ্যান্ডলিং (Text, Binary, JSON) ও এক্সেপশন হ্যান্ডলিং একত্রে ব্যবহার করে একটি নিরাপদ ডেটা সংরক্ষণ প্রোগ্রাম লেখো।
৩. ইটারেটর, জেনারেটর ও ডেকোরেটরের কার্যপ্রণালি বাস্তব উদাহরণসহ ব্যাখ্যা করো।
৪. `sqlite3` ডেটাবেজ ব্যবহার করে একটি পূর্ণাঙ্গ **Student Management CRUD** (Create, Read, Update, Delete) অ্যাপ্লিকেশনের কোড লেখো।
৫. সফটওয়্যার ডেভেলপমেন্টে লগিং (`logging`) ও ইউনিট টেস্টিং (`unittest`)-এর গুরুত্ব এবং প্রয়োগ পদ্ধতি উদাহরণসহ বর্ণনা করো।

---

