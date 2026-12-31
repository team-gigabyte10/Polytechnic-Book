# অধ্যায় ১: ক্লায়েন্ট-সাইড ফ্রেমওয়ার্ক ও DOM ম্যানিপুলেশন (Client-side Framework & DOM)

## ১.১ ডকুমেন্ট অবজেক্ট মডেল (DOM - Document Object Model)
ব্রাউজার যখন একটি HTML ডকুমেন্ট লোড করে, তখন সেটি পুরো পেজটিকে একটি **ট্রি স্ট্রাকচার (Tree Structure)** হিসেবে মেমোরিতে তৈরি করে, যাকে **DOM** বলে। JavaScript ব্যবহার করে DOM-এর যেকোনো HTML এলিমেন্ট, অ্যাট্রিবিউট বা CSS স্টাইল ডাইনামিকভাবে পরিবর্তন করা যায়।

**প্রধান DOM সিলেক্টরসমূহ:**
- `document.getElementById("id")`
- `document.querySelector(".class")` / `document.querySelectorAll("tag")`
- `element.innerHTML` / `element.textContent` / `element.style.color`

![চিত্র ১.১: DOM ট্রি স্ট্রাকচার ও ক্লায়েন্ট-সাইড ফ্রেমওয়ার্ক](../figures/fig-02-dom-tree-and-client-framework.svg)

---

## ১.২ ক্লায়েন্ট-সাইড ফ্রেমওয়ার্ক ও JavaScript রানটাইম (Client-side Frameworks & Runtime)
বড় ওয়েব অ্যাপ্লিকেশনের UI দ্রুত ও মডুলারভাবে তৈরি করতে **ক্লায়েন্ট-সাইড ফ্রেমওয়ার্ক/লাইব্রেরি** ব্যবহৃত হয়:
- **React.js:** Component-based UI এবং Virtual DOM ব্যবহার করে।
- **Vue.js:** সহজ ও প্রোগ্রেসিভ ফ্রেমওয়ার্ক, Two-way Data Binding সমর্থিত।
- **Angular:** Google-নির্মিত পূর্ণাঙ্গ TypeScript-ভিত্তিক ফ্রেমওয়ার্ক।
- **JavaScript Runtime:** ব্রাউজারের বাইরে সার্ভার বা কম্পিউটারে JS চালানোর জন্য **Node.js** (V8 Engine-ভিত্তিক) ব্যবহৃত হয়।

```javascript
// DOM Manipulation Example
document.getElementById("btnSave").addEventListener("click", () => {
    const title = document.querySelector("#pageTitle");
    title.textContent = "ডাইনামিক আপডেট সফল হয়েছে!";
    title.style.color = "#059669";
});
```

---

## অনুশীলনী (Questions)
1. DOM কী? JavaScript-এর মাধ্যমে DOM এলিমেন্ট সিলেক্ট করার ৪টি মেথড লেখো।
2. Virtual DOM ও Real DOM-এর মধ্যে পার্থক্য কী?
3. ক্লায়েন্ট-সাইড ফ্রেমওয়ার্ক (React/Vue) ব্যবহারের সুবিধাগুলো লেখো।
