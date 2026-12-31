# অধ্যায় ১: ফ্লিপ-ফ্লপ ও শিফট রেজিস্টার
## (Flip-Flops and Shift Registers)

### ১.১ ফ্লিপ-ফ্লপ পরিচিতি (Flip-Flops)
**ফ্লিপ-ফ্লপ** হলো ১-বিট বাইনারি ডেটা (`0` বা `1`) সংরক্ষণক্ষম একটি সিকোয়েন্সিয়াল মেমোরি সার্কিট (Bistable Multivibrator), যা ক্লক পালস (Clock Pulse) দ্বারা নিয়ন্ত্রিত হয়।
* **SR Flip-Flop:** $S=1, R=0 \Rightarrow Q=1$ (Set); $S=0, R=1 \Rightarrow Q=0$ (Reset); $S=1, R=1 \Rightarrow$ নিষিদ্ধ (Invalid)।
* **D (Data/Delay) Flip-Flop:** $Q_{\text{next}} = D$। ডেটা স্টোরেজ ও রেজিস্টারে ব্যবহৃত হয়।
* **JK Flip-Flop:** $J=1, K=1$ হলে আউটপুট **Toggle** হয় ($Q_{\text{next}} = \overline{Q}$); এতে SR-এর Invalid সমস্যা থাকে না।
* **T (Toggle) Flip-Flop:** $T=1$ হলে প্রতিটি ক্লকে আউটপুট উল্টে যায় (কাউন্টারে ব্যবহৃত)।

---

### ১.২ শিফট রেজিস্টার (Shift Registers)
একাধিক D ফ্লিপ-ফ্লপকে একসাথে যুক্ত করে বহু-বিট ডেটা সংরক্ষণ ও স্থানান্তরের জন্য **শিফট রেজিস্টার** তৈরি করা হয়। ডেটা প্রবেশ ও নির্গমনের ভিত্তিতে এটি ৪ প্রকার:
1. **SISO (Serial-In Serial-Out):** এক বিট করে ডেটা ঢোকে ও এক বিট করে বের হয় (সময়: $n$ ক্লক ইনপুট, $n-1$ আউটপুট)।
2. **SIPO (Serial-In Parallel-Out):** সিরিয়ালি ডেটা ঢোকে, একসাথে সব বিট প্যারালালি পাওয়া যায় (যেমন: 74HC595)।
3. **PISO (Parallel-In Serial-Out):** একসাথে প্যারালালি লোড হয়, সিরিয়ালি বের হয়।
4. **PIPO (Parallel-In Parallel-Out):** এক ক্লকেই সব বিট লোড ও আউটপুট পাওয়া যায়।

![Flip-Flops and Shift Registers](../figures/fig-02-flip-flops-and-shift-registers.svg)

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. JK ফ্লিপ-ফ্লপের সত্যক সারণি লেখো এবং রেস-অ্যারাউন্ড (Race-around) সমস্যা কীভাবে দূর করা হয়?
2. SISO, SIPO, PISO এবং PIPO শিফট রেজিস্টারের ব্লক ডায়াগ্রাম অঙ্কন করো।
3. ৪-বিট SIPO রেজিস্টারে `1011` ডেটা লোড করতে কয়টি ক্লক পালস লাগবে? *(উত্তর: ৪টি)*
