# অধ্যায় ৯: ত্রিকোণমিতিক সূত্রের রূপান্তর (Transformation of Formulae)

**খণ্ড:** খ — ত্রিকোণমিতি (Trigonometry) \| **বিষয় কোড:** `25911` \| **বোর্ড নম্বর:** `8`

---

## অধ্যায়ের শিখনফল (Learning Outcomes)

এই অধ্যায় পাঠ শেষে শিক্ষার্থীরা—
- ত্রিকোণমিতিক অনুপাতের **গুণফলকে যোগফল বা বিয়োগফলে (Product-to-Sum)** রূপান্তর করতে পারবে।
- **যোগফল বা বিয়োগফলকে গুণফলে (Sum-to-Product — C-D সূত্র)** রূপান্তর করে জটিল ত্রিকোণমিতিক অভেদ প্রমাণ করতে পারবে।
- $A + B + C = \pi$ শর্তাধীন ত্রিভুজীয় অভেদসমূহ সমাধান করতে পারবে।

---

## ৯.১ রূপান্তরের ৮টি মহা-সূত্র (8 Transformation Identities)

### ক. গুণফল থেকে যোগফল/বিয়োগফল (Product → Sum/Difference)
1. $2\sin A \cos B = \sin(A + B) + \sin(A - B)$
2. $2\cos A \sin B = \sin(A + B) - \sin(A - B)$
3. $2\cos A \cos B = \cos(A + B) + \cos(A - B)$
4. $2\sin A \sin B = \cos(A - B) - \cos(A + B)$ *(সতর্কতা: এখানে $A - B$ আগে বসে!)*

### খ. যোগফল/বিয়োগফল থেকে গুণফল (Sum/Difference → Product: C–D Formulas)
5. $\sin C + \sin D = 2\sin\frac{C+D}{2}\cos\frac{C-D}{2}$
6. $\sin C - \sin D = 2\cos\frac{C+D}{2}\sin\frac{C-D}{2}$
7. $\cos C + \cos D = 2\cos\frac{C+D}{2}\cos\frac{C-D}{2}$
8. $\cos C - \cos D = 2\sin\frac{C+D}{2}\sin\frac{D-C}{2}$ *(লক্ষ কর: $\frac{D-C}{2}$!)*

---

## ৯.২ বোর্ড-মানের সমাধানকৃত উদাহরণ (Worked Examples)

### উদাহরণ ১ (বোর্ড কমন প্রমাণ):
প্রমাণ কর যে, $\sin 20^\circ \sin 40^\circ \sin 60^\circ \sin 80^\circ = \frac{3}{16}$।

**সমাধান:**  
বামপক্ষ $= \sin 60^\circ \cdot \sin 20^\circ \sin 40^\circ \sin 80^\circ = \frac{\sqrt{3}}{2} \cdot \frac{1}{2} (2\sin 80^\circ \sin 40^\circ) \sin 20^\circ$  
$= \frac{\sqrt{3}}{4} [\cos(80^\circ - 40^\circ) - \cos(80^\circ + 40^\circ)] \sin 20^\circ$  
$= \frac{\sqrt{3}}{4} [\cos 40^\circ - \cos 120^\circ] \sin 20^\circ = \frac{\sqrt{3}}{4} \left[\cos 40^\circ + \frac{1}{2}\right] \sin 20^\circ$  
$= \frac{\sqrt{3}}{8} [2\cos 40^\circ \sin 20^\circ + \sin 20^\circ] = \frac{\sqrt{3}}{8} [\sin 60^\circ - \sin 20^\circ + \sin 20^\circ]$  
$= \frac{\sqrt{3}}{8} \cdot \frac{\sqrt{3}}{2} = \frac{3}{16} = \text{ডানপক্ষ (প্রমাণিত)।}$

### উদাহরণ ২ ($C-D$ সূত্রের প্রয়োগ):
প্রমাণ কর: $\frac{\sin 7A - \sin 5A}{\cos 7A + \cos 5A} = \tan A$।

**সমাধান:**  
বামপক্ষ $= \frac{2\cos\frac{7A+5A}{2}\sin\frac{7A-5A}{2}}{2\cos\frac{7A+5A}{2}\cos\frac{7A-5A}{2}} = \frac{2\cos 6A \sin A}{2\cos 6A \cos A} = \frac{\sin A}{\cos A} = \tan A$ (প্রমাণিত)।

---

## ৯.৩ অনুশীলনী (Exercises)
1. **অতি-সংক্ষিপ্ত:** $\sin 75^\circ + \sin 15^\circ$-এর মান নির্ণয় কর। *(উত্তর: $\frac{\sqrt{6}}{2}$)*
2. **সংক্ষিপ্ত:** প্রমাণ কর: $\cos 20^\circ \cos 40^\circ \cos 60^\circ \cos 80^\circ = \frac{1}{16}$।
3. **রচনামূলক:** যদি $A + B + C = \pi$ হয়, তবে প্রমাণ কর যে, $\sin 2A + \sin 2B + \sin 2C = 4\sin A \sin B \sin C$।
