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

![চিত্র ৪.১: ৮০৮৬ মাইক্রোপ্রসেসরের BIU ও EU অভ্যন্তরীণ আর্কিটেকচার](../figures/fig-05-8086-internal-architecture.svg)

---

## অনুশীলনী (Questions)
1. 8086 মাইক্রোপ্রসেসরের BIU ও EU-এর কাজ আলাদাভাবে বর্ণনা করো।
2. 8086-এ ২০-বিট Physical Address কীভাবে তৈরি হয়? উদাহরণসহ দেখাও (`CS=2000H`, `IP=1234H`)।
3. 8086-এর Flag Register-এর ফ্ল্যাগগুলো শ্রেণিবদ্ধ করে বর্ণনা করো।
