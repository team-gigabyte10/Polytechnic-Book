# অধ্যায় ২: CPU ডিজাইন, কন্ট্রোল ইউনিট ও অ্যাড্রেসিং মোড (CPU Design & Addressing Modes)

## ২.১ CPU-এর গঠন (ALU, Registers, Control Unit)
**CPU (Central Processing Unit)** হলো কম্পিউটারের মস্তিষ্ক। এর তিনটি প্রধান অংশ:
1. **ALU (Arithmetic Logic Unit):** গাণিতিক (`+`, `-`, `*`, `/`) এবং যৌক্তিক (`AND`, `OR`, `NOT`, তুলনা) অপারেশন সম্পন্ন করে।
2. **Registers:** CPU-এর ভেতরে থাকা অতি দ্রুতগতির অস্থায়ী মেমোরি (যেমন: `AX`, `BX`, `PC`, `IR`, `MAR`, `MDR`, `Flag Register`)।
3. **Control Unit (CU):** পুরো কম্পিউটারের কাজ নিয়ন্ত্রণ ও সমন্বয় করে।

## ২.২ হার্ডওয়্যার্ড বনাম মাইক্রোপ্রোগ্রামড কন্ট্রোল ইউনিট
| বৈশিষ্ট্য | Hardwired Control Unit | Microprogrammed Control Unit |
| :--- | :--- | :--- |
| **গঠন** | লজিক গেট, ফ্লিপ-ফ্লপ ও ডিকোডার দিয়ে তৈরি | Control Memory (ROM)-এ Micro-instructions সংরক্ষিত |
| **গতি** | অত্যন্ত দ্রুত (RISC প্রসেসরে ব্যবহৃত) | তুলনামূলক ধীর (CISC প্রসেসরে ব্যবহৃত) |
| **পরিবর্তনশীলতা** | ডিজাইন পরিবর্তন করা কঠিন | কন্ট্রোল মেমোরি আপডেট করে সহজে পরিবর্তনযোগ্য |

![চিত্র ২.১: CPU কন্ট্রোল ইউনিট ডিজাইন ও প্রধান অ্যাড্রেসিং মোডসমূহ](../figures/fig-03-cpu-control-and-addressing.svg)

---

## ২.৩ ইনস্ট্রাকশন ফরম্যাট ও অ্যাড্রেসিং মোড (Addressing Modes)
নির্দেশ কীভাবে অপারেন্ড (Operand)-এর অবস্থান খুঁজে পাবে, তা নির্ধারণের কৌশলকে **Addressing Mode** বলে:
1. **Immediate Addressing:** অপারেন্ড সরাসরি ইনস্ট্রাকশনে থাকে (যেমন: `MOV AX, 25H`)।
2. **Register Addressing:** অপারেন্ড রেজিস্টারে থাকে (যেমন: `MOV AX, BX`)।
3. **Direct Addressing:** অপারেন্ডের মেমোরি অফসেট সরাসরি দেওয়া থাকে (যেমন: `MOV AX, [1200H]`)।
4. **Register Indirect Addressing:** মেমোরির ঠিকানা একটি রেজিস্টারে থাকে (যেমন: `MOV AX, [BX]`)।
5. **Indexed / Based-Indexed Addressing:** অ্যারে বা টেবিল অ্যাক্সেসের জন্য ব্যবহৃত হয় (`MOV AX, [BX+SI+05H]`)।

---

## অনুশীলনী (Questions)
1. Hardwired ও Microprogrammed Control Unit-এর মধ্যে ৪টি পার্থক্য লেখো।
2. Addressing Mode কাকে বলে? উদাহরণসহ ৫টি অ্যাড্রেসিং মোড ব্যাখ্যা করো।
3. RISC এবং CISC আর্কিটেকচারের মধ্যে তুলনা করো।
