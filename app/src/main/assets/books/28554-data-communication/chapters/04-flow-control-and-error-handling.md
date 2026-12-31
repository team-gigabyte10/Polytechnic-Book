# অধ্যায় ৪: ফ্লো কন্ট্রোল ও ইরর ডিটেকশন-কারেকশন (Flow & Error Control)

## ৪.১ ফ্লো কন্ট্রোল (Flow Control)
প্রেরক যেন প্রাপকের বাফার ধারণক্ষমতার চেয়ে দ্রুতগতিতে ডেটা পাঠিয়ে ডেটা হারিয়ে না ফেলে, সেজন্য **ফ্লো কন্ট্রোল** ব্যবহৃত হয়:
1. **Stop-and-Wait:** প্রেরক একটি ফ্রেম পাঠিয়ে প্রাপকের **ACK (Acknowledgement)**-এর জন্য অপেক্ষা করে। সহজ হলেও ব্যান্ডউইথের অপচয় বেশি।
2. **Sliding Window (Go-Back-N & Selective Repeat):** ACK পাওয়ার আগেই একসাথে একাধিক ফ্রেম ($W$ সংখ্যক) পাঠানো যায়, ফলে নেটওয়ার্ক দক্ষতা অনেক বেড়ে যায়।

## ৪.২ ইরর ডিটেকশন ও কারেকশন (Error Detection & Correction)
ট্রান্সমিশনের সময় নয়েজের কারণে বিট `0` থেকে `1` বা `1` থেকে `0` হয়ে যেতে পারে (**Single-Bit** বা **Burst Error**)।
1. **Parity Bit Check:** ডেটার সাথে একটি অতিরিক্ত বিট যোগ করা হয় যাতে মোট `1`-এর সংখ্যা জোড় (**Even Parity**) বা বিজোড় (**Odd Parity**) হয়।
2. **CRC (Cyclic Redundancy Check):** পলিনোমিয়াল বাইনারি ভাগ (Modulo-2 Division) ব্যবহার করে অত্যন্ত নির্ভরযোগ্য ইরর ডিটেকশন (Ethernet ও Wi-Fi-এ ব্যবহৃত)।
3. **Hamming Code:** এটি একাধারে ইরর শনাক্ত (Detect) ও স্বয়ংক্রিয়ভাবে **সংশোধন (Correct)** করতে পারে ($2^r \ge m + r + 1$)।

![চিত্র ৪.১: ফ্লো কন্ট্রোল প্রোটোকল ও ইরর ডিটেকশন (Parity, CRC, Hamming)](../figures/fig-05-flow-control-and-error-detection.svg)

---

## অনুশীলনী (Questions)
1. Stop-and-Wait এবং Sliding Window ফ্লো কন্ট্রোলের মধ্যে পার্থক্য লেখো।
2. Even Parity ও Odd Parity উদাহরণসহ ব্যাখ্যা করো।
3. CRC এবং Hamming Code-এর মধ্যে মূল পার্থক্য কী?
