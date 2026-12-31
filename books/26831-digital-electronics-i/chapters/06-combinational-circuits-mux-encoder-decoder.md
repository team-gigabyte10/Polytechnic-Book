# অধ্যায় ৬: কম্বিনেশনাল সার্কিট — MUX, এনকোডার ও ডিকোডার
## (Combinational Logic Circuits)

### ৬.১ এনকোডার ও ডিকোডার (Encoder & Decoder)
1. **এনকোডার (Encoder):** মানুষের বোধগম্য তথ্য বা $2^n$টি ইনপুট লাইনকে $n$-বিট বাইনারি কোডে রূপান্তর করে (যেমন: **8-to-3 Octal-to-Binary Encoder**, **10-to-4 Decimal-to-BCD Encoder**)।
2. **ডিকোডার (Decoder):** $n$-বিট বাইনারি কোডকে $2^n$টি স্বতন্ত্র আউটপুট লাইনে রূপান্তর করে (যেমন: **3-to-8 Decoder**, **BCD-to-7-Segment Decoder** IC 7447)।

---

### ৬.২ মাল্টিপ্লেক্সার (Multiplexer - MUX) ও ডিমাল্টিপ্লেক্সার (De-MUX)
* **মাল্টিপ্লেক্সার (MUX — Data Selector):** $2^n$টি ইনপুট লাইন থেকে $n$টি সিলেক্ট লাইনের (Select Lines) সাহায্যে যেকোনো একটি ইনপুটকে ১টি মাত্র আউটপুট লাইনে প্রেরণ করে (Many-to-One)। যেমন: **4:1 MUX** (৪টি ইনপুট, ২টি সিলেক্ট লাইন $S_1, S_0$, ১টি আউটপুট $Y$)।
  $$Y = \overline{S_1}\overline{S_0}I_0 + \overline{S_1}S_0I_1 + S_1\overline{S_0}I_2 + S_1S_0I_3$$
* **ডিমাল্টিপ্লেক্সার (De-MUX — Data Distributor):** ১টি ইনপুট লাইনকে $n$টি সিলেক্ট লাইনের মাধ্যমে $2^n$টি আউটপুট লাইনের যেকোনো একটিতে পাঠায় (One-to-Many)। যেমন: **1:4 De-MUX**।

![MUX DeMUX Encoder Decoder](../figures/fig-06-mux-demux-encoder-decoder.svg)

---

### ৬.৩ ডিজিটাল কম্প্যারেটর (Magnitude Comparator)
যে কম্বিনেশনাল সার্কিট দুটি বাইনারি সংখ্যার ($A$ ও $B$) মান তুলনা করে $A > B$, $A = B$ এবং $A < B$ আউটপুট নির্দেশ করে।
* ১-বিট কম্প্যারেটরে $A = B$ নির্দেশ করতে **XNOR গেট** ($AB + \overline{A}\overline{B}$), $A > B$ এর জন্য $A\overline{B}$ এবং $A < B$ এর জন্য $\overline{A}B$ ব্যবহৃত হয়।

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. এনকোডার ও ডিকোডারের মধ্যে মূল পার্থক্য কী? ৭-সেগমেন্ট ডিসপ্লেতে কোন ধরনের ডিকোডার ব্যবহৃত হয়?
2. 4:1 মাল্টিপ্লেক্সারের ব্লক ডায়াগ্রাম, সত্যক সারণি ও সমীকরণ লেখো।
3. MUX-কে Data Selector এবং De-MUX-কে Data Distributor বলা হয় কেন?
