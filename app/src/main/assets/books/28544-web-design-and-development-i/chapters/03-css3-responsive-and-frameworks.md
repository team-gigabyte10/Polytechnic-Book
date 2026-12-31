# অধ্যায় ৩: CSS3, রেসপনসিভ ডিজাইন ও ফ্রেমওয়ার্ক
## (CSS3 Box Model, Flexbox, Media Queries and Frameworks)

### ৩.১ CSS3 বক্স মডেল ও সিলেক্টর (Box Model)
HTML-এর প্রতিটি এলিমেন্টকে একটি আয়তাকার বক্স হিসেবে ধরা হয়, যার ৪টি স্তর আছে:
**Content** $\rightarrow$ **Padding** (ভিতরের ফাঁকা জায়গা) $\rightarrow$ **Border** (সীমানা) $\rightarrow$ **Margin** (বাইরের ফাঁকা জায়গা)।

![CSS Box Model and Flexbox](../figures/fig-04-css-box-model-and-flexbox.svg)

---

### ৩.২ Flexbox ও রেসপনসিভ ডিজাইন (Media Queries)
* **Flexbox:** এক-মাত্রিক (Row/Column) রেসপনসিভ লেআউট তৈরির আধুনিক পদ্ধতি (`display: flex; justify-content: center;`)।
* **Media Query:** মোবাইল, ট্যাবলেট ও ডেস্কটপের স্ক্রিন সাইজ অনুযায়ী ভিন্ন CSS প্রয়োগ করে:
```css
@media (max-width: 768px) {
    .container { flex-direction: column; }
}
```
* **CSS ফ্রেমওয়ার্ক:** **Bootstrap** (১২-কলাম গ্রিড সিস্টেম: `col-md-6`, `btn-primary`) এবং **Tailwind CSS** (Utility-first ফ্রেমওয়ার্ক) দ্রুত রেসপনসিভ UI তৈরিতে ব্যবহৃত হয়।

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. CSS Box Model-এর ৪টি স্তর চিত্রসহ বর্ণনা করো।
2. রেসপনসিভ ওয়েব ডিজাইনে `@media` কোয়েরির ভূমিকা কী?
3. Bootstrap-এর ১২-কলাম গ্রিড সিস্টেম কীভাবে কাজ করে?
