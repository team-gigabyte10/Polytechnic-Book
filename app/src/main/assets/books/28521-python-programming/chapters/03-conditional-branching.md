# অধ্যায় ৩: কন্ডিশনাল ব্রাঞ্চিং
## (Branching / Conditional Statements)

### ৩.১ সিদ্ধান্ত গ্রহণমূলক স্টেটমেন্ট (Decision Making)
প্রোগ্রামে কোনো শর্তের সত্যতা যাচাই করে ভিন্ন ভিন্ন কোড ব্লক নির্বাহ করার প্রক্রিয়াকে **ব্রাঞ্চিং (Branching)** বলে। পাইথনে শর্ত যাচাইয়ের জন্য `if`, `elif` এবং `else` ব্যবহৃত হয়।

![if-elif-else Control Flow](../figures/fig-03-if-elif-else-flow.svg)

---

### ৩.২ `if`, `if-else` এবং `if-elif-else` সিনট্যাক্স

#### ১. `if` স্টেটমেন্ট:
```python
num = 10
if num > 0:
    print("Positive number")
```

#### ২. `if-else` স্টেটমেন্ট:
```python
n = int(input("Enter a number: "))
if n % 2 == 0:
    print("Even (জোড়)")
else:
    print("Odd (বিজোড়)")
```

#### ৩. `if-elif-else` ল্যাডার (গ্রেড নির্ণয়ের প্রোগ্রাম):
```python
marks = int(input("Enter marks (0-100): "))
if marks >= 80:
    print("Grade: A+")
elif marks >= 70:
    print("Grade: A")
elif marks >= 60:
    print("Grade: A-")
elif marks >= 40:
    print("Grade: Pass")
else:
    print("Grade: Fail")
```

---

### ৩.৩ নেস্টেড `if` (Nested `if`)
একটি `if` বা `else` ব্লকের ভিতরে আরেকটি `if` স্টেটমেন্ট থাকলে তাকে **Nested `if`** বলে।

**উদাহরণ — ৩টি সংখ্যার মধ্যে বৃহত্তম সংখ্যা নির্ণয়:**
```python
a, b, c = 15, 25, 10
if a >= b:
    if a >= c:
        print("Largest:", a)
    else:
        print("Largest:", c)
else:
    if b >= c:
        print("Largest:", b)
    else:
        print("Largest:", c)
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. `if-elif-else` স্টেটমেন্টের সিনট্যাক্স ও ফ্লোচার্ট অঙ্কন করো।
2. একটি বছর অধিবর্ষ (Leap Year) কি না তা যাচাইয়ের পাইথন প্রোগ্রাম লেখো।
3. ৩টি সংখ্যার মধ্যে ক্ষুদ্রতম সংখ্যা নির্ণয়ের প্রোগ্রাম লেখো।
