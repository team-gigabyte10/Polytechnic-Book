# অধ্যায় ৬: ওয়েব সিকিউরিটি ও সার্চ ইঞ্জিন অপ্টিমাইজেশন (Web Security & SEO)

## ৬.১ ওয়েব অ্যাপ্লিকেশন সিকিউরিটি (Web Security)
ইন্টারনেটে লাইভ ওয়েবসাইটকে হ্যাকার ও ম্যালওয়্যার থেকে সুরক্ষিত রাখার প্রক্রিয়াকে **ওয়েব সিকিউরিটি** বলে। প্রধান ঝুঁকিসমূহ (OWASP Top 10) ও প্রতিকার:
1. **SQL Injection (SQLi):** ইনপুট ফিল্ডে ক্ষতিকর SQL কোড দিয়ে ডেটাবেস হ্যাক করা। -> *প্রতিকার:* **PreparedStatement / Parameterized Query** এবং Input Validation।
2. **XSS (Cross-Site Scripting):** ওয়েবপেজে ক্ষতিকর JavaScript ইনজেক্ট করা। -> *প্রতিকার:* Output Encoding / HTML Escaping ও Content Security Policy (CSP)।
3. **CSRF (Cross-Site Request Forgery):** ব্যবহারকারীর অজান্তে অনুমোদিত রিকোয়েস্ট পাঠানো। -> *প্রতিকার:* **CSRF Token** ব্যবহার।
4. **DDoS (Distributed Denial of Service):** অতিরিক্ত ভুয়া ট্রাফিক পাঠিয়ে সার্ভার ডাউন করা। -> *প্রতিকার:* Cloudflare WAF, Rate Limiting এবং AV Filtering।

![চিত্র ৬.১: ওয়েব সিকিউরিটি ঝুঁকি-প্রতিকার ও SEO-এর মূল স্তম্ভ](../figures/fig-07-web-security-and-seo-pillars.svg)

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
