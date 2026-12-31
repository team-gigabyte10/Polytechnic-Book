# অধ্যায় ৭: ফাংশন ও ভেরিয়েবলের স্কোপ
## (Functions and Scope of Variables)

### ৭.১ ফাংশন (Function) কী এবং কেন প্রয়োজন?
**ফাংশন** হলো নির্দিষ্ট কাজ সম্পাদনের জন্য সংগঠিত ও পুনঃব্যবহারযোগ্য (Reusable) কোড ব্লক।
* **সুবিধা:** কোডের পুনরাবৃত্তি কমায়, বড় প্রোগ্রামকে ছোট মডিউলে ভাগ করে এবং ডিবাগিং সহজ করে।
* **প্রকারভেদ:**
  1. **Built-in Functions:** `print()`, `len()`, `input()`, `max()`, `sum()`।
  2. **User-defined Functions:** `def` কিওয়ার্ড দিয়ে প্রোগ্রামার যে ফাংশন তৈরি করেন।

---

### ৭.২ ফাংশন সংজ্ঞা, প্যারামিটার ও `return`
```python
def add_numbers(a, b=0):    # b=0 হলো Default Parameter
    """দুটি সংখ্যার যোগফল রিটার্ন করে"""
    result = a + b
    return result

ans = add_numbers(12, 8)    # Function Call
print("Sum:", ans)          # Output: Sum: 20
```

![Python Function Call and Scope](../figures/fig-06-python-function-call-stack.svg)

---

### ৭.৩ ভেরিয়েবলের স্কোপ (Local vs Global Scope)
1. **লোকাল ভেরিয়েবল (Local Variable):** ফাংশনের ভিতরে ডিক্লেয়ার করা ভেরিয়েবল, যা কেবল ঐ ফাংশনের ভিতরেই অ্যাক্সেস করা যায়।
2. **গ্লোবাল ভেরিয়েবল (Global Variable):** ফাংশনের বাইরে ডিক্লেয়ার করা ভেরিয়েবল, যা প্রোগ্রামের যেকোনো স্থান থেকে অ্যাক্সেস করা যায়। ফাংশনের ভিতর থেকে গ্লোবাল ভেরিয়েবল পরিবর্তন করতে হলে `global` কিওয়ার্ড ব্যবহার করতে হয়।

```python
x = 50  # Global variable

def demo():
    y = 10  # Local variable
    print("Inside:", x + y)

demo()
print("Outside x:", x)
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. ফাংশন ব্যবহারের ৩টি সুবিধা লেখো।
2. ডিফল্ট প্যারামিটার (Default Parameter) ও `return` স্টেটমেন্টের কাজ উদাহরণসহ লেখো।
3. লোকাল ও গ্লোবাল ভেরিয়েবলের মধ্যে পার্থক্য উদাহরণসহ ব্যাখ্যা করো।
