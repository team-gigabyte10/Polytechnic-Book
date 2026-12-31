# অধ্যায় ৬: Intel 8085 মাইক্রোপ্রসেসর ও অ্যাসেম্বলি
## (Intel 8085 Architecture, Instructions and Assembly Programming)

### ৬.১ Intel 8085 মাইক্রোপ্রসেসরের বৈশিষ্ট্য
* **৮-বিট মাইক্রোপ্রসেসর** (৪০-পিন DIP প্যাকেজ, $+5\text{ V}$ সাপ্লাই, $3\text{ MHz}$ ক্লক)।
* **অ্যাড্রেস বাস:** ১৬-বিট ($A_0–A_{15}$), যা সর্বোচ্চ $2^{16} = 64\text{ KB}$ মেমোরি অ্যাড্রেস করতে পারে।
* **ডেটা বাস:** ৮-বিট ($AD_0–AD_7$, নিচের ৮-বিট অ্যাড্রেস বাসের সাথে টাইম-মাল্টিপ্লেক্সড)।

![Intel 8085 Architecture](../figures/fig-07-intel-8085-architecture.svg)

---

### ৬.২ ৮০৮৫-এর রেজিস্টার ও ফ্ল্যাগ (Registers & Flag Register)
1. **Accumulator (A — ৮-বিট):** ALU-এর সকল গাণিতিক ও লজিক্যাল কাজের ফলাফল এখানে জমা হয়।
2. **General Purpose Registers (৬টি ৮-বিট):** `B, C, D, E, H, L`। ১৬-বিট অ্যাড্রেসের জন্য জোড়ায় ব্যবহৃত হয়: `BC`, `DE`, `HL` (Data Pointer)।
3. **Special Registers (১৬-বিট):** **Program Counter (PC)** ও **Stack Pointer (SP)**।
4. **Flag Register (৫টি ফ্ল্যাগ):** `S` (Sign), `Z` (Zero), `AC` (Auxiliary Carry), `P` (Parity), `CY` (Carry)।

---

### ৬.৩ ৮০৮৫ অ্যাড্রেসিং মোড ও অ্যাসেম্বলি প্রোগ্রাম
* **Addressing Modes:** Immediate (`MVI A, 25H`), Register (`MOV A, B`), Direct (`LDA 2050H`), Indirect (`MOV A, M`), Implied (`CMA`, `HLT`)।

**উদাহরণ — দুটি ৮-বিট সংখ্যা যোগ করার ৮০৮৫ অ্যাসেম্বলি প্রোগ্রাম:**
```assembly
MVI A, 15H    ; Accumulator-এ 15H লোড করি
MVI B, 20H    ; B রেজিস্টারে 20H লোড করি
ADD B         ; A = A + B (ফলাফল 35H হবে A-তে)
STA 2050H     ; ফলাফল 2050H মেমোরি অ্যাড্রেসে সেভ করি
HLT           ; প্রোগ্রাম শেষ
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. Intel 8085-এর অ্যাড্রেস বাস ও ডেটা বাসের প্রস্থ কত? এর মেমোরি ধারণক্ষমতা কত?
2. ৮০৮৫-এর ৫টি ফ্ল্যাগের নাম ও কাজ লেখো।
3. `2000H` ও `2001H` মেমোরি লোকেশনে থাকা দুটি সংখ্যা যোগ করে `2002H`-এ রাখার ৮০৮৫ প্রোগ্রাম লেখো।
