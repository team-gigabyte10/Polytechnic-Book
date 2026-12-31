# কম্পিউটার আর্কিটেকচার অ্যান্ড মাইক্রোপ্রসেসর (Computer Architecture & Microprocessor)
**বিষয় কোড:** `28553` | **প্রবিধান:** ২০২২ (বাংলাদেশ কারিগরি শিক্ষা বোর্ড - BTEB)  
**বিভাগ:** কম্পিউটার সায়েন্স অ্যান্ড টেকনোলজি (CST — ৫ম সেমিস্টার)  
**T-P-C:** `3 - 3 - 4` (তত্ত্বীয় ৩ ঘণ্টা, ব্যবহারিক ৩ ঘণ্টা, ক্রেডিট ৪)  
**মোট নম্বর:** ২০০ (তত্ত্বীয় ১৫০ [ধারাবাহিক ৬০ + ফাইনাল ৯০] + ব্যবহারিক ৫০ [ধারাবাহিক ২৫ + ফাইনাল ২৫])

---

## ১. বই পরিচিতি (Book Overview)
একটি কম্পিউটারের হার্ডওয়্যার অভ্যন্তরীণভাবে কীভাবে কাজ করে, কীভাবে নির্দেশ (Instruction) ডিকোড ও নির্বাহ হয় এবং কীভাবে **8086 Microprocessor** মেমোরি ও I/O ডিভাইসের সাথে সংযুক্ত থাকে — তা জানার জন্য **`28553 Computer Architecture & Microprocessor`** বিষয়টি অত্যন্ত গুরুত্বপূর্ণ। এতে SAP-1 কম্পিউটার, CPU ও কন্ট্রোল ইউনিট ডিজাইন, মেমোরি হায়ারার্কি, 8086 আর্কিটেকচার, অ্যাসেম্বলি প্রোগ্রামিং, ইন্টারফেসিং এবং আধুনিক মাল্টি-কোর প্রসেসর আলোচনা করা হয়েছে।

![চিত্র ০.১: কম্পিউটার আর্কিটেকচার ও মাইক্রোপ্রসেসর (২৮৫৫৩) সিলেবাস মানচিত্র](figures/fig-01-comp-arch-syllabus-map.svg)

---

## ২. নম্বর বণ্টন (Marks Distribution)

| মূল্যায়নের ধরন | উপাদান | নম্বর | পাস নম্বর |
| :--- | :--- | :---: | :---: |
| **তত্ত্বীয় ধারাবাহিক (TC)** | ক্লাস টেস্ট, কুইজ, অ্যাসাইনমেন্ট, মিড-টার্ম | ৬০ | ২৪ |
| **তত্ত্বীয় সমাপনী (TF)** | বোর্ড ফাইনাল পরীক্ষা | ৯০ | ৩৬ |
| **ব্যবহারিক ধারাবাহিক (PC)** | ল্যাব ওয়ার্ক, অ্যাসেম্বলি কোডিং, জব শিট | ২৫ | ১০ |
| **ব্যবহারিক সমাপনী (PF)** | বোর্ড ব্যবহারিক পরীক্ষা ও ভাইভা | ২৫ | ১০ |
| **সর্বমোট** | — | **২০০** | **ক্রেডিট: ৪** |

---

## ৩. অধ্যায়ভিত্তিক সূচিপত্র (Table of Contents)

1. **অধ্যায় ১:** SAP-1 আর্কিটেকচার ও কম্পিউটার সংগঠন (*SAP-1 & Computer Organization*)
2. **অধ্যায় ২:** CPU ডিজাইন, কন্ট্রোল ইউনিট ও অ্যাড্রেসিং মোড (*CPU Design & Addressing Modes*)
3. **অধ্যায় ৩:** মেমোরি হায়ারার্কি, ক্যাশ ও I/O সংগঠন (*Memory & I/O Organization*)
4. **অধ্যায় ৪:** ৮০৮৬ মাইক্রোপ্রসেসর আর্কিটেকচার (*8086 Microprocessor Architecture*)
5. **অধ্যায় ৫:** ৮০৮৬ অ্যাসেম্বলি ল্যাঙ্গুয়েজ প্রোগ্রামিং (*8086 Assembly Programming*)
6. **অধ্যায় ৬:** মেমোরি, I/O ইন্টারফেসিং ও ইন্টারাপ্ট (*Interfacing & Interrupts*)
7. **অধ্যায় ৭:** আধুনিক প্রসেসর, ব্যবহারিক ল্যাব ও মডেল প্রশ্নাবলি (*Advanced CPUs, Practicals & Model Questions*)

---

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

![চিত্র ১.১: SAP-1 কম্পিউটারের ব্লক ডায়াগ্রাম ও W-Bus সংগঠন](figures/fig-02-sap1-architecture.svg)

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

---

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

![চিত্র ২.১: CPU কন্ট্রোল ইউনিট ডিজাইন ও প্রধান অ্যাড্রেসিং মোডসমূহ](figures/fig-03-cpu-control-and-addressing.svg)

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

---

# অধ্যায় ৩: মেমোরি হায়ারার্কি, ক্যাশ ও I/O সংগঠন (Memory & I/O Organization)

## ৩.১ মেমোরি হায়ারার্কি (Memory Hierarchy)
গতি, ধারণক্ষমতা ও মূল্যের ভারসাম্য রক্ষার জন্য কম্পিউটারে মেমোরিকে পিরামিড আকারে সাজানো হয়:
1. **Registers** (সর্বোচ্চ গতি, সর্বনিম্ন ধারণক্ষমতা, CPU-এর ভেতরে)
2. **Cache Memory (L1, L2, L3)** (SRAM দ্বারা তৈরি, CPU ও RAM-এর মাঝে সেতুবন্ধন)
3. **Main Memory (RAM — DRAM)** ও **ROM**
4. **Secondary Storage (SSD, HDD)** ও **Tertiary Storage** (সর্বনিম্ন গতি, সর্বোচ্চ ধারণক্ষমতা)

![চিত্র ৩.১: মেমোরি হায়ারার্কি পিরামিড ও ক্যাশ ম্যাপিং কৌশল](figures/fig-04-memory-hierarchy-and-cache.svg)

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

---

# অধ্যায় ৪: ৮০৮৬ মাইক্রোপ্রসেসর আর্কিটেকচার (8086 Microprocessor Architecture)

## ৪.১ ৮০৮৬ মাইক্রোপ্রসেসরের মৌলিক বৈশিষ্ট্য
১৯৭৮ সালে Intel কর্তৃক উদ্ভাবিত **8086** হলো একটি **১৬-বিট মাইক্রোপ্রসেসর** (৪০-পিন DIP প্যাকেজ):
- **Data Bus:** ১৬-বিট ($D_0$–$D_{15}$)।
- **Address Bus:** ২০-বিট ($A_0$–$A_{19}$), যা $2^{20} = 1\text{ MB}$ মেমোরি অ্যাড্রেস করতে পারে (`00000H` থেকে `FFFFFH`)।
- **অপারেশনাল মোড:** Minimum Mode (`MN/MX = 1`, সিঙ্গেল প্রসেসর) এবং Maximum Mode (`MN/MX = 0`, মাল্টিপ্রসেসর/8087 কো-প্রসেসরসহ)।

## ৪.২ অভ্যন্তরীণ আর্কিটেকচার: BIU ও EU (Pipelining)
8086-কে দুটি স্বতন্ত্র ইউনিটে ভাগ করা হয়েছে, যা **Instruction Pipelining** (একই সাথে ফেচ ও এক্সিকিউশন) সম্ভব করে:
1. **BIU (Bus Interface Unit):** মেমোরি ও I/O-এর সাথে যোগাযোগ করে, **২০-বিট ফিজিক্যাল অ্যাড্রেস** তৈরি করে এবং **৬-বাইট ইনস্ট্রাকশন কিউ (Instruction Queue)**-তে পরবর্তী নির্দেশ প্রি-ফেচ করে রাখে।
   - **Segment Registers (৪টি, ১৬-বিট):** `CS` (Code), `DS` (Data), `SS` (Stack), `ES` (Extra) এবং `IP` (Instruction Pointer)।
   - **ফিজিক্যাল অ্যাড্রেস সূত্র:** $\text{Physical Address} = (\text{Segment} \times 10\text{H}) + \text{Offset}$।
2. **EU (Execution Unit):** কিউ থেকে নির্দেশ নিয়ে ডিকোড ও এক্সিকিউট করে।
   - **General Purpose Registers (৪টি, ১৬-বিট):** `AX`, `BX`, `CX`, `DX`।
   - **Pointer & Index Registers:** `SP`, `BP`, `SI`, `DI`।
   - **Flag Register (১৬-বিট, ৯টি অ্যাক্টিভ ফ্ল্যাগ):** ৬টি Status Flag (`CF, PF, AF, ZF, SF, OF`) এবং ৩টি Control Flag (`TF, IF, DF`)।

![চিত্র ৪.১: ৮০৮৬ মাইক্রোপ্রসেসরের BIU ও EU অভ্যন্তরীণ আর্কিটেকচার](figures/fig-05-8086-internal-architecture.svg)

---

## অনুশীলনী (Questions)
1. 8086 মাইক্রোপ্রসেসরের BIU ও EU-এর কাজ আলাদাভাবে বর্ণনা করো।
2. 8086-এ ২০-বিট Physical Address কীভাবে তৈরি হয়? উদাহরণসহ দেখাও (`CS=2000H`, `IP=1234H`)।
3. 8086-এর Flag Register-এর ফ্ল্যাগগুলো শ্রেণিবদ্ধ করে বর্ণনা করো।

---

# অধ্যায় ৫: ৮০৮৬ অ্যাসেম্বলি ল্যাঙ্গুয়েজ প্রোগ্রামিং (8086 Assembly Programming)

## ৫.১ ৮০৮৬ ইনস্ট্রাকশন সেট (Instruction Set)
8086-এর নির্দেশগুলোকে ৬টি প্রধান ভাগে ভাগ করা যায়:
1. **Data Transfer Instructions:** `MOV`, `PUSH`, `POP`, `XCHG`, `IN`, `OUT`, `LEA`।
2. **Arithmetic Instructions:** `ADD`, `ADC`, `SUB`, `INC`, `DEC`, `MUL`, `DIV`, `CMP`।
3. **Logical & Shift Instructions:** `AND`, `OR`, `XOR`, `NOT`, `SHL`, `SHR`, `ROL`, `ROR`।
4. **String Instructions:** `MOVSB`, `CMPSB`, `SCASB`, `REP`।
5. **Control Transfer (Branching):** `JMP`, `JZ`, `JNZ`, `JC`, `CALL`, `RET`, `LOOP`।
6. **Processor Control:** `CLC`, `STC`, `CLI`, `STI`, `HLT`, `NOP`।

![চিত্র ৫.১: ৮০৮৬ অ্যাসেম্বলি প্রোগ্রাম কাঠামো ও এক্সিকিউশন প্রবাহ](figures/fig-06-8086-assembly-instruction-flow.svg)

---

## ৫.২ ব্যবহারিক অ্যাসেম্বলি প্রোগ্রাম (emu8086 / MASM)

### উদাহরণ ১: দুটি ১৬-বিট সংখ্যার যোগফল নির্ণয়
```asm
.MODEL SMALL
.STACK 100H
.DATA
    NUM1 DW 1234H
    NUM2 DW 2345H
    SUM  DW ?
.CODE
MAIN PROC
    MOV AX, @DATA
    MOV DS, AX
    MOV AX, NUM1
    ADD AX, NUM2
    MOV SUM, AX
    MOV AH, 4CH
    INT 21H
MAIN ENDP
END MAIN
```

### উদাহরণ ২: `LOOP` ব্যবহার করে ১ থেকে ১০ পর্যন্ত যোগফল
```asm
MOV CX, 10      ; কাউন্টার ১০
MOV AX, 0       ; যোগফল শুরুতে ০
MOV BX, 1
AGAIN:
    ADD AX, BX
    INC BX
    LOOP AGAIN  ; CX এক কমিয়ে শূন্য না হওয়া পর্যন্ত পুনরাবৃত্তি
```

---

## অনুশীলনী (Questions)
1. `MOV`, `ADD`, `CMP`, `JMP` এবং `LOOP` নির্দেশের কাজ উদাহরণসহ লেখো।
2. `.MODEL SMALL`, `.DATA` এবং `.CODE` ডাইরেক্টিভের কাজ কী?
3. দুটি ৮-বিট সংখ্যা গুণ করার জন্য একটি 8086 অ্যাসেম্বলি প্রোগ্রাম লেখো।

---

# অধ্যায় ৬: মেমোরি, I/O ইন্টারফেসিং ও ইন্টারাপ্ট (Interfacing & Interrupts)

## ৬.১ মেমোরি ইন্টারফেসিং (Memory Interfacing with 8086)
8086 মাইক্রোপ্রসেসর $1\text{ MB}$ মেমোরিকে দুটি ৫১২ KB-এর **Even Bank** ($A_0 = 0$, $D_0$–$D_7$) এবং **Odd Bank** ($\overline{BHE} = 0$, $D_8$–$D_{15}$)-এ ভাগ করে, যাতে এক সাইকেলে ১৬-বিট ওয়ার্ড বা ৮-বিট বাইট রিড/রাইট করা যায়।
- **RAM ও ROM ইন্টারফেসিং:** `74LS138` (3-to-8 Decoder) দিয়ে চিপ সিলেক্ট ($\overline{CS}$) তৈরি করে `EPROM` (যেমন: 2764) এবং `SRAM` (যেমন: 6264) সংযুক্ত করা হয়।

## ৬.২ I/O ইন্টারফেসিং ও ৮২৫৫ PPI (Programmable Peripheral Interface)
8086-এ বাহ্যিক ডিভাইস (কীবোর্ড, ডিসপ্লে, মোটর) যুক্ত করতে **8255 PPI** চিপ ব্যবহৃত হয়, যাতে ৩টি ৮-বিট পোর্ট (`Port A`, `Port B`, `Port C`) এবং একটি Control Register থাকে।
- **I/O ডেটা ট্রান্সফার কৌশল:** Programmed I/O (Polling), Interrupt-Driven I/O এবং DMA (8237/8257)।

![চিত্র ৬.১: ৮০৮৬ মেমোরি ব্যাংক, ৮২৫৫ PPI এবং ইন্টারাপ্ট ভেক্টর টেবিল](figures/fig-07-8086-interfacing-and-interrupts.svg)

---

## ৬.৩ ৮০৮৬ ইন্টারাপ্ট (Interrupts in 8086)
চলমান প্রোগ্রাম সাময়িকভাবে স্থগিত করে জরুরি **ISR (Interrupt Service Routine)** নির্বাহ করার প্রক্রিয়াকে **Interrupt** বলে।
8086-এ মোট **২৫৬টি ভেক্টর ইন্টারাপ্ট** (`INT 00H`–`INT FFH`) রয়েছে (IVT মেমোরির `00000H`–`003FFH`-এ থাকে):
1. **Hardware Interrupts:** `NMI` (Non-Maskable, `INT 2`) এবং `INTR` (Maskable, `IF` ফ্ল্যাগ দ্বারা নিয়ন্ত্রিত; `8259 PIC` দিয়ে ৮–৬৪টি ডিভাইস যুক্ত হয়)।
2. **Software Interrupts:** `INT n` নির্দেশ (যেমন: DOS `INT 21H`, BIOS `INT 10H`)।
3. **Internal Interrupts (Exceptions):** Divide by Zero (`INT 0`), Single Step (`INT 1`), Overflow (`INT 4`)।

---

## অনুশীলনী (Questions)
1. 8086-এ Even Bank ও Odd Bank মেমোরি সংগঠনে $A_0$ এবং $\overline{BHE}$-এর ভূমিকা কী?
2. 8255 PPI-এর পোর্টগুলো ও তাদের মোড সংক্ষেপে বর্ণনা করো।
3. 8086-এর Hardware ও Software ইন্টারাপ্টের মধ্যে পার্থক্য লেখো। `NMI` এবং `INTR` কী?

---

# অধ্যায় ৭: আধুনিক প্রসেসর, ব্যবহারিক ল্যাব ও মডেল প্রশ্নাবলি (Advanced CPUs & Model Questions)

## ৭.১ আধুনিক মাল্টি-কোর প্রসেসর (Advanced Microprocessors)
8086-এর পর 80286, 80386 (৩২-বিট, Protected Mode), 80486 (অন-চিপ FPU ও Cache), Pentium (Superscalar) হয়ে আধুনিক **x86-64 ও ARM Multi-Core** প্রসেসর এসেছে।

**আধুনিক প্রসেসরের মূল বৈশিষ্ট্য:**
1. **Multi-Core Architecture:** একই সিলিকন ডাই-তে একাধিক স্বাধীন CPU Core (Dual, Quad, Octa, 16+ Core)।
2. **Hyper-Threading / SMT:** প্রতিটি ফিজিক্যাল কোরে ২টি লজিক্যাল থ্রেড সমান্তরালে চালানো।
3. **Multi-Level Cache:** কোর-প্রতি L1/L2 ক্যাশ এবং শেয়ার্ড L3 ক্যাশ।
4. **64-bit Computing & SIMD:** AVX/NEON ইনস্ট্রাকশন ও উচ্চতর Clock Speed (GHz)।

![চিত্র ৭.১: মাল্টি-কোর প্রসেসর আর্কিটেকচার ও ল্যাব-পরীক্ষা কাঠামো](figures/fig-08-multicore-and-lab-blueprint.svg)

---

## ৭.২ নির্ধারিত ব্যবহারিক ল্যাবসমূহ (Practicals — ৫০ নম্বর)
1. **Lab 1:** SAP-1 বা 8086 ট্রেনার কিট / `emu8086` সিমুলেটর পরিচিতি ও রেজিস্টার পর্যবেক্ষণ।
2. **Lab 2:** `emu8086`-এ ৮-বিট ও ১৬-বিট সংখ্যার যোগ, বিয়োগ, গুণ ও ভাগের অ্যাসেম্বলি প্রোগ্রাম।
3. **Lab 3:** অ্যারে থেকে বৃহত্তম/ক্ষুদ্রতম সংখ্যা নির্ণয় এবং বাবল সর্ট (Bubble Sort) প্রোগ্রাম।
4. **Lab 4:** `INT 21H` ব্যবহার করে কীবোর্ড থেকে ইনপুট নেওয়া ও স্ক্রিনে স্ট্রিং প্রিন্ট করা।
5. **Lab 5:** 8086 ট্রেনার বোর্ড ও 8255 PPI ব্যবহার করে LED/7-Segment ডিসপ্লে ইন্টারফেসিং।

---

## ৭.৩ BTEB বোর্ড ফাইনাল পরীক্ষার মডেল প্রশ্ন (৯০ নম্বর)

### ক. অতি সংক্ষিপ্ত প্রশ্ন (২ × ১০ = ২০ নম্বর)
1. SAP-1 কম্পিউটারে W-Bus কত বিটের? *(উত্তর: ৮-বিট)*
2. 8086-এর অ্যাড্রেস বাস ও ডেটা বাস কত বিটের? *(উত্তর: ২০-বিট ও ১৬-বিট)*
3. `CS = 3000H` এবং `IP = 0500H` হলে Physical Address কত? *(উত্তর: `30500H`)*
4. `NMI`-এর পূর্ণরূপ কী? *(উত্তর: Non-Maskable Interrupt)*
5. 8255 PPI-এ কয়টি I/O পোর্ট থাকে? *(উত্তর: ৩টি — Port A, B, C)*

### খ. সংক্ষিপ্ত প্রশ্ন (৪ × ১০ = ৪০ নম্বর)
1. ভন নিউম্যান বটলনেক কী? হার্ভার্ড আর্কিটেকচার কীভাবে এটি সমাধান করে?
2. Hardwired ও Microprogrammed কন্ট্রোল ইউনিটের পার্থক্য লেখো।
3. Cache Hit ও Cache Miss ব্যাখ্যা করো।
4. 8086-এ Pipelining কীভাবে কাজ করে? BIU-এর ৬-বাইট কিউয়ের ভূমিকা লেখো।
5. Flag Register-এর ৬টি Status Flag-এর নাম ও কাজ লেখো।

### গ. রচনামূলক প্রশ্ন (১০ × ৩ = ৩০ নম্বর)
1. SAP-1 কম্পিউটারের ব্লক ডায়াগ্রাম এঁকে প্রতিটি অংশের কাজ এবং Fetch-Execution সাইকেল বর্ণনা করো।
2. 8086 মাইক্রোপ্রসেসরের অভ্যন্তরীণ আর্কিটেকচার চিত্রসহ বিস্তারিত আলোচনা করো।
3. 8086-এর সাথে মেমোরি (RAM/ROM) ও 8255 PPI ইন্টারফেসিং এবং ইন্টারাপ্ট স্ট্রাকচার বর্ণনা করো।
