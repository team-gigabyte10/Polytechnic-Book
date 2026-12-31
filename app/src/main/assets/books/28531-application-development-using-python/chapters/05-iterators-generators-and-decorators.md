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
