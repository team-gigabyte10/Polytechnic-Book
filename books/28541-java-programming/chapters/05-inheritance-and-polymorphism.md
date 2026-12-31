# অধ্যায় ৫: ইনহেরিট্যান্স ও পলিমরফিজম
## (Inheritance, Polymorphism, Abstract Class and Final)

### ৫.১ ইনহেরিট্যান্স (`extends`) ও `super` কিওয়ার্ড
একটি ক্লাস (Subclass / Child) যখন **`extends`** কিওয়ার্ড ব্যবহার করে অন্য একটি ক্লাসের (Superclass / Parent) বৈশিষ্ট্য ও মেথড উত্তরাধিকার সূত্রে পায়, তখন তাকে **ইনহেরিট্যান্স** বলে।
* **প্রকারভেদ (ক্লাসের ক্ষেত্রে):** Single, Multilevel এবং Hierarchical। *(নোট: জাভায় ক্লাস দিয়ে Multiple Inheritance সরাসরি সমর্থিত নয়, এর জন্য Interface ব্যবহৃত হয়।)*
* **`super` কিওয়ার্ড:** প্যারেন্ট ক্লাসের কনস্ট্রাক্টর (`super()`), মেথড বা ভেরিয়েবল কল করতে ব্যবহৃত হয়।

![Java Inheritance and Polymorphism](../figures/fig-06-java-inheritance-and-polymorphism.svg)

---

### ৫.২ মেথড ওভাররাইডিং ও ডাইনামিক মেথড ডিসপ্যাচ
প্যারেন্ট ক্লাসের কোনো মেথডকে চাইল্ড ক্লাসে **একই নাম ও একই প্যারামিটারসহ** পুনরায় লিখলে তাকে **মেথড ওভাররাইডিং (Method Overriding — Runtime Polymorphism)** বলে। প্যারেন্ট রেফারেন্সে চাইল্ড অবজেক্ট রেখে কল করলে রানটাইমে চাইল্ডের মেথড নির্বাহ হয় (**Dynamic Method Dispatch**)।

```java
class Shape {
    void draw() { System.out.println("Drawing Shape"); }
}
class Circle extends Shape {
    @Override
    void draw() { System.out.println("Drawing Circle"); }
}
```

---

### ৫.৩ `abstract` ক্লাস এবং `final` কিওয়ার্ড
* **`abstract` ক্লাস:** এমন ক্লাস যার অবজেক্ট তৈরি করা যায় না (`new` করা যায় না) এবং এতে বডি-বিহীন `abstract` মেথড থাকতে পারে।
* **`final` কিওয়ার্ড:**
  * `final` ভেরিয়েবল $\rightarrow$ ধ্রুবক (Constant, মান পরিবর্তন করা যায় না)।
  * `final` মেথড $\rightarrow$ ওভাররাইড করা যায় না।
  * `final` ক্লাস $\rightarrow$ ইনহেরিট (`extends`) করা যায় না।

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. মেথড ওভারলোডিং ও মেথড ওভাররাইডিংয়ের মধ্যে পার্থক্য লেখো।
2. জাভায় `super` ও `final` কিওয়ার্ডের ব্যবহার উদাহরণসহ লেখো।
3. `abstract` ক্লাস কী? এর অবজেক্ট তৈরি করা যায় কি?
