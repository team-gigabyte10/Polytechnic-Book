# অধ্যায় ১: ইন্টারফেসিং, বাস ও ডেটা ট্রান্সফার
## (Basics of Interfacing, System Buses and Data Transfer)

### ১.১ পেরিফেরাল ও ইন্টারফেসিং (Peripherals & Interfacing)
* **পেরিফেরাল ডিভাইস:** CPU ও প্রধান মেমোরির বাইরে সংযুক্ত সকল ইনপুট, আউটপুট ও স্টোরেজ যন্ত্রাংশ (যেমন: কিবোর্ড, প্রিন্টার, SSD)।
* **ইন্টারফেসিং (Interfacing):** CPU এবং পেরিফেরাল ডিভাইসের মধ্যে ভোল্টেজ, গতি ও ডেটা ফরম্যাটের পার্থক্য দূর করে নির্ভরযোগ্য যোগাযোগ স্থাপনের হার্ডওয়্যার ও প্রোটোকল ব্যবস্থা।

---

### ১.২ সিস্টেম বাসসমূহ (System Buses)
1. **অ্যাড্রেস বাস (Address Bus):** Unidirectional (একমুখী); CPU থেকে মেমোরি বা I/O-এর ঠিকানা বহন করে।
2. **ডেটা বাস (Data Bus):** Bidirectional (উভমুখী); প্রকৃত ডেটা আদান-প্রদান করে।
3. **কন্ট্রোল বাস (Control Bus):** Read (`RD'`), Write (`WR'`), Clock ও Interrupt সিগন্যাল বহন করে।

![System Buses and Data Transfer Modes](../figures/fig-02-system-buses-and-data-transfer.svg)

---

### ১.৩ I/O ডেটা ট্রান্সফার পদ্ধতি (Data Transfer Modes)
1. **Programmed I/O (Polling):** CPU বারবার স্ট্যাটাস বিট পরীক্ষা করে ডেটা ট্রান্সফার করে; এতে CPU-এর সময় নষ্ট হয়।
2. **Interrupt-Driven I/O:** পেরিফেরাল প্রস্তুত হলে CPU-কে **Interrupt (IRQ)** সিগন্যাল পাঠায়; CPU বর্তমান কাজ থামিয়ে ISR রান করে ডেটা নেয়।
3. **DMA (Direct Memory Access):** **DMA Controller** (যেমন: 8237/8257) CPU-কে ব্যস্ত না রেখে সরাসরি RAM ও I/O ডিভাইসের মধ্যে দ্রুতগতির ব্লক ডেটা ট্রান্সফার করে।

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. পেরিফেরাল ইন্টারফেসিং কেন প্রয়োজন? ৩টি সিস্টেম বাসের কাজ লেখো।
2. Programmed I/O এবং Interrupt-Driven I/O-এর মধ্যে পার্থক্য কী?
3. DMA (Direct Memory Access) কীভাবে CPU-এর দক্ষতা বৃদ্ধি করে?
