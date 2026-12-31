# অধ্যায় ৬: সার্চিং ও সর্টিং অ্যালগরিদম
## (Searching and Sorting Algorithms)

### ৬.১ সার্চিং অ্যালগরিদম (Linear vs Binary Search)
1. **লিনিয়ার সার্চ (Linear Search):** শুরু থেকে শেষ পর্যন্ত প্রতিটি উপাদান একে একে মিলিয়ে দেখা। আনসর্টেড ডেটায় কাজ করে। Time Complexity: $O(n)$।
2. **বাইনারি সার্চ (Binary Search):** কেবল **সর্টেড (Sorted)** অ্যারেতে কাজ করে। প্রতি ধাপে মাঝের উপাদান (`mid = (low + high) / 2`) পরীক্ষা করে সার্চ পরিসর অর্ধেক করে ফেলে। Time Complexity: $O(\log n)$।

---

### ৬.২ সর্টিং অ্যালগরিদমসমূহ (Sorting Algorithms)
1. **Bubble Sort:** পাশাপাশি দুটি উপাদান তুলনা করে বড়টিকে ডানে পাঠায়। $O(n^2)$।
2. **Selection Sort:** প্রতি ধাপে সবচেয়ে ছোট উপাদান খুঁজে এনে শুরুতে বসায়। $O(n^2)$।
3. **Insertion Sort:** প্রতিটি উপাদানকে তার পূর্বের সর্টেড অংশের সঠিক স্থানে বসায় (তাস সাজানোর মতো)। $O(n^2)$, প্রায়-সর্টেড ডেটায় $O(n)$।
4. **Merge Sort:** *Divide and Conquer* নীতিতে অ্যারে দুই ভাগ করে সর্ট ও মার্জ করে। সব ক্ষেত্রে $O(n \log n)$।
5. **Quick Sort:** একটি **Pivot** ধরে ছোটগুলো বামে ও বড়গুলো ডানে রাখে (Partition)। গড় কমপ্লেক্সিটি $O(n \log n)$, Worst-case $O(n^2)$।

![Binary Search and Sorting Comparison](../figures/fig-07-binary-search-and-sorting-comparison.svg)

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. লিনিয়ার সার্চ ও বাইনারি সার্চের মধ্যে ৩টি পার্থক্য লেখো।
2. `[40, 10, 30, 20]` অ্যারেকে Bubble Sort-এর প্রথম পাস শেষে কী অবস্থায় পাওয়া যাবে?
3. Merge Sort ও Quick Sort-এর Time Complexity তুলনা করো।
