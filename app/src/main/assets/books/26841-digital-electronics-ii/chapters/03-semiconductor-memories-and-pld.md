# অধ্যায় ৩: সেমিকন্ডাক্টর মেমোরি ও PLD
## (Semiconductor Memories and Programmable Logic Devices)

### ৩.১ মেমোরি শ্রেণিবিভাগ ও ক্যাপাসিটি হিসাব
1. **RAM (Random Access Memory — Volatile):** পড়া ও লেখা উভয়ই যায়; বিদ্যুৎ চলে গেলে ডেটা মুছে যায়।
   * **SRAM (Static RAM):** ফ্লিপ-ফ্লপ দিয়ে তৈরি; অতি দ্রুত (Cache Memory)।
   * **DRAM (Dynamic RAM):** ক্যাপাসিটর দিয়ে তৈরি; রিফ্রেশিং প্রয়োজন হয় (Main RAM)।
2. **ROM (Read-Only Memory — Non-Volatile):** স্থায়ী মেমোরি। প্রকারভেদ: **PROM**, **EPROM** (UV আলোতে মোছা যায়), **EEPROM** (বৈদ্যুতিকভাবে মোছা যায়) ও **Flash Memory** (USB/SSD)।

**মেমোরি ক্যাপাসিটি ও অ্যাড্রেস লাইন সূত্র:**
$$\text{Memory Capacity} = 2^A \times D\text{ bits}$$
যেখানে, $A$ = অ্যাড্রেস লাইন সংখ্যা এবং $D$ = ডেটা লাইন সংখ্যা।
* **উদাহরণ:** $4\text{ KB}$ ($4 \times 1024 \times 8$) মেমোরির জন্য $4096 = 2^{12}$ হওয়ায় **১২টি অ্যাড্রেস লাইন** ও **৮টি ডেটা লাইন** প্রয়োজন।

---

### ৩.২ প্রোগ্রামেবল লজিক ডিভাইস (PLDs: PLA, PAL, GAL)
কম্বিনেশনাল ও সিকোয়েন্সিয়াল লজিক সার্কিট সহজে বাস্তবায়নের জন্য PLD ব্যবহৃত হয়:
1. **PROM:** ফিক্সড `AND` অ্যারে + প্রোগ্রামেবল `OR` অ্যারে।
2. **PAL (Programmable Array Logic):** প্রোগ্রামেবল `AND` অ্যারে + ফিক্সড `OR` অ্যারে (দ্রুত ও সস্তা)।
3. **PLA (Programmable Logic Array):** প্রোগ্রামেবল `AND` অ্যারে + প্রোগ্রামেবল `OR` অ্যারে (সবচেয়ে নমনীয়)।
4. **GAL (Generic Array Logic):** রি-প্রোগ্রামেবল EEPROM-ভিত্তিক উন্নত PAL।

![Memory Hierarchy and PLD Architecture](../figures/fig-04-memory-hierarchy-and-pld.svg)

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. SRAM ও DRAM-এর মধ্যে পার্থক্য লেখো।
2. $16\text{ K} \times 8$ মেমোরি চিপে কয়টি অ্যাড্রেস লাইন ও কয়টি ডেটা লাইন থাকবে? *(উত্তর: ১৪টি অ্যাড্রেস, ৮টি ডেটা)*
3. PLA এবং PAL-এর গঠনের মূল পার্থক্য চিত্রসহ লেখো।
