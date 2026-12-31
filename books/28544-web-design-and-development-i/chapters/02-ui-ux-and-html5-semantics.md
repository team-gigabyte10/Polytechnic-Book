# অধ্যায় ২: UI/UX এবং HTML5 সেমান্টিক মার্কআপ
## (UI/UX Principles, Wireframing and HTML5 Semantic Elements)

### ২.১ UI ও UX ডিজাইন এবং ওয়্যারফ্রেমিং
* **UI (User Interface):** ওয়েবসাইটের দৃশ্যমান অংশ—বাটন, কালার, টাইপোগ্রাফি, আইকন ও লেআউট।
* **UX (User Experience):** ব্যবহারকারী ওয়েবসাইট ব্যবহার করে কতটা সহজ, দ্রুত ও স্বাচ্ছন্দ্যবোধ করছেন তার সামগ্রিক অভিজ্ঞতা।
* **ওয়্যারফ্রেম (Wireframe):** কোডিং শুরু করার আগে ওয়েব পেজের লেআউটের সাদাকালো স্কেচ বা নকশা (যেমন: Figma-তে তৈরি)।

---

### ২.২ HTML5 সেমান্টিক এলিমেন্ট (Semantic Markup)
অর্থবহ ট্যাগ ব্যবহার করলে ব্রাউজার ও সার্চ ইঞ্জিন (SEO) পেজের কাঠামো সহজে বুঝতে পারে:
* `<header>`, `<nav>`, `<main>`, `<section>`, `<article>`, `<aside>`, `<footer>`।

![HTML5 Semantic Page Layout](../figures/fig-03-html5-semantic-page-layout.svg)

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>PolyBook Portal</title>
</head>
<body>
    <header><h1>PolyBook</h1></header>
    <nav><a href="#books">Books</a></nav>
    <main>
        <section>
            <article><h2>HTML5 Guide</h2></article>
        </section>
    </main>
    <footer><p>&copy; 2026 CST</p></footer>
</body>
</html>
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. UI এবং UX ডিজাইনের মধ্যে মূল পার্থক্য কী?
2. HTML5-এর ৫টি সেমান্টিক ট্যাগের নাম ও কাজ লেখো।
3. ওয়্যারফ্রেমিং কেন ওয়েব ডেভেলপমেন্টের আগে করা হয়?
