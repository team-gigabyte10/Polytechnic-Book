# অধ্যায় ৮: যৌগিক কোণের ত্রিকোণমিতিক অনুপাত (Compound Angles)

**খণ্ড:** খ — ত্রিকোণমিতি (Trigonometry) \| **বিষয় কোড:** `25911` \| **বোর্ড নম্বর:** `5`

---

## অধ্যায়ের শিখনফল (Learning Outcomes)

এই অধ্যায় পাঠ শেষে শিক্ষার্থীরা—
- $(A \pm B)$ আকারের যৌগিক কোণের (Compound Angles) সকল ত্রিকোণমিতিক সূত্র মুখস্থ ও প্রয়োগ করতে পারবে।
- $15^\circ, 75^\circ, 105^\circ$ ইত্যাদির সঠিক মান নির্ণয় করতে পারবে।
- ত্রিভুজের কোণ বা $A + B = 45^\circ / 90^\circ$ শর্তযুক্ত বোর্ড-মানের অভেদ প্রমাণ করতে পারবে।

---

## ৮.১ যৌগিক কোণের প্রমিত সূত্রাবলি (Standard Formulas)

1. $\sin(A + B) = \sin A \cos B + \cos A \sin B$
2. $\sin(A - B) = \sin A \cos B - \cos A \sin B$
3. $\cos(A + B) = \cos A \cos B - \sin A \sin B$
4. $\cos(A - B) = \cos A \cos B + \sin A \sin B$
5. $\tan(A + B) = \frac{\tan A + \tan B}{1 - \tan A \tan B}$
6. $\tan(A - B) = \frac{\tan A - \tan B}{1 + \tan A \tan B}$
7. $\cot(A + B) = \frac{\cot A \cot B - 1}{\cot B + \cot A}$
8. $\cot(A - B) = \frac{\cot A \cot B + 1}{\cot B - \cot A}$

---

## ৮.২ বোর্ড-মানের সমাধানকৃত উদাহরণ (Worked Examples)

### উদাহরণ ১ ($75^\circ$ ও $15^\circ$-এর মান নির্ণয়):
$\sin 75^\circ$ এবং $\tan 15^\circ$-এর মান নির্ণয় কর।

**সমাধান:**
1. $\sin 75^\circ = \sin(45^\circ + 30^\circ) = \sin 45^\circ \cos 30^\circ + \cos 45^\circ \sin 30^\circ$
$$= \frac{1}{\sqrt{2}}\cdot\frac{\sqrt{3}}{2} + \frac{1}{\sqrt{2}}\cdot\frac{1}{2} = \frac{\sqrt{3} + 1}{2\sqrt{2}}$$
2. $\tan 15^\circ = \tan(45^\circ - 30^\circ) = \frac{\tan 45^\circ - \tan 30^\circ}{1 + \tan 45^\circ \tan 30^\circ} = \frac{1 - \frac{1}{\sqrt{3}}}{1 + \frac{1}{\sqrt{3}}} = \frac{\sqrt{3}-1}{\sqrt{3}+1} = 2 - \sqrt{3}$।

### উদাহরণ ২ (বোর্ড কমন প্রমাণ):
যদি $A + B = 45^\circ$ হয়, তবে প্রমাণ কর যে, $(1 + \tan A)(1 + \tan B) = 2$।

**সমাধান:**  
দেওয়া আছে, $A + B = 45^\circ \Rightarrow \tan(A + B) = \tan 45^\circ = 1$।
$$\Rightarrow \frac{\tan A + \tan B}{1 - \tan A \tan B} = 1 \Rightarrow \tan A + \tan B = 1 - \tan A \tan B$$
$$\Rightarrow \tan A + \tan B + \tan A \tan B = 1$$
উভয় পক্ষে $1$ যোগ করে পাই:
$$1 + \tan A + \tan B + \tan A \tan B = 2 \Rightarrow (1 + \tan A)(1 + \tan B) = 2 \text{ (প্রমাণিত)।}$$

### উদাহরণ ৩:
প্রমাণ কর: $\tan 70^\circ = \tan 20^\circ + 2\tan 50^\circ$।

**সমাধান:**  
আমরা জানি $70^\circ = 50^\circ + 20^\circ \Rightarrow \tan(70^\circ - 20^\circ) = \tan 50^\circ$।
$$\Rightarrow \frac{\tan 70^\circ - \tan 20^\circ}{1 + \tan 70^\circ \tan 20^\circ} = \tan 50^\circ$$
যেহেতু $\tan 20^\circ = \cot 70^\circ = \frac{1}{\tan 70^\circ}$, তাই $\tan 70^\circ \tan 20^\circ = 1$।
$$\Rightarrow \frac{\tan 70^\circ - \tan 20^\circ}{1 + 1} = \tan 50^\circ \Rightarrow \tan 70^\circ - \tan 20^\circ = 2\tan 50^\circ \Rightarrow \tan 70^\circ = \tan 20^\circ + 2\tan 50^\circ \text{ (প্রমাণিত)।}$$

---

## ৮.৩ অনুশীলনী (Exercises)
1. **অতি-সংক্ষিপ্ত:** $\cos 15^\circ$-এর মান নির্ণয় কর। *(উত্তর: $\frac{\sqrt{3}+1}{2\sqrt{2}}$)*
2. **সংক্ষিপ্ত:** প্রমাণ কর: $\frac{\cos 8^\circ + \sin 8^\circ}{\cos 8^\circ - \sin 8^\circ} = \tan 53^\circ$।
3. **রচনামূলক:** যদি $\tan\alpha + \tan\beta = a$, $\cot\alpha + \cot\beta = b$ এবং $\alpha + \beta = \theta$ হয়, তবে প্রমাণ কর যে, $\cot\theta = \frac{1}{a} - \frac{1}{b}$।
