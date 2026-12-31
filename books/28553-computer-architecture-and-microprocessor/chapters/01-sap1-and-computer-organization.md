# অধ্যায় ১: SAP-1 আর্কিটেকচার ও কম্পিউটার সংগঠন (SAP-1 & Computer Organization)

## ১.১ ভন নিউম্যান আর্কিটেকচার বনাম হার্ভার্ড আর্কিটেকচার
- **Von Neumann Architecture:** প্রোগ্রাম (Instruction) ও ডেটা একই মেমোরিতে সংরক্ষিত থাকে এবং একই বাস (Bus) ব্যবহার করে (উদাহরণ: সাধারণ পিসি, SAP-1)। এতে **Von Neumann Bottleneck** ঘটে।
- **Harvard Architecture:** প্রোগ্রাম মেমোরি ও ডেটা মেমোরি এবং তাদের বাস সম্পূর্ণ আলাদা (উদাহরণ: মাইক্রোকন্ট্রোলার, আধুনিক CPU-এর L1 Cache)।

## ১.২ SAP-1 (Simple As Possible-1) কম্পিউটার
**SAP-1** হলো কম্পিউটার আর্কিটেকচার শেখার প্রথম ধাপ, যা ৮-বিট **W-Bus**-এর মাধ্যমে যুক্ত ১০টি প্রধান ব্লক নিয়ে গঠিত:
1. **Program Counter (PC):** পরবর্তী নির্দেশের ৪-বিট মেমোরি ঠিকানা ধারণ করে।
2. **Input & MAR (Memory Address Register):** `16 x 8` RAM-এর ঠিকানা ধরে রাখে।
3. **16 x 8 RAM:** প্রোগ্রাম ও ডেটা সংরক্ষণ করে (১৬টি লোকেশন, প্রতিটি ৮-বিট)।
4. **Instruction Register (IR):** ৪-বিট Opcode এবং ৪-বিট Address আলাদা করে।
5. **Controller-Sequencer:** ১২-বিট কন্ট্রোল ওয়ার্ড (`CON`) তৈরি করে।
6. **Accumulator (A) ও B Register:** গাণিতিক কাজের ডেটা ধরে রাখে।
7. **Adder-Subtractor (ALU):** যোগ (`ADD`) ও বিয়োগ (`SUB`) করে।
8. **Output Register ও Binary Display:** ফলাফল প্রদর্শন করে।

![চিত্র ১.১: SAP-1 কম্পিউটারের ব্লক ডায়াগ্রাম ও W-Bus সংগঠন](../figures/fig-02-sap1-architecture.svg)

---

## ১.৩ ইনস্ট্রাকশন সাইকেল (Fetch & Execution Cycle)
SAP-1-এ প্রতিটি নির্দেশ ৬টি T-State-এ সম্পন্ন হয়:
- **Fetch Cycle ($T_1, T_2, T_3$):** Address State ($T_1$), Increment State ($T_2$: $PC \leftarrow PC + 1$), Memory State ($T_3$: RAM থেকে IR-এ নির্দেশ আনা)।
- **Execution Cycle ($T_4, T_5, T_6$):** Opcode ডিকোড করে `LDA`, `ADD`, `SUB`, `OUT`, বা `HLT` কার্যকর করা।

---

## অনুশীলনী (Questions)
1. ভন নিউম্যান ও হার্ভার্ড আর্কিটেকচারের মধ্যে পার্থক্য লেখো।
2. SAP-1 কম্পিউটারের ব্লক ডায়াগ্রাম এঁকে Program Counter, MAR ও IR-এর কাজ বর্ণনা করো।
3. SAP-1-এর Fetch Cycle ($T_1$–$T_3$) ব্যাখ্যা করো।
