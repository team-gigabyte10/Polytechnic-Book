# অধ্যায় ৫: গাণিতিক সার্কিট — অ্যাডার ও সাবট্রাক্টর
## (Arithmetic Circuits: Half/Full Adder & Subtractor)

### ৫.১ হাফ অ্যাডার (Half Adder)
যে কম্বিনেশনাল সার্কিট দুটি ১-বিট বাইনারি সংখ্যা ($A, B$) যোগ করে **Sum ($S$)** এবং **Carry ($C$)** আউটপুট দেয়, তাকে **হাফ অ্যাডার** বলে। এতে পূর্বেকার কোনো ক্যারি ইনপুট থাকে না।
* **বুলিয়ান সমীকরণ:**
  $$S = A \oplus B \quad \text{(XOR গেট)}$$
  $$C = A \cdot B \quad \text{(AND গেট)}$$

| $A$ | $B$ | Sum ($S$) | Carry ($C$) |
| :---: | :---: | :---: | :---: |
| 0 | 0 | 0 | 0 |
| 0 | 1 | 1 | 0 |
| 1 | 0 | 1 | 0 |
| 1 | 1 | 0 | 1 |

---

### ৫.২ ফুল অ্যাডার (Full Adder)
যে কম্বিনেশনাল সার্কিট দুটি ১-বিট বাইনারি সংখ্যা ($A, B$) এবং একটি পূর্ববর্তী ক্যারি ইনপুট ($C_{\text{in}}$) যোগ করে **Sum ($S$)** ও **Carry Out ($C_{\text{out}}$)** উৎপন্ন করে, তাকে **ফুল অ্যাডার** বলে। দুটি হাফ অ্যাডার ও একটি OR গেট দিয়ে একটি ফুল অ্যাডার তৈরি করা যায়।
* **বুলিয়ান সমীকরণ:**
  $$S = A \oplus B \oplus C_{\text{in}}$$
  $$C_{\text{out}} = AB + BC_{\text{in}} + C_{\text{in}}A = AB + C_{\text{in}}(A \oplus B)$$

![Half Adder and Full Adder Circuits](../figures/fig-05-half-adder-full-adder-circuits.svg)

---

### ৫.৩ হাফ সাবট্রাক্টর ও ফুল সাবট্রাক্টর (Half & Full Subtractor)
1. **হাফ সাবট্রাক্টর:** দুটি ১-বিট সংখ্যা ($A - B$) বিয়োগ করে **Difference ($D$)** ও **Borrow ($B_{\text{out}}$)** দেয়:
   $$D = A \oplus B, \qquad B_{\text{out}} = \overline{A} \cdot B$$
2. **ফুল সাবট্রাক্টর:** তিনটি বিট ($A, B, B_{\text{in}}$) বিয়োগ করে **Difference ($D$)** ও **Borrow Out ($B_{\text{out}}$)** দেয়:
   $$D = A \oplus B \oplus B_{\text{in}}, \qquad B_{\text{out}} = \overline{A}B + B_{\text{in}}(\overline{A \oplus B})$$

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. হাফ অ্যাডারের সত্যক সারণি, সমীকরণ ও লজিক ডায়াগ্রাম অঙ্কন করো।
2. দুটি হাফ অ্যাডার ও একটি OR গেটের সাহায্যে কীভাবে একটি ফুল অ্যাডার তৈরি করা যায়?
3. হাফ সাবট্রাক্টরের বুলিয়ান সমীকরণ ও সত্যক সারণি লেখো।
