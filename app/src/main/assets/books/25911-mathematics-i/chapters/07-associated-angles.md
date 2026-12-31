# অধ্যায় ৭: সংযুক্ত কোণের ত্রিকোণমিতিক অনুপাত (Associated Angles)

**খণ্ড:** খ — ত্রিকোণমিতি (Trigonometry) \| **বিষয় কোড:** `25911` \| **বোর্ড নম্বর:** `5`

---

## অধ্যায়ের শিখনফল (Learning Outcomes)

এই অধ্যায় পাঠ শেষে শিক্ষার্থীরা—
- কোণের পরিমাপের ষাটমূলক (Degree) ও বৃত্তীয় (Radian) পদ্ধতির সম্পর্ক ($\pi\text{ rad} = 180^\circ$) প্রয়োগ করতে পারবে।
- চারটি চতুর্ভাগে (Quadrants) ত্রিকোণমিতিক অনুপাতগুলোর চিহ্ন (**ASTC নিয়ম**) নির্ণয় করতে পারবে।
- $(n \cdot 90^\circ \pm \theta)$ আকারের যেকোনো বড় বা ঋণাত্মক সংযুক্ত কোণের মান নির্ণয় করতে পারবে।

---

## ৭.১ চার চতুর্ভাগের চিহ্ন (ASTC Rule) ও রূপান্তর নিয়ম

![চিত্র ৭.১: একক বৃত্তে চার চতুর্ভাগের ASTC চিহ্ন-নিয়ম ও কোণ রূপান্তর চার্ট](../figures/fig-06-astc-quadrant-circle.svg)

### সংযুক্ত কোণ $(n \cdot 90^\circ \pm \theta)$ নির্ণয়ের ২-ধাপ স্বর্ণনিয়ম:
1. **ধাপ ১ (অনুপাত পরিবর্তন):**
   - $n$ **জোড় (Even)** হলে অনুপাত **অপরিবর্তিত** থাকবে ($\sin \to \sin$, $\cos \to \cos$, $\tan \to \tan$)।
   - $n$ **বিজোড় (Odd)** হলে অনুপাত **পরিবর্তিত** হবে: $\sin \leftrightarrow \cos$, $\tan \leftrightarrow \cot$, $\sec \leftrightarrow \csc$।
2. **ধাপ ২ (চিহ্ন নির্ধারণ):** প্রদত্ত কোণটি কোন চতুর্ভাগে পড়ে তা দেখে **মূল অনুপাতটির** ASTC চিহ্ন বসাতে হবে:
   - **১ম চতুর্ভাগ ($0^\circ$–$90^\circ$):** **A**ll (সব ধনাত্মক)
   - **২য় চতুর্ভাগ ($90^\circ$–$180^\circ$):** **S**ine ও $\csc$ ধনাত্মক
   - **৩য় চতুর্ভাগ ($180^\circ$–$270^\circ$):** **T**an ও $\cot$ ধনাত্মক
   - **৪র্থ চতুর্ভাগ ($270^\circ$–$360^\circ$):** **C**os ও $\sec$ ধনাত্মক

### ঋণাত্মক কোণের নিয়ম (Negative Angles)
$$\sin(-\theta) = -\sin\theta, \quad \cos(-\theta) = +\cos\theta, \quad \tan(-\theta) = -\tan\theta$$
$$\csc(-\theta) = -\csc\theta, \quad \sec(-\theta) = +\sec\theta, \quad \cot(-\theta) = -\cot\theta$$

---

## ৭.২ বোর্ড-মানের সমাধানকৃত উদাহরণ (Worked Examples)

### উদাহরণ ১ (বৃহৎ কোণের মান নির্ণয়):
$\sin 750^\circ$ এবং $\tan(-1380^\circ)$-এর মান নির্ণয় কর।

**সমাধান:**
1. $\sin 750^\circ = \sin(8 \times 90^\circ + 30^\circ)$। এখানে $n = 8$ (জোড়) এবং কোণটি ১ম চতুর্ভাগে।  
   সুতরাং $\sin 750^\circ = +\sin 30^\circ = \frac{1}{2}$।
2. $\tan(-1380^\circ) = -\tan(1380^\circ) = -\tan(15 \times 90^\circ + 30^\circ)$। এখানে $n = 15$ (বিজোড় → $\cot$) এবং $1380^\circ$ পড়ে ৪র্থ চতুর্ভাগে (যেখানে $\tan$ ঋণাত্মক)।  
   সুতরাং $-\tan(15 \times 90^\circ + 30^\circ) = -(-\cot 30^\circ) = +\sqrt{3}$।

### উদাহরণ ২ (বোর্ড কমন প্রমাণ):
দেখাও যে, $\sin^2\frac{\pi}{8} + \sin^2\frac{3\pi}{8} + \sin^2\frac{5\pi}{8} + \sin^2\frac{7\pi}{8} = 2$।

**সমাধান:**  
লক্ষ করি: $\frac{7\pi}{8} = \pi - \frac{\pi}{8} \Rightarrow \sin\frac{7\pi}{8} = \sin\frac{\pi}{8}$ এবং $\frac{5\pi}{8} = \pi - \frac{3\pi}{8} \Rightarrow \sin\frac{5\pi}{8} = \sin\frac{3\pi}{8}$।  
আবার $\frac{3\pi}{8} = \frac{\pi}{2} - \frac{\pi}{8} \Rightarrow \sin\frac{3\pi}{8} = \cos\frac{\pi}{8}$।  
অতএব, বামপক্ষ $= 2\left(\sin^2\frac{\pi}{8} + \sin^2\frac{3\pi}{8}\right) = 2\left(\sin^2\frac{\pi}{8} + \cos^2\frac{\pi}{8}\right) = 2 \times 1 = 2$ (প্রমাণিত)।

---

## ৭.৩ অনুশীলনী (Exercises)
1. **অতি-সংক্ষিপ্ত:** $\cos(-420^\circ)$ এবং $\sec 300^\circ$-এর মান নির্ণয় কর। *(উত্তর: $\frac{1}{2}$ এবং $2$)*
2. **সংক্ষিপ্ত:** $\tan\theta = \frac{5}{12}$ এবং $\cos\theta$ ঋণাত্মক হলে $\sin\theta$ ও $\sec\theta$-এর মান নির্ণয় কর। *(উত্তর: $-\frac{5}{13}$, $-\frac{13}{12}$)*
3. **রচনামূলক:** প্রমাণ কর যে, $\cos^2\frac{\pi}{12} + \cos^2\frac{5\pi}{12} + \cos^2\frac{7\pi}{12} + \cos^2\frac{11\pi}{12} = 2$।
