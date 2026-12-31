# ওয়েব ডিজাইন অ্যান্ড ডেভেলপমেন্ট-২ (Web Design & Development-II)
**বিষয় কোড:** `28552` | **প্রবিধান:** ২০২২ (বাংলাদেশ কারিগরি শিক্ষা বোর্ড - BTEB)  
**বিভাগ:** কম্পিউটার সায়েন্স অ্যান্ড টেকনোলজি (CST — ৫ম সেমিস্টার)  
**T-P-C:** `1 - 6 - 3` (তত্ত্বীয় ১ ঘণ্টা, ব্যবহারিক ৬ ঘণ্টা, ক্রেডিট ৩)  
**মোট নম্বর:** ১৫০ (তত্ত্বীয় ৫০ [ধারাবাহিক ২০ + ফাইনাল ৩০] + ব্যবহারিক ১০০ [ধারাবাহিক ৫০ + ফাইনাল ৫০])

---

## ১. বই পরিচিতি (Book Overview)
৪র্থ সেমিস্টারে `28544 Web Design & Development-I`-এ HTML, CSS, Bootstrap ও JavaScript-এর মাধ্যমে স্ট্যাটিক ওয়েবপেজ ডিজাইন শেখার পর, **`28552 Web Design & Development-II`** বিষয়ের মাধ্যমে শিক্ষার্থীরা ডায়নামিক ওয়েবসাইট, ক্লায়েন্ট-সাইড ফ্রেমওয়ার্ক, ডেটাবেস (SQL DDL/DML), CMS (WordPress & cPanel), ই-কমার্স ও পেমেন্ট গেটওয়ে, ডোমেইন-হোস্টিং (SSL/HTTPS), ওয়েব সিকিউরিটি এবং SEO-সহ লাইভ ওয়েবসাইট পাবলিশিং শেখে।

![চিত্র ০.১: ওয়েব ডিজাইন অ্যান্ড ডেভেলপমেন্ট-২ (২৮৫৫২) সিলেবাস মানচিত্র](figures/fig-01-web-dev-2-syllabus-map.svg)

---

## ২. নম্বর বণ্টন (Marks Distribution)

| মূল্যায়নের ধরন | উপাদান | নম্বর | পাস নম্বর |
| :--- | :--- | :---: | :---: |
| **তত্ত্বীয় ধারাবাহিক (TC)** | ক্লাস টেস্ট, কুইজ, অ্যাসাইনমেন্ট | ২০ | ৮ |
| **তত্ত্বীয় সমাপনী (TF)** | বোর্ড ফাইনাল পরীক্ষা | ৩০ | ১২ |
| **ব্যবহারিক ধারাবাহিক (PC)** | ল্যাব ওয়ার্ক, জব শিট, লাইভ প্রজেক্ট | ৫০ | ২০ |
| **ব্যবহারিক সমাপনী (PF)** | বোর্ড ব্যবহারিক পরীক্ষা ও ভাইভা | ৫০ | ২০ |
| **সর্বমোট** | — | **১৫০** | **ক্রেডিট: ৩** |

---

## ৩. অধ্যায়ভিত্তিক সূচিপত্র (Table of Contents)

1. **অধ্যায় ১:** ক্লায়েন্ট-সাইড ফ্রেমওয়ার্ক ও DOM ম্যানিপুলেশন (*Client-side Framework & DOM*)
2. **অধ্যায় ২:** ডায়নামিক ওয়েবসাইট, ফ্রেমওয়ার্ক ও SQL (*Dynamic Website & Database*)
3. **অধ্যায় ৩:** কন্টেন্ট ম্যানেজমেন্ট সিস্টেম ও cPanel (*CMS & cPanel Management*)
4. **অধ্যায় ৪:** ই-কমার্স ও অনলাইন পেমেন্ট সিস্টেম (*E-Commerce & Payment Gateway*)
5. **অধ্যায় ৫:** ডোমেইন, হোস্টিং ও SSL/HTTPS প্রোটোকল (*Domain, Hosting & SSL*)
6. **অধ্যায় ৬:** ওয়েব সিকিউরিটি ও সার্চ ইঞ্জিন অপ্টিমাইজেশন (*Web Security & SEO*)
7. **অধ্যায় ৭:** ব্যবহারিক ল্যাব, লাইভ ডিপ্লয়মেন্ট ও মডেল প্রশ্নাবলি (*Practicals & Model Questions*)

---

# অধ্যায় ১: ক্লায়েন্ট-সাইড ফ্রেমওয়ার্ক ও DOM ম্যানিপুলেশন (Client-side Framework & DOM)

## ১.১ ডকুমেন্ট অবজেক্ট মডেল (DOM - Document Object Model)
ব্রাউজার যখন একটি HTML ডকুমেন্ট লোড করে, তখন সেটি পুরো পেজটিকে একটি **ট্রি স্ট্রাকচার (Tree Structure)** হিসেবে মেমোরিতে তৈরি করে, যাকে **DOM** বলে। JavaScript ব্যবহার করে DOM-এর যেকোনো HTML এলিমেন্ট, অ্যাট্রিবিউট বা CSS স্টাইল ডাইনামিকভাবে পরিবর্তন করা যায়।

**প্রধান DOM সিলেক্টরসমূহ:**
- `document.getElementById("id")`
- `document.querySelector(".class")` / `document.querySelectorAll("tag")`
- `element.innerHTML` / `element.textContent` / `element.style.color`

![চিত্র ১.১: DOM ট্রি স্ট্রাকচার ও ক্লায়েন্ট-সাইড ফ্রেমওয়ার্ক](figures/fig-02-dom-tree-and-client-framework.svg)

---

## ১.২ ক্লায়েন্ট-সাইড ফ্রেমওয়ার্ক ও JavaScript রানটাইম (Client-side Frameworks & Runtime)
বড় ওয়েব অ্যাপ্লিকেশনের UI দ্রুত ও মডুলারভাবে তৈরি করতে **ক্লায়েন্ট-সাইড ফ্রেমওয়ার্ক/লাইব্রেরি** ব্যবহৃত হয়:
- **React.js:** Component-based UI এবং Virtual DOM ব্যবহার করে।
- **Vue.js:** সহজ ও প্রোগ্রেসিভ ফ্রেমওয়ার্ক, Two-way Data Binding সমর্থিত।
- **Angular:** Google-নির্মিত পূর্ণাঙ্গ TypeScript-ভিত্তিক ফ্রেমওয়ার্ক।
- **JavaScript Runtime:** ব্রাউজারের বাইরে সার্ভার বা কম্পিউটারে JS চালানোর জন্য **Node.js** (V8 Engine-ভিত্তিক) ব্যবহৃত হয়।

```javascript
// DOM Manipulation Example
document.getElementById("btnSave").addEventListener("click", () => {
    const title = document.querySelector("#pageTitle");
    title.textContent = "ডাইনামিক আপডেট সফল হয়েছে!";
    title.style.color = "#059669";
});
```

---

## অনুশীলনী (Questions)
1. DOM কী? JavaScript-এর মাধ্যমে DOM এলিমেন্ট সিলেক্ট করার ৪টি মেথড লেখো।
2. Virtual DOM ও Real DOM-এর মধ্যে পার্থক্য কী?
3. ক্লায়েন্ট-সাইড ফ্রেমওয়ার্ক (React/Vue) ব্যবহারের সুবিধাগুলো লেখো।

---

# অধ্যায় ২: ডায়নামিক ওয়েবসাইট, ফ্রেমওয়ার্ক ও SQL (Dynamic Website & Database)

## ২.১ স্ট্যাটিক বনাম ডায়নামিক ওয়েবসাইট (Static vs Dynamic Website)

| বৈশিষ্ট্য | স্ট্যাটিক ওয়েবসাইট (Static) | ডায়নামিক ওয়েবসাইট (Dynamic) |
| :--- | :--- | :--- |
| **বিষয়বস্তু** | সকল ব্যবহারকারীর জন্য একই থাকে | ব্যবহারকারী ও ডেটাবেস অনুযায়ী পরিবর্তিত হয় |
| **প্রযুক্তি** | কেবল HTML, CSS, Client-side JS | PHP/Laravel, Node.js, Django, MySQL/PostgreSQL |
| **ডেটাবেস** | ডেটাবেস প্রয়োজন হয় না | ডেটাবেস অপরিহার্য |
| **উদাহরণ** | পোর্টফোলিও, সাধারণ তথ্যমূলক সাইট | ই-কমার্স, স্টুডেন্ট পোর্টাল, ফেসবুক |

![চিত্র ২.১: স্ট্যাটিক বনাম ডায়নামিক ওয়েব আর্কিটেকচার ও SQL অপারেশন](figures/fig-03-static-vs-dynamic-web-architecture.svg)

---

## ২.২ সার্ভার-সাইড ফ্রেমওয়ার্ক ও ডেটাবেস (DDL & DML)
- **সার্ভার-সাইড ফ্রেমওয়ার্ক:** PHP (Laravel), Python (Django), JavaScript (Express.js / Next.js)। এগুলো MVC (Model-View-Controller) প্যাটার্ন অনুসরণ করে।
- **SQL (Structured Query Language):**
  1. **DDL (Data Definition Language):** টেবিল ও ডেটাবেসের কাঠামো তৈরি/পরিবর্তন করে — `CREATE`, `ALTER`, `DROP`, `TRUNCATE`।
  2. **DML (Data Manipulation Language):** টেবিলের ডেটা পরিচালনা করে — `INSERT`, `UPDATE`, `DELETE`, `SELECT`।

```sql
-- DDL: টেবিল তৈরি
CREATE TABLE products (id INT PRIMARY KEY AUTO_INCREMENT, name VARCHAR(100), price DECIMAL(10,2));
-- DML: ডেটা যোগ ও অনুসন্ধান
INSERT INTO products (name, price) VALUES ('Polytechnic Book', 250.00);
SELECT * FROM products WHERE price > 100;
```

---

## অনুশীলনী (Questions)
1. স্ট্যাটিক ও ডায়নামিক ওয়েবসাইটের মধ্যে ৫টি পার্থক্য লেখো।
2. DDL এবং DML কমান্ডগুলোর নাম ও কাজ উদাহরণসহ লেখো।
3. ডায়নামিক ওয়েবসাইটে MVC আর্কিটেকচার কীভাবে কাজ করে?

---

# অধ্যায় ৩: কন্টেন্ট ম্যানেজমেন্ট সিস্টেম ও cPanel (CMS & cPanel Management)

## ৩.১ কন্টেন্ট ম্যানেজমেন্ট সিস্টেম (CMS)
**CMS (Content Management System)** হলো এমন একটি সফটওয়্যার প্ল্যাটফর্ম যার মাধ্যমে গভীর প্রোগ্রামিং কোড না লিখেই গ্রাফিক্যাল ড্যাশবোর্ডের সাহায্যে ওয়েবসাইটের কনটেন্ট তৈরি, সম্পাদনা ও প্রকাশ করা যায়। যেমন: **WordPress** (সবচেয়ে জনপ্রিয়), Joomla, Drupal, Shopify।

**CMS ব্যবহারের সুবিধা:**
- দ্রুত ওয়েবসাইট ডেভেলপমেন্ট ও কম খরচ।
- হাজার হাজার রেডিমেড **Theme** (ডিজাইন) ও **Plugin** (অতিরিক্ত ফিচার, যেমন: WooCommerce, Yoast SEO)।
- একাধিক ইউজার রোল (Admin, Editor, Author) ম্যানেজমেন্ট।

**অসুবিধা:** থার্ড-পার্টি প্লাগিন আপডেট না রাখলে সিকিউরিটি ঝুঁকি বাড়ে এবং অতিরিক্ত প্লাগিনে সাইট ধীর হতে পারে।

![চিত্র ৩.১: CMS ওয়ার্কফ্লো ও cPanel ড্যাশবোর্ড কম্পোনেন্ট](figures/fig-04-cms-and-cpanel-workflow.svg)

---

## ৩.২ cPanel ও এর প্রধান কম্পোনেন্টসমূহ
**cPanel (Control Panel)** হলো লিনাক্স-ভিত্তিক ওয়েব হোস্টিং ম্যানেজমেন্ট ড্যাশবোর্ড। এর প্রধান অংশগুলো হলো:
1. **Files:** `File Manager` (`public_html` ডিরেক্টরি যেখানে ওয়েবসাইটের ফাইল থাকে), `FTP Accounts`, `Backup`।
2. **Databases:** `MySQL Databases`, `phpMyAdmin` (গ্রাফিক্যাল ডেটাবেস ম্যানেজার)।
3. **Domains:** `Domains`, `Subdomains` (যেমন: `blog.site.com`), `Redirects`।
4. **Email:** `Email Accounts` (কাস্টম ডোমেইন ইমেইল, যেমন: `info@college.edu.bd`)।
5. **Security:** `SSL/TLS`, `ModSecurity`, `IP Blocker`।

---

## অনুশীলনী (Questions)
1. CMS কী? জনপ্রিয় ৩টি CMS-এর নাম এবং WordPress-এর সুবিধা ও অসুবিধা লেখো।
2. cPanel-এ `public_html` ফোল্ডার এবং `phpMyAdmin`-এর কাজ কী?
3. থিম (Theme) ও প্লাগিন (Plugin)-এর মধ্যে পার্থক্য লেখো।

---

# অধ্যায় ৪: ই-কমার্স ও অনলাইন পেমেন্ট সিস্টেম (E-Commerce & Payment Gateway)

## ৪.১ ই-কমার্সের কাঠামো ও ধরন (E-Commerce Models)
ইন্টারনেটের মাধ্যমে পণ্য বা সেবা ক্রয়-বিক্রয় এবং অনলাইন লেনদেন পরিচালনাকারী ওয়েবসাইটকে **ই-কমার্স (Electronic Commerce)** বলে। প্রধান মডেলসমূহ:
1. **B2C (Business to Consumer):** প্রতিষ্ঠান সরাসরি ক্রেতার কাছে বিক্রি করে (যেমন: Daraz, Chaldal)।
2. **B2B (Business to Business):** এক প্রতিষ্ঠান অন্য প্রতিষ্ঠানের কাছে পাইকারি বিক্রি করে।
3. **C2C (Consumer to Consumer):** একজন গ্রাহক অন্য গ্রাহকের কাছে বিক্রি করে (যেমন: Bikroy.com)।
4. **C2B (Consumer to Business):** ফ্রিল্যান্সাররা প্রতিষ্ঠানের কাছে সেবা বিক্রি করে (যেমন: Fiverr)।

**একটি ই-কমার্স সাইটের আবশ্যিক ফিচার:** প্রোডাক্ট ক্যাটালগ ও সার্চ, শপিং কার্ট (Shopping Cart), চেকআউট (Checkout), অর্ডার ট্র্যাকিং ও ইনভয়েস জেনারেশন।

![চিত্র ৪.১: ই-কমার্স চেকআউট ও অনলাইন পেমেন্ট গেটওয়ে প্রবাহ](figures/fig-05-ecommerce-and-payment-flow.svg)

---

## ৪.২ অনলাইন পেমেন্ট গেটওয়ে (Online Payment Gateway)
**Payment Gateway** হলো এমন একটি নিরাপদ ডিজিটাল মাধ্যম যা ক্রেতার পেমেন্ট তথ্য (কার্ড বা মোবাইল ব্যাংকিং) যাচাই করে মার্চেন্টের ব্যাংক অ্যাকাউন্টে অর্থ স্থানান্তর করে।
- **বাংলাদেশি পেমেন্ট গেটওয়ে ও MFS:** bKash, Nagad, Rocket, SSLCommerz, ShurjoPay, AmarPay।
- **আন্তর্জাতিক পেমেন্ট গেটওয়ে:** Stripe, PayPal, Visa/Mastercard।

**নিরাপত্তা মানদণ্ড:** **PCI-DSS (Payment Card Industry Data Security Standard)**, **2FA / OTP ভেরিফিকেশন**, এবং **SSL/TLS এনক্রিপশন**।

---

## অনুশীলনী (Questions)
1. ই-কমার্স কী? B2C, B2B এবং C2C মডেলের উদাহরণসহ ব্যাখ্যা দাও।
2. পেমেন্ট গেটওয়ে কীভাবে কাজ করে? বাংলাদেশের জনপ্রিয় ৩টি পেমেন্ট মাধ্যমের নাম লেখো।
3. ই-কমার্স ওয়েবসাইটে PCI-DSS ও SSL কেন অপরিহার্য?

---

# অধ্যায় ৫: ডোমেইন, হোস্টিং ও SSL/HTTPS প্রোটোকল (Domain, Hosting & SSL)

## ৫.১ ডোমেইন নেম ও DNS (Domain Name & DNS)
- **ডোমেইন নেম (Domain Name):** ওয়েবসাইটের আইপি অ্যাড্রেসের (যেমন: `104.21.45.12`) মানুষের পাঠযোগ্য নাম (যেমন: `bteb.gov.bd`)।
- **ডোমেইনের ধরন:**
  - **TLD (Top-Level Domain):** `.com`, `.org`, `.net`, `.edu`।
  - **ccTLD (Country Code TLD):** `.bd`, `.com.bd`, `.edu.bd`, `.gov.bd`।
  - **Subdomain:** মূল ডোমেইনের অংশ (যেমন: `portal.polytechnic.edu.bd`)।
  - **Addon Domain:** একই হোস্টিং অ্যাকাউন্টে দ্বিতীয় আরেকটি স্বতন্ত্র ডোমেইন হোস্ট করা।
- **DNS (Domain Name System):** ডোমেইন নেমকে সার্ভারের IP অ্যাড্রেসে রূপান্তর করে (`A` রেকর্ড, `CNAME`, `MX`, `NS` রেকর্ড)।

**বাংলাদেশের নিয়ন্ত্রক সংস্থা:**
- **BTCL (Bangladesh Telecommunications Company Limited):** `.bd` এবং `.বাংলা` ডোমেইন নিবন্ধন পরিচালনা করে।
- **BTRC (Bangladesh Telecommunication Regulatory Commission):** দেশের টেলিযোগাযোগ ও ইন্টারনেট খাতের নিয়ন্ত্রক সংস্থা।

![চিত্র ৫.১: ডোমেইন, DNS, ওয়েব হোস্টিং ও SSL/TLS হ্যান্ডশেক](figures/fig-06-domain-dns-hosting-ssl.svg)

---

## ৫.২ ওয়েব হোস্টিংয়ের ধরন (Types of Web Hosting)
1. **Shared Hosting:** একটি সার্ভারের রিসোর্স অনেক ওয়েবসাইট ভাগাভাগি করে (কম দাম, ছোট সাইটের জন্য)।
2. **VPS (Virtual Private Server):** ভার্চুয়াল মেশিনের মাধ্যমে ডেডিকেটেড রিসোর্স ও রুট অ্যাক্সেস।
3. **Dedicated Server:** পুরো ফিজিক্যাল সার্ভার একটি প্রতিষ্ঠানের জন্য।
4. **Cloud Hosting:** একাধিক সার্ভারের ক্লাস্টার (AWS, Google Cloud, Azure) — উচ্চ স্কেলেবিলিটি।

## ৫.৩ HTTP বনাম HTTPS ও SSL/TLS
- **HTTP:** ডেটা প্লেইন টেক্সটে (Unencrypted) আদান-প্রদান হয় (পোর্ট `80`)।
- **HTTPS (HTTP Secure):** **SSL (Secure Sockets Layer)** বা **TLS (Transport Layer Security)** সার্টিফিকেট ব্যবহার করে ব্রাউজার ও সার্ভারের মধ্যে সকল ডেটা এনক্রিপ্ট করে (পোর্ট `443`)।

---

## অনুশীলনী (Questions)
1. ডোমেইন নেম ও DNS কী? Subdomain ও Addon Domain-এর পার্থক্য লেখো।
2. বাংলাদেশের `.bd` ডোমেইন নিবন্ধনে BTCL ও BTRC-এর ভূমিকা কী?
3. Shared Hosting ও Cloud Hosting-এর তুলনামূলক আলোচনা করো এবং HTTPS-এ SSL/TLS-এর কাজ লেখো।

---

# অধ্যায় ৬: ওয়েব সিকিউরিটি ও সার্চ ইঞ্জিন অপ্টিমাইজেশন (Web Security & SEO)

## ৬.১ ওয়েব অ্যাপ্লিকেশন সিকিউরিটি (Web Security)
ইন্টারনেটে লাইভ ওয়েবসাইটকে হ্যাকার ও ম্যালওয়্যার থেকে সুরক্ষিত রাখার প্রক্রিয়াকে **ওয়েব সিকিউরিটি** বলে। প্রধান ঝুঁকিসমূহ (OWASP Top 10) ও প্রতিকার:
1. **SQL Injection (SQLi):** ইনপুট ফিল্ডে ক্ষতিকর SQL কোড দিয়ে ডেটাবেস হ্যাক করা। -> *প্রতিকার:* **PreparedStatement / Parameterized Query** এবং Input Validation।
2. **XSS (Cross-Site Scripting):** ওয়েবপেজে ক্ষতিকর JavaScript ইনজেক্ট করা। -> *প্রতিকার:* Output Encoding / HTML Escaping ও Content Security Policy (CSP)।
3. **CSRF (Cross-Site Request Forgery):** ব্যবহারকারীর অজান্তে অনুমোদিত রিকোয়েস্ট পাঠানো। -> *প্রতিকার:* **CSRF Token** ব্যবহার।
4. **DDoS (Distributed Denial of Service):** অতিরিক্ত ভুয়া ট্রাফিক পাঠিয়ে সার্ভার ডাউন করা। -> *প্রতিকার:* Cloudflare WAF, Rate Limiting এবং AV Filtering।

![চিত্র ৬.১: ওয়েব সিকিউরিটি ঝুঁকি-প্রতিকার ও SEO-এর মূল স্তম্ভ](figures/fig-07-web-security-and-seo-pillars.svg)

---

## ৬.২ সার্চ ইঞ্জিন অপ্টিমাইজেশন (SEO)
**SEO (Search Engine Optimization)** হলো এমন কিছু কৌশল, যার মাধ্যমে একটি ওয়েবসাইট Google বা Bing-এর মতো সার্চ ইঞ্জিনের ফলাফলে (SERP) অর্গানিকভাবে শীর্ষ অবস্থানে আসে।

**SEO-এর ৩টি প্রধান ধরন:**
1. **On-Page SEO:** সঠিক `<title>`, `<meta name="description">`, `<h1>`–`<h3>` হেডিং ট্যাগ, Keyword ব্যবহার এবং ইমেজে `alt` অ্যাট্রিবিউট যুক্ত করা।
2. **Off-Page SEO:** মানসম্মত **Backlink** তৈরি, সোশ্যাল মিডিয়া শেয়ারিং ও ব্র্যান্ড মেনশন।
3. **Technical SEO:** `sitemap.xml`, `robots.txt`, মোবাইল-রেসপনসিভ ডিজাইন, দ্রুত পেজ লোডিং স্পিড এবং **HTTPS** ব্যবহার।

---

## অনুশীলনী (Questions)
1. SQL Injection এবং XSS আক্রমণ কী? এগুলো প্রতিরোধের উপায় লেখো।
2. SEO বলতে কী বোঝো? On-Page, Off-Page ও Technical SEO-এর মধ্যে পার্থক্য লেখো।
3. `robots.txt` এবং `sitemap.xml` ফাইলের কাজ কী?

---

# অধ্যায় ৭: ব্যবহারিক ল্যাব, লাইভ ডিপ্লয়মেন্ট ও মডেল প্রশ্নাবলি (Practicals & Model Questions)

## ৭.১ নির্ধারিত ব্যবহারিক ল্যাবসমূহ (Practicals — ১০০ নম্বর)
1. **Lab 1:** JavaScript DOM ম্যানিপুলেশন ও React/Vue ব্যবহার করে ইন্টারঅ্যাক্টিভ টু-ডু/ফর্ম অ্যাপ তৈরি।
2. **Lab 2:** MySQL-এ DDL ও DML কুয়েরি চালানো এবং PHP/Node.js-এর সাথে ডায়নামিক CRUD পেজ সংযুক্ত করা।
3. **Lab 3:** লোকালহোস্টে (XAMPP/Laragon) অথবা লাইভ **cPanel**-এ WordPress CMS ইনস্টল, থিম ও প্লাগিন কনফিগার করা।
4. **Lab 4:** WooCommerce ব্যবহার করে একটি পূর্ণাঙ্গ **ই-কমার্স ওয়েবসাইট** তৈরি ও টেস্ট পেমেন্ট গেটওয়ে (bKash/SSLCommerz Sandbox) সংযোগ করা।
5. **Lab 5:** ডোমেইন DNS সেটআপ, Subdomain তৈরি, `public_html`-এ ফাইল আপলোড এবং ফ্রি **SSL/TLS (Let's Encrypt)** সক্রিয় করে `HTTPS` চালু করা।
6. **Lab 6:** সাইটের On-Page ও Technical SEO (`meta` ট্যাগ, `sitemap.xml`, `robots.txt`) কনফিগার করা এবং সিকিউরিটি চেক করা।

![চিত্র ৭.১: লোকাল ডেভেলপমেন্ট থেকে লাইভ ওয়েবসাইট ডিপ্লয়মেন্ট পাইপলাইন](figures/fig-08-live-web-deployment-pipeline.svg)

---

## ৭.২ BTEB বোর্ড ফাইনাল পরীক্ষার মডেল প্রশ্ন (৩০ নম্বর)

### ক. অতি সংক্ষিপ্ত প্রশ্ন (১ × ৫ = ৫ নম্বর)
1. DOM-এর পূর্ণরূপ কী? *(উত্তর: Document Object Model)*
2. দুটি DDL কমান্ডের নাম লেখো। *(উত্তর: `CREATE`, `ALTER` / `DROP`)*
3. বাংলাদেশের `.bd` ডোমেইন কোন সংস্থা পরিচালনা করে? *(উত্তর: BTCL)*
4. HTTPS কোন পোর্ট নম্বরে কাজ করে? *(উত্তর: ৪৪৩)*
5. অনাকাঙ্ক্ষিত ফাইল ইনডেক্সিং বন্ধ করতে কোন ফাইল ব্যবহৃত হয়? *(উত্তর: `robots.txt`)*

### খ. সংক্ষিপ্ত প্রশ্ন (২ × ৫ = ১০ নম্বর)
1. স্ট্যাটিক ও ডায়নামিক ওয়েবসাইটের মধ্যে ৪টি পার্থক্য লেখো।
2. cPanel-এ `phpMyAdmin` এবং `File Manager`-এর কাজ লেখো।
3. ই-কমার্সে পেমেন্ট গেটওয়ে কেন ব্যবহার করা হয়?
4. SSL/TLS সার্টিফিকেট কীভাবে ওয়েবসাইটকে সুরক্ষিত রাখে?
5. On-Page SEO-এর ৪টি উপাদান লেখো।

### গ. রচনামূলক প্রশ্ন (৫ × ৩ = ১৫ নম্বর)
1. CMS কী? একটি ই-কমার্স ওয়েবসাইট তৈরিতে WordPress ও পেমেন্ট গেটওয়ে ইন্টিগ্রেশনের ধাপগুলো বর্ণনা করো।
2. ডোমেইন ও ওয়েব হোস্টিং বলতে কী বোঝো? Shared, VPS ও Cloud Hosting-এর তুলনামূলক আলোচনা করো।
3. ওয়েব অ্যাপ্লিকেশনের প্রধান সিকিউরিটি ঝুঁকি (SQLi, XSS, CSRF, DDoS) ও তাদের প্রতিকার বিস্তারিত লেখো।
