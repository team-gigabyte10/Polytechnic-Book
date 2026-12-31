# অধ্যায় ৪: লুপ ও ইটারেশন
## (Loops and Iteration)

### ৪.১ লুপ (Loop) কী?
নির্দিষ্ট শর্ত পূরণ না হওয়া পর্যন্ত একই কোড ব্লক বারবার নির্বাহ করার প্রক্রিয়াকে **লুপ (Loop)** বা **ইটারেশন (Iteration)** বলে। পাইথনে প্রধানত দুই ধরনের লুপ আছে: `for` লুপ এবং `while` লুপ।

![for and while Loop Flow](../figures/fig-04-for-and-while-loop-flow.svg)

---

### ৪.২ `for` লুপ ও `range()` ফাংশন
সিকোয়েন্স (List, Tuple, String) বা নির্দিষ্ট সংখ্যার পরিসরের উপর পুনরাবৃত্তির জন্য `for` লুপ ব্যবহৃত হয়।
* `range(start, stop, step)`: `start` থেকে শুরু হয়ে `stop - 1` পর্যন্ত `step` ব্যবধানে সংখ্যা তৈরি করে।

```python
# ১ থেকে ১০ পর্যন্ত জোড় সংখ্যার যোগফল
total = 0
for i in range(2, 11, 2):
    total += i
print("Sum of even numbers:", total)  # Output: 30
```

---

### ৪.৩ `while` লুপ (Condition-controlled Loop)
শর্ত `True` থাকা পর্যন্ত `while` লুপ চলতে থাকে। শর্ত `False` না হলে লুপটি অসীম লুপে (Infinite Loop) পরিণত হয়।

```python
# ১ থেকে ৫ পর্যন্ত প্রিন্ট করা
i = 1
while i <= 5:
    print(i)
    i += 1
```

---

### ৪.৪ লুপ নিয়ন্ত্রণ স্টেটমেন্ট (`break`, `continue`, `pass`)
1. **`break`:** লুপের কাজ অসম্পূর্ণ রেখেই তাৎক্ষণিকভাবে লুপ থেকে বের হয়ে যায়।
2. **`continue`:** বর্তমান ইটারেশনের বাকি কোড স্কিপ করে পরবর্তী ইটারেশনে চলে যায়।
3. **`pass`:** কোনো কাজ না করে খালি ব্লক (Placeholder) হিসেবে ব্যবহৃত হয় (Null statement)।

```python
for x in range(1, 7):
    if x == 3:
        continue    # 3 স্কিপ করবে
    if x == 6:
        break       # 6 হলে লুপ থামবে
    print(x, end=" ")
# Output: 1 2 4 5
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. `for` লুপ ও `while` লুপের মধ্যে পার্থক্য লেখো।
2. `range(1, 20, 3)` দ্বারা কোন কোন সংখ্যা উৎপন্ন হবে?
3. `break` ও `continue` স্টেটমেন্টের কাজ উদাহরণসহ লেখো।
4. `for` লুপ ব্যবহার করে একটি সংখ্যার ফ্যাক্টোরিয়াল ($n!$) নির্ণয়ের প্রোগ্রাম লেখো।
