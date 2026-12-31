# অধ্যায় ৫: সার্ভার-সাইড স্ক্রিপ্টিং — PHP
## (Server-Side Scripting with PHP)

### ৫.১ পিএইচপি (PHP) পরিচিতি ও সিনট্যাক্স
**PHP (Hypertext Preprocessor)** একটি জনপ্রিয় ওপেন-সোর্স সার্ভার-সাইড স্ক্রিপ্টিং ভাষা, যা Apache সার্ভারে (XAMPP/Laragon) রান হয়ে ডাইনামিক HTML আউটপুট তৈরি করে।
* প্রতিটি PHP স্ক্রিপ্ট `<?php ... ?>` ট্যাগের মধ্যে লেখা হয় এবং ভেরিয়েবলের আগে `$` চিহ্ন থাকে।

```php
<?php
$name = "Polytechnic Student";
$marks = 85;
if ($marks >= 80) {
    echo "Congratulations $name, Grade: A+";
}
?>
```

![PHP Form Request Response Flow](../figures/fig-06-php-form-request-response.svg)

---

### ৫.২ ফর্ম হ্যান্ডলিং: `$_GET` বনাম `$_POST`
HTML ফর্ম থেকে ডেটা সার্ভারে পাঠাতে দুটি প্রধান মেথড ব্যবহৃত হয়:
1. **`$_GET`:** ডেটা URL-এর শেষে Query String হিসেবে যায় (`?user=ali`)। বুকমার্ক করা যায়, তবে পাসওয়ার্ডের জন্য নিরাপদ নয়।
2. **`$_POST`:** ডেটা HTTP Body-তে গোপনে যায়। বড় ডেটা, লগইন ফর্ম ও ডেটাবেজে সেভ করার জন্য নিরাপদ ও উত্তম।

```php
<?php
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    $email = htmlspecialchars($_POST["email"]);
    echo "Registered Email: " . $email;
}
?>
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. ক্লায়েন্ট-সাইড স্ক্রিপ্টিং (JS) এবং সার্ভার-সাইড স্ক্রিপ্টিং (PHP)-এর মধ্যে ৩টি পার্থক্য লেখো।
2. `$_GET` এবং `$_POST` সুপারগ্লোবাল অ্যারের মধ্যে পার্থক্য লেখো।
3. `htmlspecialchars()` ফাংশন কেন ব্যবহার করা হয়?
