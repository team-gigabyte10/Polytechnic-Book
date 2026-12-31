# অধ্যায় ৩: মেমোরি হায়ারার্কি, ক্যাশ ও I/O সংগঠন (Memory & I/O Organization)

## ৩.১ মেমোরি হায়ারার্কি (Memory Hierarchy)
গতি, ধারণক্ষমতা ও মূল্যের ভারসাম্য রক্ষার জন্য কম্পিউটারে মেমোরিকে পিরামিড আকারে সাজানো হয়:
1. **Registers** (সর্বোচ্চ গতি, সর্বনিম্ন ধারণক্ষমতা, CPU-এর ভেতরে)
2. **Cache Memory (L1, L2, L3)** (SRAM দ্বারা তৈরি, CPU ও RAM-এর মাঝে সেতুবন্ধন)
3. **Main Memory (RAM — DRAM)** ও **ROM**
4. **Secondary Storage (SSD, HDD)** ও **Tertiary Storage** (সর্বনিম্ন গতি, সর্বোচ্চ ধারণক্ষমতা)

![চিত্র ৩.১: মেমোরি হায়ারার্কি পিরামিড ও ক্যাশ ম্যাপিং কৌশল](../figures/fig-04-memory-hierarchy-and-cache.svg)

---

## ৩.২ ক্যাশ মেমোরি ও ম্যাপিং কৌশল (Cache Memory & Mapping)
**Cache Memory** হলো অত্যন্ত দ্রুতগতির **SRAM**, যা **Locality of Reference** নীতির ওপর ভিত্তি করে বারবার ব্যবহৃত ডেটা ও নির্দেশ ধরে রাখে। CPU ক্যাশে ডেটা পেলে **Cache Hit** এবং না পেলে **Cache Miss** হয়।
- **Cache Mapping ৩ প্রকার:** Direct Mapping, Associative Mapping, Set-Associative Mapping।

## ৩.৩ I/O সংগঠন (I/O Mapped vs Memory Mapped)
- **Memory-Mapped I/O:** I/O ডিভাইস ও মেমোরি একই অ্যাড্রেস স্পেস শেয়ার করে।
- **Isolated / I/O-Mapped I/O:** I/O ডিভাইসের জন্য আলাদা অ্যাড্রেস স্পেস ও আলাদা `IN`/`OUT` ইনস্ট্রাকশন থাকে (যেমন: 8086)।
- **DMA (Direct Memory Access):** CPU-এর হস্তক্ষেপ ছাড়াই I/O ডিভাইস ও RAM-এর মধ্যে দ্রুত ডেটা স্থানান্তর।

---

## অনুশীলনী (Questions)
1. মেমোরি হায়ারার্কি পিরামিড এঁকে গতি ও মূল্যের সম্পর্ক ব্যাখ্যা করো।
2. Cache Hit এবং Cache Miss কী? ৩টি Cache Mapping পদ্ধতির নাম লেখো।
3. Memory-Mapped I/O ও Isolated I/O-এর মধ্যে পার্থক্য লেখো।
