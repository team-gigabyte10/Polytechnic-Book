# অধ্যায় ৩: প্রসেস সিনক্রোনাইজেশন ও ডেডলক (Synchronization & Deadlock)

## ৩.১ প্রসেস সিনক্রোনাইজেশন ও সেমাফোর (Synchronization & Semaphore)
একাধিক প্রসেস যখন শেয়ার্ড ডেটা একই সাথে পরিবর্তন করতে চায়, তখন **Race Condition** ঘটে। যে কোড অংশে শেয়ার্ড রিসোর্স ব্যবহৃত হয়, তাকে **Critical Section** বলে।
- **Semaphore ($S$):** ১৯৬৫ সালে Dijkstra প্রবর্তিত একটি ইন্টিজার ভেরিয়েবল, যা দুটি অ্যাটমিক অপারেশন — **`wait(S)`** ($P$) ও **`signal(S)`** ($V$)-এর মাধ্যমে **Mutual Exclusion** নিশ্চিত করে।

## ৩.২ ডেডলক (Deadlock) ও এর ৪টি শর্ত
যখন দুই বা ততোধিক প্রসেস একে অপরের দখলে থাকা রিসোর্স ছাড়ার জন্য চিরকাল অপেক্ষা করতে থাকে এবং কেউই এগোতে পারে না, তখন তাকে **Deadlock** বলে।

**Coffman-এর ৪টি আবশ্যিক শর্ত (সবগুলো একসাথে ঘটলে Deadlock হয়):**
1. **Mutual Exclusion:** রিসোর্স এক সময়ে কেবল একটি প্রসেস ব্যবহার করতে পারবে।
2. **Hold and Wait:** একটি রিসোর্স ধরে রেখে অন্য রিসোর্সের জন্য অপেক্ষা করা।
3. **No Preemption:** জোরপূর্বক রিসোর্স কেড়ে নেওয়া যাবে না।
4. **Circular Wait:** প্রসেসগুলোর মধ্যে একটি বৃত্তাকার অপেক্ষার চেইন তৈরি হওয়া।

![চিত্র ৩.১: ডেডলকের ৪টি শর্ত ও ব্যাংকার্স অ্যালগরিদম](../figures/fig-04-deadlock-and-synchronization.svg)

---

## ৩.৩ ডেডলক মোকাবিলা (Handling Deadlocks)
1. **Deadlock Prevention:** ৪টি শর্তের যেকোনো একটি ভেঙে দেওয়া।
2. **Deadlock Avoidance:** **Banker's Algorithm** ব্যবহার করে প্রতিটি রিসোর্স বরাদ্দের আগে সিস্টেমটি **Safe State**-এ আছে কিনা যাচাই করা।
3. **Deadlock Detection & Recovery:** Resource Allocation Graph (RAG) দিয়ে শনাক্ত করে প্রসেস টার্মিনেট বা রোলব্যাক করা।

---

## অনুশীলনী (Questions)
1. Critical Section এবং Semaphore-এর `wait()` ও `signal()` অপারেশন ব্যাখ্যা করো।
2. ডেডলক কী? ডেডলক ঘটার ৪টি আবশ্যিক শর্ত বর্ণনা করো।
3. Banker's Algorithm কীভাবে Deadlock Avoidance-এ ব্যবহৃত হয়?
