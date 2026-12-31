# অধ্যায় ২: অবজেক্ট-ওরিয়েন্টেড প্রোগ্রামিং (OOP: Classes, Inheritance & Interfaces)

## ২.১ ক্লাস, অবজেক্ট ও কনস্ট্রাক্টর
- **ক্লাস (Class):** এটি একটি ব্লু-প্রিন্ট বা টেমপ্লেট যা ডেটা (Fields) ও আচরণ (Methods) ধারণ করে।
- **অবজেক্ট (Object):** ক্লাসের বাস্তব উদাহরণ বা ইনস্ট্যান্স (`new` কীওয়ার্ড দিয়ে তৈরি হয়)।
- **কনস্ট্রাক্টর (Constructor):** ক্লাসের নামের সমান নামবিশিষ্ট বিশেষ মেথড, যা অবজেক্ট তৈরির সময় স্বয়ংক্রিয়ভাবে কল হয় এবং কোনো রিটার্ন টাইপ থাকে না।

## ২.২ OOP-এর ৪টি মূল স্তম্ভ (Four Pillars of OOP)
1. **এনক্যাপসুলেশন (Encapsulation):** ডেটা (`private` ফিল্ড) ও মেথডকে একত্রে একটি ক্লাসে আবদ্ধ রাখা এবং `getter`/`setter` দিয়ে অ্যাক্সেস নিয়ন্ত্রণ করা।
2. **ইনহেরিটেন্স (Inheritance):** `extends` কীওয়ার্ড ব্যবহার করে একটি সাবক্লাস (Subclass) প্যারেন্ট ক্লাসের (Superclass) বৈশিষ্ট্য অর্জন করে। এতে কোডের পুনঃব্যবহারযোগ্যতা (Reusability) বাড়ে।
3. **পলিমরফিজম (Polymorphism):** একই নামের মেথডের ভিন্ন ভিন্ন আচরণ —
   - **Compile-time (Method Overloading):** একই ক্লাসে একই নামে ভিন্ন প্যারামিটারের মেথড।
   - **Runtime (Method Overriding):** সাবক্লাসে প্যারেন্ট ক্লাসের মেথডকে `@Override` করে নতুনভাবে লেখা।
4. **অ্যাবস্ট্রাকশন (Abstraction):** অভ্যন্তরীণ জটিলতা লুকিয়ে রেখে কেবল প্রয়োজনীয় কার্যকারিতা প্রদর্শন (`abstract class` ও `interface`)।

![চিত্র ২.১: জাভা OOP-এর ৪টি স্তম্ভ ও ইন্টারফেস কাঠামো](../figures/fig-03-java-oop-pillars.svg)

---

## ২.৩ অ্যাবস্ট্রাক্ট ক্লাস বনাম ইন্টারফেস (Abstract Class vs Interface)
- **Abstract Class:** `abstract` এবং সাধারণ (concrete) উভয় মেথড থাকতে পারে; একটি ক্লাস কেবল **একটি** অ্যাবস্ট্রাক্ট ক্লাসকে `extends` করতে পারে।
- **Interface:** এটি সম্পূর্ণ অ্যাবস্ট্রাকশনের জন্য ব্যবহৃত হয় (`implements` কীওয়ার্ড)। জাভাতে **মাল্টিপল ইনহেরিটেন্স (Multiple Inheritance)** অর্জনের জন্য ইন্টারফেস ব্যবহার করা হয়।

```java
interface Printable {
    void printReceipt();
}

class Invoice implements Printable {
    @Override
    public void printReceipt() {
        System.out.println("Printing Invoice Receipt...");
    }
}
```

---

## অনুশীলনী (Questions)
1. Method Overloading ও Method Overriding-এর মধ্যে পার্থক্য উদাহরণসহ লেখো।
2. জাভাতে `interface` কেন ব্যবহার করা হয়? Abstract Class-এর সাথে এর পার্থক্য কী?
3. `super` এবং `this` কীওয়ার্ডের ব্যবহার লেখো।
