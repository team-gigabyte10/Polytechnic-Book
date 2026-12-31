# অধ্যায় ৫: ফাইল সিস্টেম ও ডিস্ক শিডিউলিং (File System & Disk Scheduling)

## ৫.১ ফাইল সিস্টেম ও অ্যাক্সেস মেথড (File System & Access Methods)
**ফাইল (File)** হলো সেকেন্ডারি স্টোরেজে সংরক্ষিত সম্পর্কিত তথ্যের সমষ্টি। প্রধান ফাইল সিস্টেম: `NTFS`, `FAT32`, `exFAT` (Windows), এবং `ext4`, `XFS` (Linux)।
- **অ্যাক্সেস মেথড:** **Sequential Access** (ক্রমানুসারে পড়া) ও **Direct / Random Access** (সরাসরি নির্দিষ্ট ব্লকে যাওয়া)।
- **ডিরেক্টরি স্ট্রাকচার:** Single-Level, Two-Level, Tree-Structured (আধুনিক OS) এবং Acyclic-Graph।
- **ফাইল অ্যালোকেশন মেথড:** Contiguous, Linked ও Indexed Allocation (`inode` — Linux)।

![চিত্র ৫.১: ফাইল সিস্টেম অ্যালোকেশন ও ডিস্ক শিডিউলিং অ্যালগরিদম](../figures/fig-06-file-system-and-disk-scheduling.svg)

---

## ৫.২ ডিস্ক শিডিউলিং অ্যালগরিদম (Disk Scheduling Algorithms)
হার্ডডিস্কের Read/Write হেডকে সঠিক ট্র্যাকে নেওয়ার সময় (**Seek Time**) কমানোর জন্য ডিস্ক শিডিউলিং ব্যবহৃত হয়:
1. **FCFS:** যে রিকোয়েস্ট আগে আসে সেভাবেই হেড মুভ করে (সিম্পল, কিন্তু Seek Time বেশি)।
2. **SSTF (Shortest Seek Time First):** বর্তমান হেড পজিশনের সবচেয়ে কাছের রিকোয়েস্ট আগে সার্ভিস পায়।
3. **SCAN (Elevator Algorithm):** হেড এক প্রান্ত থেকে অন্য প্রান্তে যায় ও ফিরে আসে, পথে সব রিকোয়েস্ট নেয়।
4. **C-SCAN (Circular SCAN):** একদিকে যাওয়ার সময় সার্ভিস দেয় এবং দ্রুত শুরুতে ফিরে আসে।

---

## অনুশীলনী (Questions)
1. Contiguous, Linked এবং Indexed ফাইল অ্যালোকেশন পদ্ধতির তুলনা করো।
2. Seek Time ও Rotational Latency কী?
3. FCFS, SSTF এবং SCAN ডিস্ক শিডিউলিং অ্যালগরিদম সংক্ষেপে ব্যাখ্যা করো।
