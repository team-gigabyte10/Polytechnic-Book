# অধ্যায় ১১: বিপরীত বৃত্তীয় ফাংশন (Inverse Circular Functions)

**খণ্ড:** খ — ত্রিকোণমিতি (Trigonometry) \| **বিষয় কোড:** `25911` \| **বোর্ড নম্বর:** `8`

---

## অধ্যায়ের শিখনফল (Learning Outcomes)

এই অধ্যায় পাঠ শেষে শিক্ষার্থীরা—
- বিপরীত বৃত্তীয় ফাংশন ($\sin^{-1} x, \cos^{-1} x, \tan^{-1} x$ ইত্যাদি)-এর সংজ্ঞা, ডোমেইন ও মুখ্য মানের (Principal Value) সীমা ব্যাখ্যা করতে পারবে।
- $\tan^{-1} x \pm \tan^{-1} y$ এবং $2\tan^{-1} x$-এর রূপান্তর সূত্র প্রয়োগ করতে পারবে।
- সমকোণী ত্রিভুজ পদ্ধতিতে এক বিপরীত ফাংশনকে অন্য ফাংশনে রূপান্তর করে বোর্ড-মানের অভেদ ও সমীকরণ সমাধান করতে পারবে।

---

## ১১.১ বিপরীত বৃত্তীয় ফাংশনের মৌলিক সূত্রাবলি

যদি $\sin\theta = x$ হয়, তবে $\theta = \sin^{-1} x$ *(সতর্কতা: $\sin^{-1} x \neq \frac{1}{\sin x}$!)*।

### ১. পূরক কোণ অভেদ (Complementary Identities)
$$\sin^{-1} x + \cos^{-1} x = \frac{\pi}{2}, \quad \tan^{-1} x + \cot^{-1} x = \frac{\pi}{2}, \quad \sec^{-1} x + \csc^{-1} x = \frac{\pi}{2}$$

### ২. যোগ ও বিয়োগের স্বর্ণসূত্র (বোর্ড পরীক্ষায় সর্বাধিক ব্যবহৃত)
$$\tan^{-1} x + \tan^{-1} y = \tan^{-1}\left(\frac{x + y}{1 - xy}\right) \quad (xy < 1)$$
$$\tan^{-1} x - \tan^{-1} y = \tan^{-1}\left(\frac{x - y}{1 + xy}\right)$$
$$2\tan^{-1} x = \sin^{-1}\left(\frac{2x}{1 + x^2}\right) = \cos^{-1}\left(\frac{1 - x^2}{1 + x^2}\right) = \tan^{-1}\left(\frac{2x}{1 - x^2}\right)$$

### ৩. সাইন ও কোসাইনের যোগ-বিয়োগ সূত্র
$$\sin^{-1} x \pm \sin^{-1} y = \sin^{-1}\left(x\sqrt{1 - y^2} \pm y\sqrt{1 - x^2}\right)$$
$$\cos^{-1} x \pm \cos^{-1} y = \cos^{-1}\left(xy \mp \sqrt{1 - x^2}\sqrt{1 - y^2}\right)$$

---

## ১১.২ বোর্ড-মানের সমাধানকৃত উদাহরণ (Worked Examples)

### উদাহরণ ১ (বোর্ড কমন প্রমাণ):
প্রমাণ কর যে, $\tan^{-1}\frac{1}{2} + \tan^{-1}\frac{1}{3} = \frac{\pi}{4}$।

**সমাধান:**  
বামপক্ষ $= \tan^{-1}\left(\frac{\frac{1}{2} + \frac{1}{3}}{1 - \frac{1}{2}\cdot\frac{1}{3}}\right) = \tan^{-1}\left(\frac{\frac{5}{6}}{1 - \frac{1}{6}}\right) = \tan^{-1}\left(\frac{\frac{5}{6}}{\frac{5}{6}}\right) = \tan^{-1}(1) = \frac{\pi}{4}$ (প্রমাণিত)।

### উদাহরণ ২ (ত্রিভুজ রূপান্তর ও $2\tan^{-1} x$):
প্রমাণ কর: $2\tan^{-1}\frac{1}{3} + \tan^{-1}\frac{1}{7} = \frac{\pi}{4}$।

**সমাধান:**  
প্রথমে $2\tan^{-1}\frac{1}{3} = \tan^{-1}\left(\frac{2\cdot\frac{1}{3}}{1 - \frac{1}{9}}\right) = \tan^{-1}\left(\frac{\frac{2}{3}}{\frac{8}{9}}\right) = \tan^{-1}\frac{3}{4}$।  
এখন বামপক্ষ $= \tan^{-1}\frac{3}{4} + \tan^{-1}\frac{1}{7} = \tan^{-1}\left(\frac{\frac{3}{4} + \frac{1}{7}}{1 - \frac{3}{4}\cdot\frac{1}{7}}\right) = \tan^{-1}\left(\frac{\frac{25}{28}}{\frac{25}{28}}\right) = \tan^{-1}(1) = \frac{\pi}{4}$ (প্রমাণিত)।

### উদাহরণ ৩ (সমীকরণ সমাধান):
সমাধান কর: $\tan^{-1} x + \tan^{-1}(1 - x) = \tan^{-1}\frac{4}{3}$।

**সমাধান:**  
$$\tan^{-1}\left(\frac{x + 1 - x}{1 - x(1 - x)}\right) = \tan^{-1}\frac{4}{3} \Rightarrow \frac{1}{1 - x + x^2} = \frac{4}{3}$$
$$\Rightarrow 4x^2 - 4x + 4 = 3 \Rightarrow 4x^2 - 4x + 1 = 0 \Rightarrow (2x - 1)^2 = 0 \Rightarrow x = \frac{1}{2}$$

---

## ১১.৩ অনুশীলনী (Exercises)
1. **অতি-সংক্ষিপ্ত:** $\sin\left(\tan^{-1}\frac{3}{4}\right)$-এর মান নির্ণয় কর। *(উত্তর: $\frac{3}{5}$)*
2. **সংক্ষিপ্ত:** প্রমাণ কর: $\sin^{-1}\frac{3}{5} + \sin^{-1}\frac{8}{17} = \sin^{-1}\frac{77}{85}$।
3. **রচনামূলক:** প্রমাণ কর যে, $\tan^{-1}\frac{1}{5} + \tan^{-1}\frac{1}{7} + \tan^{-1}\frac{1}{3} + \tan^{-1}\frac{1}{8} = \frac{\pi}{4}$।
