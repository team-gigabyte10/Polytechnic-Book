# অধ্যায় ৩: কন্টেন্ট ম্যানেজমেন্ট সিস্টেম ও cPanel (CMS & cPanel Management)

## ৩.১ কন্টেন্ট ম্যানেজমেন্ট সিস্টেম (CMS)
**CMS (Content Management System)** হলো এমন একটি সফটওয়্যার প্ল্যাটফর্ম যার মাধ্যমে গভীর প্রোগ্রামিং কোড না লিখেই গ্রাফিক্যাল ড্যাশবোর্ডের সাহায্যে ওয়েবসাইটের কনটেন্ট তৈরি, সম্পাদনা ও প্রকাশ করা যায়। যেমন: **WordPress** (সবচেয়ে জনপ্রিয়), Joomla, Drupal, Shopify।

**CMS ব্যবহারের সুবিধা:**
- দ্রুত ওয়েবসাইট ডেভেলপমেন্ট ও কম খরচ।
- হাজার হাজার রেডিমেড **Theme** (ডিজাইন) ও **Plugin** (অতিরিক্ত ফিচার, যেমন: WooCommerce, Yoast SEO)।
- একাধিক ইউজার রোল (Admin, Editor, Author) ম্যানেজমেন্ট।

**অসুবিধা:** থার্ড-পার্টি প্লাগিন আপডেট না রাখলে সিকিউরিটি ঝুঁকি বাড়ে এবং অতিরিক্ত প্লাগিনে সাইট ধীর হতে পারে।

![চিত্র ৩.১: CMS ওয়ার্কফ্লো ও cPanel ড্যাশবোর্ড কম্পোনেন্ট](../figures/fig-04-cms-and-cpanel-workflow.svg)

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
