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
