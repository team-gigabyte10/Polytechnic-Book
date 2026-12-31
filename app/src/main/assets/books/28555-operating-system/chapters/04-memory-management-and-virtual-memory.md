# অধ্যায় ৪: মেমোরি ম্যানেজমেন্ট ও ভার্চুয়াল মেমোরি (Memory & Virtual Memory)

## ৪.১ মেমোরি বরাদ্দ, পেজিং ও সেগমেন্টেশন
- **Contiguous Allocation ও Fragmentation:** মেমোরির ভেতরে অব্যবহৃত ক্ষুদ্র ক্ষুদ্র ফাঁকা জায়গাকে **Internal** (নির্দিষ্ট ব্লকের ভেতরে) ও **External Fragmentation** (ব্লকের বাইরে) বলে।
- **Paging:** ফিজিক্যাল মেমোরিকে সমান আকারের **Frame** এবং লজিক্যাল মেমোরিকে সমান আকারের **Page**-এ ভাগ করা হয়। **Page Table** লজিক্যাল অ্যাড্রেসকে ফিজিক্যাল অ্যাড্রেসে রূপান্তর করে (External Fragmentation দূর করে)। **TLB (Translation Lookaside Buffer)** দ্রুত ক্যাশ হিসেবে কাজ করে।
- **Segmentation:** প্রোগ্রামকে যৌক্তিক অংশে (যেমন: Code, Data, Stack) ভাগ করা হয়।

![চিত্র ৪.১: পেজিং, পেজ টেবিল ও ভার্চুয়াল মেমোরি কৌশল](../figures/fig-05-paging-and-virtual-memory.svg)

---

## ৪.২ ভার্চুয়াল মেমোরি ও পেজ রিপ্লেসমেন্ট (Virtual Memory & Page Replacement)
**Virtual Memory** এমন একটি কৌশল যার মাধ্যমে ফিজিক্যাল RAM-এর চেয়েও বড় আকারের প্রোগ্রাম রান করা যায় (ডিস্কের Swap স্পেস ব্যবহার করে **Demand Paging**-এর মাধ্যমে)। যখন কোনো প্রয়োজনীয় পেজ RAM-এ না থাকে, তখন **Page Fault** ঘটে।

**Page Replacement Algorithms:**
1. **FIFO (First-In, First-Out):** সবচেয়ে পুরোনো পেজটি সরানো হয় (Belady's Anomaly ঘটতে পারে)।
2. **Optimal:** ভবিষ্যতে যে পেজটি সবচেয়ে দেরিতে লাগবে তা সরানো হয় (তাত্ত্বিক সেরা)।
3. **LRU (Least Recently Used):** সবচেয়ে বেশি সময় ধরে অব্যবহৃত পেজটি সরানো হয় (বাস্তবে বহুল ব্যবহৃত)।

---

## অনুশীলনী (Questions)
1. Internal ও External Fragmentation-এর মধ্যে পার্থক্য লেখো।
2. Paging কীভাবে কাজ করে? Page Table ও TLB-এর ভূমিকা লেখো।
3. Virtual Memory ও Page Fault কী? FIFO ও LRU পেজ রিপ্লেসমেন্টের তুলনা করো।
