# অধ্যায় ৫: ট্রি ও বাইনারি সার্চ ট্রি
## (Trees, Binary Search Tree and Traversals)

### ৫.১ ট্রি (Tree) পরিভাষা ও বাইনারি ট্রি
**ট্রি** হলো একটি হায়ারার্কিক্যাল নন-লিনিয়ার ডেটা স্ট্রাকচার।
* **Root (মূল):** উপরের প্রারম্ভিক নোড।
* **Parent & Child:** যে নোড থেকে শাখা বের হয় সে Parent, শাখার নিচের নোড Child।
* **Leaf Node (পাতা):** যার কোনো চাইল্ড নেই।
* **Binary Tree:** প্রতিটি নোডের **সর্বোচ্চ ২টি** চাইল্ড (Left ও Right) থাকতে পারে।

---

### ৫.২ বাইনারি সার্চ ট্রি (BST) ও ট্রি ট্রাভার্সাল
**BST নিয়ম:** কোনো নোডের বাম সাবট্রির সব মান তার চেয়ে **ছোট** এবং ডান সাবট্রির সব মান তার চেয়ে **বড়** হয়।
* **৩টি Depth-First ট্রাভার্সাল পদ্ধতি:**
  1. **Pre-order (NLR):** Node $\rightarrow$ Left $\rightarrow$ Right
  2. **In-order (LNR):** Left $\rightarrow$ Node $\rightarrow$ Right *(BST-এর In-order ট্রাভার্সাল সবসময় **Ascending/ছোট-থেকে-বড়** ক্রমে ডেটা দেয়)*
  3. **Post-order (LRN):** Left $\rightarrow$ Right $\rightarrow$ Node

![Binary Search Tree and Traversals](../figures/fig-06-binary-search-tree-and-traversals.svg)

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. বাইনারি ট্রি ও বাইনারি সার্চ ট্রির (BST) মধ্যে পার্থক্য লেখো।
2. একটি BST-এর Pre-order, In-order ও Post-order ট্রাভার্সালের ক্রম উদাহরণসহ লেখো।
3. কোন ট্রাভার্সাল পদ্ধতিতে একটি BST-এর উপাদানগুলো ছোট থেকে বড় ক্রমে পাওয়া যায়?
