# অধ্যায় ৪: ক্লাস, অবজেক্ট, মেথড ও কনস্ট্রাক্টর
## (Classes, Objects, Methods and Constructors)

### ৪.১ ক্লাস, অবজেক্ট ও `this` কিওয়ার্ড
* **ক্লাস (Class):** অবজেক্ট তৈরির নকশা (Template), যাতে ফিল্ড (Variables) ও মেথড (Methods) থাকে।
* **অবজেক্ট (Object):** `new` কিওয়ার্ড ব্যবহার করে ক্লাস থেকে মেমোরিতে (Heap) তৈরি করা বাস্তব ইনস্ট্যান্স।
* **`this` কিওয়ার্ড:** বর্তমান অবজেক্টকে নির্দেশ করে (ইনস্ট্যান্স ভেরিয়েবল ও লোকাল প্যারামিটারের নাম এক হলে পার্থক্য করতে ব্যবহৃত হয়)।

![Class Object and Heap Memory](../figures/fig-05-class-object-heap-memory.svg)

---

### ৪.২ মেথড ওভারলোডিং ও কনস্ট্রাক্টর (Overloading & Constructors)
1. **মেথড ওভারলোডিং (Method Overloading — Compile-time Polymorphism):** একই ক্লাসে **একই নামের** একাধিক মেথড থাকা, যাদের প্যারামিটারের সংখ্যা বা টাইপ ভিন্ন।
2. **কনস্ট্রাক্টর (Constructor):** ক্লাসের নামের সমান নামের বিশেষ মেথড, যার কোনো রিটার্ন টাইপ (`void`-ও না) থাকে না। অবজেক্ট তৈরির সময় স্বয়ংক্রিয়ভাবে কল হয়।
   * **Default Constructor** (প্যারামিটারহীন) এবং **Parameterized Constructor** (প্যারামিটারযুক্ত)।

```java
class Box {
    double width, height;

    Box() { width = height = 1.0; }                  // Default Constructor
    Box(double w, double h) { this.width = w; this.height = h; } // Overloaded

    double area() { return width * height; }
}
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. ক্লাস ও অবজেক্টের মধ্যে পার্থক্য উদাহরণসহ লেখো।
2. কনস্ট্রাক্টরের ৩টি বৈশিষ্ট্য লেখো। সাধারণ মেথডের সাথে এর পার্থক্য কী?
3. মেথড ওভারলোডিংয়ের একটি জাভা প্রোগ্রাম লেখো।
