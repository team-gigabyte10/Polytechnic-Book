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

![চিত্র ৫.১: ডোমেইন, DNS, ওয়েব হোস্টিং ও SSL/TLS হ্যান্ডশেক](../figures/fig-06-domain-dns-hosting-ssl.svg)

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
