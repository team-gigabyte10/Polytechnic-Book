# অধ্যায় ৪: এক্সেপশন হ্যান্ডলিং ও রেগুলার এক্সপ্রেশন
## (Exception Handling and Regular Expressions)

### ৪.১ এক্সেপশন হ্যান্ডলিং (`try - except - else - finally`)
প্রোগ্রাম চলাকালীন (Runtime) সৃষ্ট ত্রুটি যেমন `ZeroDivisionError`, `ValueError`, `FileNotFoundError` ইত্যাদিকে **এক্সেপশন (Exception)** বলে। এগুলো হ্যান্ডেল না করলে প্রোগ্রাম ক্র্যাশ করে।

* `try`: যে কোডে এরর হতে পারে তা এখানে লেখা হয়।
* `except`: এরর ঘটলে কী ব্যবস্থা নেওয়া হবে তা এখানে থাকে।
* `else`: কোনো এরর না ঘটলে এই ব্লক চলে।
* `finally`: এরর হোক বা না হোক, সবসময় নির্বাহ হয় (ফাইল বা ডেটাবেজ ক্লোজ করার জন্য)।
* `raise`: ইচ্ছাকৃতভাবে কাস্টম এরর ছুড়ে দেওয়ার জন্য।

![Exception Handling Flow](../figures/fig-04-exception-handling-flow.svg)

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
