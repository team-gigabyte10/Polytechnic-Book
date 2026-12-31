# অধ্যায় ২: লজিক গেট ও সত্যক সারণি
## (Logic Gates and Truth Tables)

### ২.১ লজিক গেট (Logic Gates) ও শ্রেণিবিভাগ
ডিজিটাল সার্কিটের মৌলিক বিল্ডিং ব্লক হলো **লজিক গেট**, যা বাইনারি ইনপুটের উপর বুলিয়ান লজিক প্রয়োগ করে নির্দিষ্ট আউটপুট দেয়।

1. **মৌলিক গেট (Basic Gates):** `AND`, `OR`, `NOT`
2. **সার্বজনীন গেট (Universal Gates):** `NAND`, `NOR` (যেকোনো লজিক গেট তৈরি করা যায়)
3. **বিশেষ গেট (Special / Exclusive Gates):** `XOR`, `XNOR`

![Logic Gates Symbols and Truth Tables](../figures/fig-03-logic-gates-symbols-table.svg)

---

### ২.২ সকল গেটের বুলিয়ান সমীকরণ ও সত্যক সারণি (২-ইনপুট $A, B$)

| $A$ | $B$ | AND ($A\cdot B$) | OR ($A+B$) | NAND ($\overline{A\cdot B}$) | NOR ($\overline{A+B}$) | XOR ($A\oplus B$) | XNOR ($\overline{A\oplus B}$) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| 0 | 0 | 0 | 0 | 1 | 1 | 0 | 1 |
| 0 | 1 | 0 | 1 | 1 | 0 | 1 | 0 |
| 1 | 0 | 0 | 1 | 1 | 0 | 1 | 0 |
| 1 | 1 | 1 | 1 | 0 | 0 | 0 | 1 |

* **XOR গেট ($Y = A\overline{B} + \overline{A}B = A \oplus B$):** ইনপুট দুটি **ভিন্ন** হলে আউটপুট `1` হয়।
* **XNOR গেট ($Y = AB + \overline{A}\overline{B} = \overline{A \oplus B}$):** ইনপুট দুটি **সমান** হলে আউটপুট `1` হয় (Equivalence Detector)।

---

### ২.৩ সার্বজনীন গেট দ্বারা মৌলিক গেট বাস্তবায়ন
* **NAND দ্বারা:**
  * `NOT`: $Y = \overline{A \cdot A} = \overline{A}$ (দুটি ইনপুট একসাথে শর্ট করে)
  * `AND`: একটি `NAND`-এর আউটপুটে আরেকটি `NAND` ইনভার্টার যুক্ত করে।
  * `OR`: দুটি ইনপুটকে `NAND` ইনভার্টার দিয়ে পাস করে তৃতীয় `NAND`-এ দিলে $\overline{\overline{A}\cdot\overline{B}} = A + B$ পাওয়া যায়।

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. XOR ও XNOR গেটের প্রতীক, বুলিয়ান সমীকরণ ও সত্যক সারণি লেখো।
2. প্রমাণ করো যে, `NAND` একটি সার্বজনীন গেট (NAND দিয়ে NOT, AND, OR তৈরি করে দেখাও)।
3. `NOR` গেট ব্যবহার করে কীভাবে `AND` গেট তৈরি করা যায়?
