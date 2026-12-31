# অধ্যায় ১০: গুণিতক কোণের ত্রিকোণমিতিক অনুপাত (Multiple Angles)

**খণ্ড:** খ — ত্রিকোণমিতি (Trigonometry) \| **বিষয় কোড:** `25911` \| **বোর্ড নম্বর:** `8`

---

## অধ্যায়ের শিখনফল (Learning Outcomes)

এই অধ্যায় পাঠ শেষে শিক্ষার্থীরা—
- দ্বিগুণ কোণ ($2A$), ত্রিগুণ কোণ ($3A$) ও উপগুণিতক কোণ ($\frac{A}{2}$)-এর সকল ত্রিকোণমিতিক সূত্র প্রতিপাদন ও প্রয়োগ করতে পারবে।
- $\sin 18^\circ$, $\cos 36^\circ$, $\tan 22.5^\circ$ ইত্যাদির বিশুদ্ধ মান নির্ণয় করতে পারবে।
- গুণিতক ও উপগুণিতক কোণ সংক্রান্ত বিটিইবি বোর্ডের রচনামূলক প্রমাণ সমাধান করতে পারবে।

---

## ১০.১ গুণিতক ও উপগুণিতক কোণের মূল সূত্রাবলি

### ১. দ্বিগুণ কোণের সূত্র (Double Angle Formulas — $2A$)
- $\sin 2A = 2\sin A \cos A = \frac{2\tan A}{1 + \tan^2 A}$
- $\cos 2A = \cos^2 A - \sin^2 A = 1 - 2\sin^2 A = 2\cos^2 A - 1 = \frac{1 - \tan^2 A}{1 + \tan^2 A}$
- $\tan 2A = \frac{2\tan A}{1 - \tan^2 A}$

### ২. অতি-গুরুত্বপূর্ণ রূপান্তর (ক্যালকুলাস ও ইন্টিগ্রেশনে অপরিহার্য!)
$$1 + \cos 2A = 2\cos^2 A \quad \text{এবং} \quad 1 - \cos 2A = 2\sin^2 A$$
$$1 + \cos A = 2\cos^2\frac{A}{2} \quad \text{এবং} \quad 1 - \cos A = 2\sin^2\frac{A}{2}$$

### ৩. ত্রিগুণ কোণের সূত্র (Triple Angle Formulas — $3A$)
- $\sin 3A = 3\sin A - 4\sin^3 A$
- $\cos 3A = 4\cos^3 A - 3\cos A$
- $\tan 3A = \frac{3\tan A - \tan^3 A}{1 - 3\tan^2 A}$

---

## ১০.২ বোর্ড-মানের সমাধানকৃত উদাহরণ (Worked Examples)

### উদাহরণ ১ ($\sin 18^\circ$-এর মান নির্ণয় — বোর্ড কমন):
প্রমাণ কর যে, $\sin 18^\circ = \frac{\sqrt{5} - 1}{4}$।

**সমাধান:**  
ধরি, $\theta = 18^\circ \Rightarrow 5\theta = 90^\circ \Rightarrow 2\theta = 90^\circ - 3\theta$।  
উভয় পক্ষে $\sin$ নিয়ে: $\sin 2\theta = \sin(90^\circ - 3\theta) = \cos 3\theta$।
$$\Rightarrow 2\sin\theta\cos\theta = 4\cos^3\theta - 3\cos\theta$$
যেহেতু $\cos 18^\circ \neq 0$, উভয় পক্ষকে $\cos\theta$ দ্বারা ভাগ করে:
$$2\sin\theta = 4\cos^2\theta - 3 = 4(1 - \sin^2\theta) - 3 = 1 - 4\sin^2\theta$$
$$\Rightarrow 4\sin^2\theta + 2\sin\theta - 1 = 0$$
দ্বিঘাত সূত্র প্রয়োগ করে: $\sin\theta = \frac{-2 \pm \sqrt{4 + 16}}{8} = \frac{-1 \pm \sqrt{5}}{4}$।  
যেহেতু $18^\circ$ ১ম চতুর্ভাগে, তাই $\sin 18^\circ > 0$। অতএব, **$\sin 18^\circ = \frac{\sqrt{5} - 1}{4}$ (প্রমাণিত)।**

### উদাহরণ ২:
প্রমাণ কর: $\frac{\sin 2A}{1 + \cos 2A} = \tan A$।

**সমাধান:**  
বামপক্ষ $= \frac{2\sin A \cos A}{2\cos^2 A} = \frac{\sin A}{\cos A} = \tan A = \text{ডানপক্ষ (প্রমাণিত)।}$

---

## ১০.৩ অনুশীলনী (Exercises)
1. **অতি-সংক্ষিপ্ত:** $\cos 2A$-কে $\tan A$-এর মাধ্যমে প্রকাশ কর। *(উত্তর: $\frac{1-\tan^2 A}{1+\tan^2 A}$)*
2. **সংক্ষিপ্ত:** প্রমাণ কর: $\tan 22.5^\circ = \sqrt{2} - 1$।
3. **রচনামূলক:** প্রমাণ কর যে, $\sqrt{2 + \sqrt{2 + \sqrt{2 + 2\cos 8\theta}}} = 2\cos\theta$।
