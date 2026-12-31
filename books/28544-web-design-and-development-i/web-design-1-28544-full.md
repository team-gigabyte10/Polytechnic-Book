# ওয়েব ডিজাইন অ্যান্ড ডেভেলপমেন্ট-১ (28544)
## বাংলাদেশ কারিগরি শিক্ষা বোর্ড (BTEB) — প্রবিধান ২০২২

### বিষয় পরিচিতি (Subject Overview)
* **টেকনোলজি:** কম্পিউটার সায়েন্স অ্যান্ড টেকনোলজি (CST — ৪র্থ সেমিস্টার)
* **বিষয় কোড (Subject Code):** `28544`
* **T-P-C:** `1 - 6 - 3` (তত্ত্বীয় ১ পিরিয়ড, ব্যবহারিক ৬ পিরিয়ড, ক্রেডিট ৩)
* **সর্বমোট নম্বর (Total Marks):** `150`
  * **তত্ত্বীয় (Theory):** `50` নম্বর (TC `20` + TF `30`)
  * **ব্যবহারিক (Practical):** `100` নম্বর (PC `50` + PF `50`)

![28544 Web Design-I Syllabus Map](figures/fig-01-web-design1-syllabus-map.svg)

---

### লক্ষ্য ও উদ্দেশ্য (Aims & Objectives)
১. ওয়েব ব্রাউজার, ওয়েব সার্ভার, HTTP/HTTPS প্রোটোকল এবং স্ট্যাটিক বনাম ডাইনামিক ওয়েবসাইটের ধারণা লাভ করা।
২. UI/UX ডিজাইন, ওয়্যারফ্রেমিং এবং সেমান্টিক **HTML5** ট্যাগ ব্যবহার করে ওয়েব পেজের কাঠামো তৈরি করা।
৩. **CSS3**, Box Model, Flexbox, Media Queries এবং **Bootstrap/Tailwind** ফ্রেমওয়ার্ক দিয়ে রেসপনসিভ ওয়েবসাইট ডিজাইন করা।
৪. **JavaScript** ও **jQuery** ব্যবহার করে DOM ম্যানিপুলেশন, ইভেন্ট হ্যান্ডলিং এবং ফর্ম ভ্যালিডেশন করা।
৫. **PHP** দিয়ে সার্ভার-সাইড স্ক্রিপ্টিং এবং **AJAX, JSON ও REST API**-এর মাধ্যমে CRUD ওয়ার্কফ্লো তৈরি করা।

---

### অধ্যায়ভিত্তিক সূচিপত্র (Table of Contents)
| অধ্যায় | শিরোনাম | মূল আলোচ্য বিষয় |
| :---: | :--- | :--- |
| **১** | ওয়েব টেকনোলজি ও ক্লায়েন্ট-সার্ভার মডেল | ব্রাউজার, সার্ভার, HTTP, স্ট্যাটিক ও ডাইনামিক সাইট |
| **২** | UI/UX এবং HTML5 সেমান্টিক মার্কআপ | UI vs UX, ওয়্যারফ্রেম, `<header>`, `<nav>`, `<main>`, ফর্ম |
| **৩** | CSS3, রেসপনসিভ ডিজাইন ও ফ্রেমওয়ার্ক | Box Model, Flexbox, Media Query, Bootstrap Grid |
| **৪** | JavaScript ও jQuery (ক্লায়েন্ট-সাইড) | DOM ম্যানিপুলেশন, ইভেন্ট, ফর্ম ভ্যালিডেশন, jQuery |
| **৫** | PHP (সার্ভার-সাইড স্ক্রিপ্টিং) | সিনট্যাক্স, ভেরিয়েবল, `$_GET` ও `$_POST` ফর্ম হ্যান্ডলিং |
| **৬** | AJAX, JSON, API ও CRUD | অ্যাসিঙ্ক্রোনাস রিকোয়েস্ট, JSON ফরম্যাট, REST API ও CRUD |
| **৭** | ব্যবহারিক ও বোর্ড মডেল প্রশ্নোত্তর | ওয়েব প্রজেক্ট ল্যাব ও ৩০ নম্বরের বোর্ড মডেল প্রশ্নপত্র |

---

# অধ্যায় ১: ওয়েব টেকনোলজি ও ক্লায়েন্ট-সার্ভার মডেল
## (Web Technology, Client-Server Architecture and HTTP)

### ১.১ ওয়েব টেকনোলজি, ব্রাউজার ও ওয়েব সার্ভার
* **ওয়েবসাইট (Website):** একই ডোমেইনের অধীনে পরস্পর সম্পর্কিত ওয়েব পেজের সমষ্টি।
* **ওয়েব ব্রাউজার (Client):** Chrome, Firefox বা Edge-এর মতো সফটওয়্যার, যা HTML/CSS/JS রেন্ডার করে প্রদর্শন করে।
* **ওয়েব সার্ভার (Web Server):** Apache, Nginx বা Node.js সার্ভার, যা ক্লায়েন্টের HTTP রিকোয়েস্ট গ্রহণ করে রেসপন্স পাঠায়।
* **ডোমেইন ও DNS:** ডোমেইন নামকে (যেমন: `bteb.gov.bd`) IP ঠিকানায় রূপান্তর করে DNS (Domain Name System)।

![Client Server HTTP Cycle](figures/fig-02-client-server-http-cycle.svg)

---

### ১.২ স্ট্যাটিক বনাম ডাইনামিক ওয়েবসাইট
| বৈশিষ্ট্য | স্ট্যাটিক ওয়েবসাইট (Static) | ডাইনামিক ওয়েবসাইট (Dynamic) |
| :--- | :--- | :--- |
| **প্রযুক্তি** | শুধু HTML, CSS, JavaScript | HTML/CSS/JS + **PHP / Python / Node + Database** |
| **কনটেন্ট** | সবার জন্য একই স্থির কনটেন্ট দেখায় | ব্যবহারকারী ও ডেটাবেজ অনুযায়ী পরিবর্তনশীল |
| **উদাহরণ** | পোর্টফোলিও, তথ্যমূলক ব্রোশিউর | ই-কমার্স, ফেসবুক, অনলাইন বইয়ের দোকান |

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. ক্লায়েন্ট-সার্ভার আর্কিটেকচারে HTTP Request ও Response কীভাবে কাজ করে?
2. স্ট্যাটিক ও ডাইনামিক ওয়েবসাইটের মধ্যে ৩টি পার্থক্য লেখো।
3. ওয়েব ব্রাউজার ও ওয়েব সার্ভারের ভূমিকা কী?

---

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

![HTML5 Semantic Page Layout](figures/fig-03-html5-semantic-page-layout.svg)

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

---

# অধ্যায় ৩: CSS3, রেসপনসিভ ডিজাইন ও ফ্রেমওয়ার্ক
## (CSS3 Box Model, Flexbox, Media Queries and Frameworks)

### ৩.১ CSS3 বক্স মডেল ও সিলেক্টর (Box Model)
HTML-এর প্রতিটি এলিমেন্টকে একটি আয়তাকার বক্স হিসেবে ধরা হয়, যার ৪টি স্তর আছে:
**Content** $\rightarrow$ **Padding** (ভিতরের ফাঁকা জায়গা) $\rightarrow$ **Border** (সীমানা) $\rightarrow$ **Margin** (বাইরের ফাঁকা জায়গা)।

![CSS Box Model and Flexbox](figures/fig-04-css-box-model-and-flexbox.svg)

---

### ৩.২ Flexbox ও রেসপনসিভ ডিজাইন (Media Queries)
* **Flexbox:** এক-মাত্রিক (Row/Column) রেসপনসিভ লেআউট তৈরির আধুনিক পদ্ধতি (`display: flex; justify-content: center;`)।
* **Media Query:** মোবাইল, ট্যাবলেট ও ডেস্কটপের স্ক্রিন সাইজ অনুযায়ী ভিন্ন CSS প্রয়োগ করে:
```css
@media (max-width: 768px) {
    .container { flex-direction: column; }
}
```
* **CSS ফ্রেমওয়ার্ক:** **Bootstrap** (১২-কলাম গ্রিড সিস্টেম: `col-md-6`, `btn-primary`) এবং **Tailwind CSS** (Utility-first ফ্রেমওয়ার্ক) দ্রুত রেসপনসিভ UI তৈরিতে ব্যবহৃত হয়।

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. CSS Box Model-এর ৪টি স্তর চিত্রসহ বর্ণনা করো।
2. রেসপনসিভ ওয়েব ডিজাইনে `@media` কোয়েরির ভূমিকা কী?
3. Bootstrap-এর ১২-কলাম গ্রিড সিস্টেম কীভাবে কাজ করে?

---

# অধ্যায় ৪: ক্লায়েন্ট-সাইড স্ক্রিপ্টিং — JavaScript ও jQuery
## (Client-Side Scripting: JavaScript, DOM and jQuery)

### ৪.১ জাভাস্ক্রিপ্ট ও DOM ম্যানিপুলেশন
**DOM (Document Object Model)** হলো ব্রাউজারে HTML পেজের একটি ট্রি-ভিত্তিক অবজেক্ট রিপ্রেজেন্টেশন। জাভাস্ক্রিপ্ট দিয়ে DOM পরিবর্তন করে পেজকে ইন্টারেক্টিভ করা হয়।

![DOM Tree and Event Handling](figures/fig-05-dom-tree-and-event-handling.svg)

```javascript
// DOM Element নির্বাচন ও ইভেন্ট হ্যান্ডলিং
const btn = document.getElementById("submitBtn");
btn.addEventListener("click", function() {
    document.getElementById("msg").innerText = "Form Submitted!";
});
```

---

### ৪.২ ফর্ম ভ্যালিডেশন ও jQuery
* **ক্লায়েন্ট-সাইড ভ্যালিডেশন:** খালি ইনপুট, পাসওয়ার্ডের দৈর্ঘ্য বা ইমেইল ফরম্যাট সার্ভারের কাছে পাঠানোর আগেই ব্রাউজারে যাচাই করা।
* **jQuery:** জাভাস্ক্রিপ্টের একটি সংক্ষিপ্ত ও জনপ্রিয় লাইব্রেরি (*Write Less, Do More*):
  ```javascript
  $("#hideBtn").click(function() {
      $("#box").fadeOut();
  });
  ```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. DOM বলতে কী বোঝায়? `getElementById()` এবং `querySelector()`-এর কাজ লেখো।
2. ক্লায়েন্ট-সাইড ফর্ম ভ্যালিডেশন কেন প্রয়োজন?
3. jQuery কী এবং এর মূল সুবিধা কী?

---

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

![PHP Form Request Response Flow](figures/fig-06-php-form-request-response.svg)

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

---

# অধ্যায় ৬: ডেটা ম্যানিপুলেশন, AJAX, JSON ও API
## (AJAX, JSON, REST APIs and CRUD Operations)

### ৬.১ AJAX ও JSON পরিচিতি
* **AJAX (Asynchronous JavaScript and XML):** সম্পূর্ণ ওয়েব পেজ রিফ্রেশ (Reload) না করেই ব্যাকগ্রাউন্ডে সার্ভার থেকে ডেটা আনা-নেওয়া করার প্রযুক্তি (আধুনিক `fetch()` API বা jQuery `$.ajax()`)।
* **JSON (JavaScript Object Notation):** API-এর মাধ্যমে ডেটা আদান-প্রদানের সবচেয়ে হালকা ও জনপ্রিয় টেক্সট ফরম্যাট (`key: value` জোড়া)।
  ```json
  { "id": 28544, "subject": "Web Design-I", "credit": 3 }
  ```

![AJAX JSON API CRUD Flow](figures/fig-07-ajax-json-api-crud-flow.svg)

---

### ৬.২ REST API ও CRUD অপারেশন
ওয়েব অ্যাপ্লিকেশনের সাথে ডেটাবেজের (MySQL/SQLite) যোগাযোগের ৪টি মূল অপারেশন ও HTTP মেথড:

| CRUD অপারেশন | HTTP মেথড | SQL কমান্ড | কাজ |
| :--- | :---: | :---: | :--- |
| **Create** | `POST` | `INSERT` | নতুন রেকর্ড তৈরি করা |
| **Read** | `GET` | `SELECT` | ডেটা খুঁজে এনে দেখানো |
| **Update** | `PUT` / `PATCH` | `UPDATE` | বিদ্যমান ডেটা পরিবর্তন করা |
| **Delete** | `DELETE` | `DELETE` | অপ্রয়োজনীয় ডেটা মুছে ফেলা |

```javascript
// Modern Fetch API দিয়ে JSON ডেটা আনা
fetch("api/books.php")
  .then(res => res.json())
  .then(data => console.log(data));
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. AJAX কী? পেজ রিলোড ছাড়া কীভাবে সার্ভার থেকে ডেটা আনা হয়?
2. JSON-এর পূর্ণরূপ ও একটি নমুনা JSON অবজেক্ট লেখো।
3. CRUD-এর সাথে HTTP মেথড (`GET`, `POST`, `PUT`, `DELETE`)-এর সম্পর্ক লেখো।

---

# অধ্যায় ৭: ব্যবহারিক ও বোর্ড মডেল প্রশ্নোত্তর
## (Practicals & BTEB Board Model Questions)

### ৭.১ ব্যবহারিক ও প্রজেক্ট নির্দেশিকা (Practical Syllabus — 100 Marks)
১. Figma/Paper-এ একটি রেসপনসিভ ওয়েবসাইটের ওয়্যারফ্রেম তৈরি।
২. সেমান্টিক **HTML5** (`<header>`, `<nav>`, `<section>`, `<form>`) ও **CSS3** (Flexbox/Grid) দিয়ে মাল্টি-পেজ ওয়েবসাইট ডিজাইন।
৩. **Bootstrap / Tailwind CSS** ব্যবহার করে মোবাইল-ফ্রেন্ডলি নেভিগেশন বার ও কার্ড লেআউট তৈরি।
৪. **JavaScript / jQuery** দিয়ে রিয়েল-টাইম ফর্ম ভ্যালিডেশন ও DOM ইন্টারঅ্যাকশন।
৫. **PHP + MySQL** ব্যবহার করে লগইন/রেজিস্ট্রেশন ও স্টুডেন্ট CRUD প্রজেক্ট তৈরি এবং GitHub Pages / লাইভ সার্ভারে হোস্টিং উপস্থাপনা।

![Web Project Development and Hosting Workflow](figures/fig-08-web-project-hosting-workflow.svg)

---

### ৭.২ বোর্ড পরীক্ষার মডেল প্রশ্নপত্র (পূর্ণমান: 30 | সময়: 2 ঘণ্টা)

#### **ক-বিভাগ: অতি-সংক্ষিপ্ত প্রশ্ন (৫ × ১ = ৫ নম্বর)**
১. DNS-এর পূর্ণরূপ কী?
   * **উত্তর:** Domain Name System।
২. HTML5-এর ২টি সেমান্টিক ট্যাগের নাম লেখো।
   * **উত্তর:** `<header>` এবং `<article>`।
৩. CSS Box Model-এর ৪টি স্তর কী কী?
   * **উত্তর:** Content, Padding, Border, Margin।
৪. AJAX-এর পূর্ণরূপ লেখো।
   * **উত্তর:** Asynchronous JavaScript and XML।
৫. PHP-তে `$_POST` ব্যবহারের ১টি সুবিধা লেখো।
   * **উত্তর:** ফর্মের সংবেদনশীল ডেটা URL-এ প্রদর্শিত হয় না (নিরাপদ)।

---

#### **খ-বিভাগ: সংক্ষিপ্ত প্রশ্ন (৫ × ২ = ১০ নম্বর)**
১. স্ট্যাটিক ও ডাইনামিক ওয়েবসাইটের মধ্যে পার্থক্য লেখো।
২. UI ও UX ডিজাইনের মধ্যে সম্পর্ক ও পার্থক্য লেখো।
৩. রেসপনসিভ ডিজাইনে Media Query (`@media`) কীভাবে কাজ করে? উদাহরণ দাও।
৪. JavaScript-এ `addEventListener()`-এর কাজ উদাহরণসহ লেখো।
৫. JSON কী? এর ব্যবহার লেখো।

---

#### **গ-বিভাগ: রচনামূলক প্রশ্ন (৩ × ৫ = ১৫ নম্বর)**
১. HTML5 সেমান্টিক ট্যাগ ও CSS3 Flexbox ব্যবহার করে একটি আধুনিক ওয়েব পেজের লেআউট (Header, Nav, Content, Footer) কোডসহ ডিজাইন করো।
২. JavaScript দিয়ে একটি রেজিস্ট্রেশন ফর্মের (Name, Email, Password) ক্লায়েন্ট-সাইড ভ্যালিডেশন কোড লেখো।
৩. PHP ও JSON ব্যবহার করে একটি CRUD ওয়ার্কফ্লোতে `GET`, `POST`, `PUT` ও `DELETE` রিকোয়েস্টের ভূমিকা ব্যাখ্যা করো।

---

