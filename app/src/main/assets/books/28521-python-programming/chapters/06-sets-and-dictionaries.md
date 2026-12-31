# অধ্যায় ৬: সেট ও ডিকশনারি
## (Sets and Dictionaries)

### ৬.১ সেট (Set) কী?
**সেট** হলো **Unordered (অবিন্যস্ত)**, **Unindexed** এবং **অদ্বিতীয় (No Duplicates)** উপাদানের সংগ্রহ। এটি দ্বিতীয় বন্ধনী `{}` বা `set()` ফাংশন দিয়ে তৈরি হয়।

```python
A = {1, 2, 3, 4}
B = {3, 4, 5, 6}
print("Union:", A | B)                # {1, 2, 3, 4, 5, 6}
print("Intersection:", A & B)         # {3, 4}
print("Difference:", A - B)           # {1, 2}
print("Symmetric Diff:", A ^ B)       # {1, 2, 5, 6}
```

**সেট মেথডস:** `add()`, `remove()`, `discard()`, `union()`, `intersection()`, `difference()`।

---

### ৬.২ ডিকশনারি (Dictionary) কী?
**ডিকশনারি** হলো **`Key: Value` (কী-ভ্যালু)** জোড়ার সমন্বয়ে গঠিত পরিবর্তনযোগ্য (Mutable) ডেটা স্ট্রাকচার। এখানে প্রতিটি `Key` অবশ্যই অদ্বিতীয় (Unique) ও Immutable হতে হয়।

```python
student = {
    "name": "Rahim",
    "dept": "CST",
    "semester": 2,
    "gpa": 3.90
}

print(student["name"])          # Rahim
student["gpa"] = 3.95           # মান আপডেট
student["roll"] = 502145        # নতুন Key:Value যোগ
```

**ডিকশনারির গুরুত্বপূর্ণ মেথডসমূহ:**
* `keys()`: সব `Key`-এর তালিকা দেয়।
* `values()`: সব `Value`-এর তালিকা দেয়।
* `items()`: `(key, value)` টাপলের তালিকা দেয়।
* `get(key)`: নিরাপদভাবে মান পড়ে (Key না থাকলে Error দেয় না, `None` দেয়)।
* `pop(key)`: নির্দিষ্ট Key-সহ আইটেম মুছে ফেলে।

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. পাইথনে সেট ও ডিকশনারির মধ্যে মূল পার্থক্য কী?
2. দুটি সেট `A = {1, 2, 3}` ও `B = {2, 3, 4}`-এর ইউনিয়ন, ইন্টারসেকশন ও ডিফারেন্স নির্ণয়ের পাইথন কোড লেখো।
3. ডিকশনারিতে `student["age"]` এবং `student.get("age")` ব্যবহারের মধ্যে পার্থক্য কী?
