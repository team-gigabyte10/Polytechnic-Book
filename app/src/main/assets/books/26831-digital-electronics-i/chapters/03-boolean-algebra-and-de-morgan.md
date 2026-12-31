# অধ্যায় ৩: বুলিয়ান বীজগণিত ও ডি-মর্গানের উপপাদ্য
## (Boolean Algebra and De Morgan's Theorems)

### ৩.১ বুলিয়ান বীজগণিতের মৌলিক সূত্রাবলি (Boolean Laws)
১৮৫৪ সালে **জর্জ বুল (George Boole)** যুক্তিবিজ্ঞানের উপর ভিত্তি করে এই বীজগণিত প্রবর্তন করেন। এখানে চলকের মান কেবল `0` অথবা `1` হয়।

* **অ্যান্ড (AND) ও অর (OR) সূত্র:**
  * $A + 0 = A$, $\quad A + 1 = 1$, $\quad A + A = A$, $\quad A + \overline{A} = 1$
  * $A \cdot 0 = 0$, $\quad A \cdot 1 = A$, $\quad A \cdot A = A$, $\quad A \cdot \overline{A} = 0$
* **ডাবল ইনভার্সন:** $\overline{\overline{A}} = A$
* **বণ্টন সূত্র (Distributive):** $A(B + C) = AB + AC$ এবং $A + BC = (A + B)(A + C)$
* **শোষণ সূত্র (Absorption):** $A + AB = A$ এবং $A(A + B) = A$

---

### ৩.২ ডি-মর্গানের উপপাদ্য (De Morgan's Theorems)
1. **প্রথম উপপাদ্য:** যেকোনো সংখ্যক চলকের যোগফলের পূরক (Complement), তাদের নিজ নিজ পূরকের গুণফলের সমান:
   $$\overline{A + B} = \overline{A} \cdot \overline{B}$$
2. **দ্বিতীয় উপপাদ্য:** যেকোনো সংখ্যক চলকের গুণফলের পূরক, তাদের নিজ নিজ পূরকের যোগফলের সমান:
   $$\overline{A \cdot B} = \overline{A} + \overline{B}$$

**উদাহরণ — বুলিয়ান সরলীকরণ:**
$$Y = AB + A(B + C) + B(B + C)$$
$$= AB + AB + AC + BB + BC = AB + AC + B + BC = B(A + 1 + C) + AC = B + AC$$

---

### ৩.৩ স্ট্যান্ডার্ড ফর্ম: SOP এবং POS
1. **SOP (Sum of Products / মিনটার্ম সমষ্টি):** গুণফল পদগুলোর যোগফল। যেমন: $Y = \overline{A}B + A\overline{B}$। প্রতিটি মিনটার্মকে $m_i$ দ্বারা প্রকাশ করা হয় (আউটপুট `1` এর জন্য)।
2. **POS (Product of Sums / ম্যাক্সটার্ম গুণফল):** যোগফল পদগুলোর গুণফল। যেমন: $Y = (A + B)(\overline{A} + \overline{B})$। প্রতিটি ম্যাক্সটার্মকে $M_i$ দ্বারা প্রকাশ করা হয় (আউটপুট `0` এর জন্য)।

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. ডি-মর্গানের উপপাদ্য দুটি বিবৃত করো এবং সত্যক সারণির সাহায্যে প্রমাণ করো।
2. সরল করো: $Y = \overline{A}BC + A\overline{B}C + AB\overline{C} + ABC$। *(উত্তর: $AB + BC + CA$)*
3. SOP এবং POS ফর্মের উদাহরণসহ সংজ্ঞা লেখো।
