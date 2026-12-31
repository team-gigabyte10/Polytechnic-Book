# অধ্যায় ৬: প্যাকেজ, অ্যাক্সেস মডিফায়ার ও ইন্টারফেস
## (Packages, Access Modifiers and Interfaces)

### ৬.১ প্যাকেজ (Packages) ও অ্যাক্সেস মডিফায়ার
সম্পর্কিত ক্লাস ও ইন্টারফেসগুলোকে সুশৃঙ্খলভাবে সাজিয়ে রাখার ফোল্ডার বা নেমস্পেসকে **প্যাকেজ (Package)** বলে (যেমন: বিল্ট-ইন `java.util`, `java.io`, `java.lang`)।
* **কাস্টম প্যাকেজ:** ফাইলের শুরুতে `package mypack;` লিখে এবং `import mypack.*;` দিয়ে অন্য ক্লাসে ব্যবহার করা যায়।

**৪টি অ্যাক্সেস মডিফায়ার (Access Modifiers):**
1. `private`: কেবল একই ক্লাসের ভিতরে অ্যাক্সেসযোগ্য।
2. `default` (কোনো কিওয়ার্ড নেই): একই প্যাকেজের মধ্যে অ্যাক্সেসযোগ্য।
3. `protected`: একই প্যাকেজ এবং অন্য প্যাকেজের সাবক্লাসে অ্যাক্সেসযোগ্য।
4. `public`: যেকোনো স্থান থেকে অ্যাক্সেসযোগ্য।

![Packages, Access Modifiers and Interfaces](../figures/fig-07-packages-access-modifiers-interfaces.svg)

---

### ৬.২ ইন্টারফেস (`interface`) ও মাল্টিপল ইনহেরিট্যান্স
**ইন্টারফেস** হলো ক্লাসের একটি সম্পূর্ণ অ্যাবস্ট্রাক্ট নকশা (Blueprint), যাতে কেবল অ্যাবস্ট্রাক্ট মেথড ও `public static final` ধ্রুবক থাকে। একটি ক্লাস **`implements`** কিওয়ার্ড ব্যবহার করে **একাধিক ইন্টারফেস** একসাথে বাস্তবায়ন করতে পারে—এভাবেই জাভায় **Multiple Inheritance** অর্জন করা হয়।

```java
interface Printable { void print(); }
interface Scannable { void scan(); }

class AllInOnePrinter implements Printable, Scannable {
    public void print() { System.out.println("Printing..."); }
    public void scan()  { System.out.println("Scanning..."); }
}
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. জাভার ৪টি অ্যাক্সেস মডিফায়ারের অ্যাক্সেস সীমা টেবিল আকারে লেখো।
2. ইন্টারফেস ও অ্যাবস্ট্রাক্ট ক্লাসের মধ্যে ৪টি পার্থক্য লেখো।
3. ইন্টারফেস ব্যবহার করে জাভায় কীভাবে মাল্টিপল ইনহেরিট্যান্স বাস্তবায়ন করা হয়? উদাহরণ দাও।
