# অধ্যায় ৫: SAP-1 কম্পিউটার আর্কিটেকচার
## (Simple As Possible-1 Computer Architecture)

### ৫.১ SAP-1 পরিচিতি ও W-Bus
**SAP-1 (Simple As Possible-1)** হলো ৮-বিট কম্পিউটার আর্কিটেকচার বোঝার জন্য ডিজাইন করা একটি মৌলিক শিক্ষামূলক কম্পিউটার, যা **আলবার্ট পল মালভিনো (Albert Paul Malvino)** প্রবর্তন করেন। এর সব অংশ একটি ৮-বিট **W-Bus**-এর মাধ্যমে পরস্পরের সাথে যুক্ত থাকে।

![SAP-1 Computer Architecture](../figures/fig-06-sap1-computer-architecture.svg)

---

### ৫.২ SAP-1-এর প্রধান ব্লকসমূহ (Functional Blocks)
1. **Program Counter (PC):** পরবর্তী নির্দেশনার ৪-বিট মেমোরি অ্যাড্রেস ধারণ করে (`0000` থেকে `1111`)।
2. **Input & MAR (Memory Address Register):** প্রোগ্রাম লোড করার ইনপুট ও ৪-বিট অ্যাড্রেস মেমোরিতে পাঠানোর রেজিস্টার।
3. **16 × 8 RAM:** ১৬টি মেমোরি লোকেশন (প্রতিটি ৮-বিট: উপরের ৪-বিট **Opcode**, নিচের ৪-বিট **Operand Address**)।
4. **Instruction Register (IR):** RAM থেকে আনা বর্তমান ৮-বিট নির্দেশনা ধারণ করে (৪-বিট Opcode কন্ট্রোলার-সিকোয়েন্সারে পাঠায়)।
5. **Controller-Sequencer:** ১২-বিটের কন্ট্রোল ওয়ার্ড (`CON`) উৎপন্ন করে পুরো কম্পিউটারের Fetch ও Execute চক্র নিয়ন্ত্রণ করে।
6. **Accumulator (A), B-Register ও Adder/Subtractor:** ৮-বিট যোগ ও বিয়োগ সম্পাদন করে।
7. **Output Register & Binary Display:** ফলাফল প্রদর্শন করে।

---

### ৫.৩ SAP-1 ইনস্ট্রাকশন সেট
| Mnemonic | Opcode | কাজ |
| :---: | :---: | :--- |
| `LDA` | `0000` | RAM-এর নির্দিষ্ট অ্যাড্রেস থেকে ডেটা Accumulator-এ লোড করা |
| `ADD` | `0001` | RAM-এর ডেটা Accumulator-এর সাথে যোগ করা |
| `SUB` | `0010` | RAM-এর ডেটা Accumulator থেকে বিয়োগ করা |
| `OUT` | `1110` | Accumulator-এর মান Output Register-এ পাঠানো |
| `HLT` | `1111` | প্রোগ্রাম প্রসেসিং থামানো (Halt) |

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. SAP-1 কম্পিউটারের ব্লক ডায়াগ্রাম এঁকে Program Counter ও Instruction Register-এর কাজ লেখো।
2. SAP-1-এ `LDA`, `ADD` ও `HLT` নির্দেশনার কাজ কী?
3. SAP-1-এর Fetch Cycle এবং Execution Cycle-এ কী কী ঘটে?
