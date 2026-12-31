# অধ্যায় ৪: ক্লায়েন্ট-সাইড স্ক্রিপ্টিং — JavaScript ও jQuery
## (Client-Side Scripting: JavaScript, DOM and jQuery)

### ৪.১ জাভাস্ক্রিপ্ট ও DOM ম্যানিপুলেশন
**DOM (Document Object Model)** হলো ব্রাউজারে HTML পেজের একটি ট্রি-ভিত্তিক অবজেক্ট রিপ্রেজেন্টেশন। জাভাস্ক্রিপ্ট দিয়ে DOM পরিবর্তন করে পেজকে ইন্টারেক্টিভ করা হয়।

![DOM Tree and Event Handling](../figures/fig-05-dom-tree-and-event-handling.svg)

```javascript
// DOM Element নির্বাচন ও ইভেন্ট হ্যান্ডলিং
const btn = document.getElementById("submitBtn");
btn.addEventListener("click", function() {
    document.getElementById("msg").innerText = "Form Submitted!";
});
```

---

### ৪.২ ফর্ম ভ্যালিডেশন ও jQuery
* **ক্লায়েন্ট-সাইড ভ্যালিডেশন:** খালি ইনপুট, পাসওয়ার্ডের দৈর্ঘ্য বা ইমেইল ফরম্যাট সার্ভারের কাছে পাঠানোর আগেই ব্রাউজারে যাচাই করা।
* **jQuery:** জাভাস্ক্রিপ্টের একটি সংক্ষিপ্ত ও জনপ্রিয় লাইব্রেরি (*Write Less, Do More*):
  ```javascript
  $("#hideBtn").click(function() {
      $("#box").fadeOut();
  });
  ```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. DOM বলতে কী বোঝায়? `getElementById()` এবং `querySelector()`-এর কাজ লেখো।
2. ক্লায়েন্ট-সাইড ফর্ম ভ্যালিডেশন কেন প্রয়োজন?
3. jQuery কী এবং এর মূল সুবিধা কী?
