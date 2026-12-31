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

![Four Pillars of OOP](../figures/fig-03-oop-four-pillars.svg)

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
