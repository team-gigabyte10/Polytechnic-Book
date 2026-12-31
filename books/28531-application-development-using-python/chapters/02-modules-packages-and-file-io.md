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

![Modules and Packages Structure](../figures/fig-02-modules-and-packages-structure.svg)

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
