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
