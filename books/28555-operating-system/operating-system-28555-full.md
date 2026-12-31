# অপারেটিং সিস্টেম (Operating System)
**বিষয় কোড:** `28555` | **প্রবিধান:** ২০২২ (বাংলাদেশ কারিগরি শিক্ষা বোর্ড - BTEB)  
**বিভাগ:** কম্পিউটার সায়েন্স অ্যান্ড টেকনোলজি (CST — ৫ম সেমিস্টার)  
**T-P-C:** `2 - 3 - 3` (তত্ত্বীয় ২ ঘণ্টা, ব্যবহারিক ৩ ঘণ্টা, ক্রেডিট ৩)  
**মোট নম্বর:** ১৫০ (তত্ত্বীয় ১০০ [ধারাবাহিক ৪০ + ফাইনাল ৬০] + ব্যবহারিক ৫০ [ধারাবাহিক ২৫ + ফাইনাল ২৫])

---

## ১. বই পরিচিতি (Book Overview)
হার্ডওয়্যার ও ব্যবহারকারীর মধ্যে সেতুবন্ধন হিসেবে কাজ করা **অপারেটিং সিস্টেম (`28555`)** কম্পিউটার সায়েন্সের অন্যতম মৌলিক বিষয়। প্রসেস ও CPU শিডিউলিং, ডেডলক প্রতিরোধ, পেজিং ও ভার্চুয়াল মেমোরি, ফাইল সিস্টেম, ডিস্ক শিডিউলিং এবং Linux Shell প্রোগ্রামিং সম্পর্কে তত্ত্বীয় ও ব্যবহারিক দক্ষতা অর্জনের জন্য এই বইটি BTEB প্রবিধান-২০২২ অনুযায়ী প্রণীত।

![চিত্র ০.১: অপারেটিং সিস্টেম (২৮৫৫৫) সিলেবাস মানচিত্র](figures/fig-01-os-syllabus-map.svg)

---

## ২. নম্বর বণ্টন (Marks Distribution)

| মূল্যায়নের ধরন | উপাদান | নম্বর | পাস নম্বর |
| :--- | :--- | :---: | :---: |
| **তত্ত্বীয় ধারাবাহিক (TC)** | ক্লাস টেস্ট, কুইজ, অ্যাসাইনমেন্ট, মিড-টার্ম | ৪০ | ১৬ |
| **তত্ত্বীয় সমাপনী (TF)** | বোর্ড ফাইনাল পরীক্ষা | ৬০ | ২৪ |
| **ব্যবহারিক ধারাবাহিক (PC)** | ল্যাব ওয়ার্ক, শেল স্ক্রিপ্ট, জব শিট | ২৫ | ১০ |
| **ব্যবহারিক সমাপনী (PF)** | বোর্ড ব্যবহারিক পরীক্ষা ও ভাইভা | ২৫ | ১০ |
| **সর্বমোট** | — | **১৫০** | **ক্রেডিট: ৩** |

---

## ৩. অধ্যায়ভিত্তিক সূচিপত্র (Table of Contents)

1. **অধ্যায় ১:** অপারেটিং সিস্টেম পরিচিতি ও কাঠামো (*OS Introduction & Structures*)
2. **অধ্যায় ২:** প্রসেস ম্যানেজমেন্ট ও CPU শিডিউলিং (*Process & CPU Scheduling*)
3. **অধ্যায় ৩:** প্রসেস সিনক্রোনাইজেশন ও ডেডলক (*Synchronization & Deadlock*)
4. **অধ্যায় ৪:** মেমোরি ম্যানেজমেন্ট ও ভার্চুয়াল মেমোরি (*Memory & Virtual Memory*)
5. **অধ্যায় ৫:** ফাইল সিস্টেম ও ডিস্ক শিডিউলিং (*File System & Disk Scheduling*)
6. **অধ্যায় ৬:** OS নিরাপত্তা, সুরক্ষা ও লিনাক্স শেল (*Security & Linux Shell*)
7. **অধ্যায় ৭:** ব্যবহারিক ল্যাব ও মডেল প্রশ্নাবলি (*Practicals & Model Questions*)

---

# অধ্যায় ১: অপারেটিং সিস্টেম পরিচিতি ও কাঠামো (OS Introduction & Structures)

## ১.১ অপারেটিং সিস্টেম (OS) কী ও এর প্রধান কার্যাবলি
**অপারেটিং সিস্টেম (Operating System)** হলো এমন একটি সিস্টেম সফটওয়্যার, যা কম্পিউটারের হার্ডওয়্যার রিসোর্স (CPU, RAM, Storage, I/O) পরিচালনা করে এবং ব্যবহারকারী ও অ্যাপ্লিকেশন প্রোগ্রামের জন্য একটি সহজ ইন্টারফেস প্রদান করে।
- **প্রধান কাজসমূহ:** প্রসেস ম্যানেজমেন্ট, মেমোরি ম্যানেজমেন্ট, ফাইল সিস্টেম ম্যানেজমেন্ট, ডিভাইস ড্রাইভার নিয়ন্ত্রণ এবং সিস্টেম সিকিউরিটি।

## ১.২ অপারেটিং সিস্টেমের প্রকারভেদ (Types of OS)
1. **Batch OS:** একই ধরনের কাজ (Jobs) ব্যাচে ভাগ করে কোনো ইন্টারঅ্যাকশন ছাড়াই রান করে।
2. **Multiprogrammed OS:** মেমোরিতে একাধিক প্রোগ্রাম রেখে CPU-কে সর্বদা ব্যস্ত রাখে।
3. **Time-Sharing / Multitasking OS:** প্রতিটি প্রসেসকে ছোট ছোট **Time Quantum** দিয়ে একসাথে অনেক কাজ চালায় (যেমন: Linux, Windows, macOS)।
4. **Real-Time OS (RTOS):** নির্দিষ্ট **Deadline**-এর মধ্যে কাজ সম্পন্ন করে (যেমন: রোবটিক্স, মেডিকেল যন্ত্র)।
5. **Distributed OS:** নেটওয়ার্কযুক্ত একাধিক কম্পিউটারকে একটি একক সিস্টেম হিসেবে পরিচালনা করে।

![চিত্র ১.১: অপারেটিং সিস্টেমের প্রকারভেদ, কার্নেল ও সিস্টেম কল](figures/fig-02-os-types-and-kernel.svg)

---

## ১.৩ সিস্টেম কল (System Call) ও কার্নেল কাঠামো
- **System Call:** ইউজার-মোড (User Mode) প্রোগ্রাম যখন কার্নেল-মোড (Kernel Mode) সেবা চায় (যেমন: ফাইল খোলা, নতুন প্রসেস তৈরি `fork()`), তখন **System Call** ব্যবহৃত হয়।
- **কার্নেল (Kernel) কাঠামো:** **Monolithic Kernel** (সব সার্ভিস একসাথে, দ্রুত — Linux), **Microkernel** (শুধু মৌলিক সার্ভিস কার্নেলে, নিরাপদ ও মডুলার), **Hybrid Kernel** (Windows NT)।

---

## অনুশীলনী (Questions)
1. অপারেটিং সিস্টেম কাকে বলে? এর ৫টি প্রধান কাজ লেখো।
2. Time-Sharing এবং Real-Time OS-এর মধ্যে পার্থক্য উদাহরণসহ লেখো।
3. System Call কী? Monolithic ও Microkernel-এর তুলনা করো।

---

# অধ্যায় ২: প্রসেস ম্যানেজমেন্ট ও CPU শিডিউলিং (Process & CPU Scheduling)

## ২.১ প্রসেস, প্রসেস স্টেটস ও PCB
একটি চলমান প্রোগ্রামকে **প্রসেস (Process)** বলে। প্রসেসের **৫টি অবস্থা (Process States)** রয়েছে:
`New` -> `Ready` -> `Running` -> `Waiting (Blocked)` -> `Terminated`।
- **PCB (Process Control Block):** অপারেটিং সিস্টেম প্রতিটি প্রসেসের তথ্য (Process ID, State, Program Counter, Registers, Memory Limits) যে ডেটা স্ট্রাকচারে রাখে, তাকে **PCB** বলে।
- **Context Switch:** CPU-কে এক প্রসেস থেকে সরিয়ে অন্য প্রসেসে দেওয়ার সময় বর্তমান প্রসেসের স্টেট PCB-তে সংরক্ষণ ও নতুন প্রসেসের স্টেট লোড করা।

![চিত্র ২.১: প্রসেস স্টেট ডায়াগ্রাম ও CPU শিডিউলিং অ্যালগরিদম](figures/fig-03-process-states-and-scheduling.svg)

---

## ২.২ CPU শিডিউলিং অ্যালগরিদমসমূহ (CPU Scheduling Algorithms)
1. **FCFS (First-Come, First-Served):** যে আগে আসে সে আগে CPU পায় (Non-preemptive; Convoy Effect হতে পারে)।
2. **SJF (Shortest Job First):** যে প্রসেসের Burst Time সবচেয়ে কম, সে আগে চলে (সর্বনিম্ন গড় Waiting Time দেয়)।
3. **Priority Scheduling:** উচ্চ অগ্রাধিকারসম্পন্ন প্রসেস আগে চলে (নিম্ন অগ্রাধিকারের ক্ষেত্রে **Starvation** হতে পারে, যার সমাধান **Aging**)।
4. **Round Robin (RR):** প্রতিটি প্রসেসকে নির্দিষ্ট **Time Quantum ($q$)** দেওয়া হয় (Time-Sharing সিস্টেমের জন্য সেরা)।

**গুরুত্বপূর্ণ সূত্র:**
- $\text{Turnaround Time (TAT)} = \text{Completion Time} - \text{Arrival Time}$
- $\text{Waiting Time (WT)} = \text{Turnaround Time} - \text{Burst Time}$

---

## অনুশীলনী (Questions)
1. প্রসেস কী? ৫-স্তরের Process State ডায়াগ্রাম এঁকে প্রতিটি ধাপ ব্যাখ্যা করো।
2. PCB (Process Control Block) এবং Context Switch বলতে কী বোঝো?
3. FCFS, SJF এবং Round Robin শিডিউলিংয়ের সুবিধা ও অসুবিধা লেখো।

---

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

![চিত্র ৩.১: ডেডলকের ৪টি শর্ত ও ব্যাংকার্স অ্যালগরিদম](figures/fig-04-deadlock-and-synchronization.svg)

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

---

# অধ্যায় ৪: মেমোরি ম্যানেজমেন্ট ও ভার্চুয়াল মেমোরি (Memory & Virtual Memory)

## ৪.১ মেমোরি বরাদ্দ, পেজিং ও সেগমেন্টেশন
- **Contiguous Allocation ও Fragmentation:** মেমোরির ভেতরে অব্যবহৃত ক্ষুদ্র ক্ষুদ্র ফাঁকা জায়গাকে **Internal** (নির্দিষ্ট ব্লকের ভেতরে) ও **External Fragmentation** (ব্লকের বাইরে) বলে।
- **Paging:** ফিজিক্যাল মেমোরিকে সমান আকারের **Frame** এবং লজিক্যাল মেমোরিকে সমান আকারের **Page**-এ ভাগ করা হয়। **Page Table** লজিক্যাল অ্যাড্রেসকে ফিজিক্যাল অ্যাড্রেসে রূপান্তর করে (External Fragmentation দূর করে)। **TLB (Translation Lookaside Buffer)** দ্রুত ক্যাশ হিসেবে কাজ করে।
- **Segmentation:** প্রোগ্রামকে যৌক্তিক অংশে (যেমন: Code, Data, Stack) ভাগ করা হয়।

![চিত্র ৪.১: পেজিং, পেজ টেবিল ও ভার্চুয়াল মেমোরি কৌশল](figures/fig-05-paging-and-virtual-memory.svg)

---

## ৪.২ ভার্চুয়াল মেমোরি ও পেজ রিপ্লেসমেন্ট (Virtual Memory & Page Replacement)
**Virtual Memory** এমন একটি কৌশল যার মাধ্যমে ফিজিক্যাল RAM-এর চেয়েও বড় আকারের প্রোগ্রাম রান করা যায় (ডিস্কের Swap স্পেস ব্যবহার করে **Demand Paging**-এর মাধ্যমে)। যখন কোনো প্রয়োজনীয় পেজ RAM-এ না থাকে, তখন **Page Fault** ঘটে।

**Page Replacement Algorithms:**
1. **FIFO (First-In, First-Out):** সবচেয়ে পুরোনো পেজটি সরানো হয় (Belady's Anomaly ঘটতে পারে)।
2. **Optimal:** ভবিষ্যতে যে পেজটি সবচেয়ে দেরিতে লাগবে তা সরানো হয় (তাত্ত্বিক সেরা)।
3. **LRU (Least Recently Used):** সবচেয়ে বেশি সময় ধরে অব্যবহৃত পেজটি সরানো হয় (বাস্তবে বহুল ব্যবহৃত)।

---

## অনুশীলনী (Questions)
1. Internal ও External Fragmentation-এর মধ্যে পার্থক্য লেখো।
2. Paging কীভাবে কাজ করে? Page Table ও TLB-এর ভূমিকা লেখো।
3. Virtual Memory ও Page Fault কী? FIFO ও LRU পেজ রিপ্লেসমেন্টের তুলনা করো।

---

# অধ্যায় ৫: ফাইল সিস্টেম ও ডিস্ক শিডিউলিং (File System & Disk Scheduling)

## ৫.১ ফাইল সিস্টেম ও অ্যাক্সেস মেথড (File System & Access Methods)
**ফাইল (File)** হলো সেকেন্ডারি স্টোরেজে সংরক্ষিত সম্পর্কিত তথ্যের সমষ্টি। প্রধান ফাইল সিস্টেম: `NTFS`, `FAT32`, `exFAT` (Windows), এবং `ext4`, `XFS` (Linux)।
- **অ্যাক্সেস মেথড:** **Sequential Access** (ক্রমানুসারে পড়া) ও **Direct / Random Access** (সরাসরি নির্দিষ্ট ব্লকে যাওয়া)।
- **ডিরেক্টরি স্ট্রাকচার:** Single-Level, Two-Level, Tree-Structured (আধুনিক OS) এবং Acyclic-Graph।
- **ফাইল অ্যালোকেশন মেথড:** Contiguous, Linked ও Indexed Allocation (`inode` — Linux)।

![চিত্র ৫.১: ফাইল সিস্টেম অ্যালোকেশন ও ডিস্ক শিডিউলিং অ্যালগরিদম](figures/fig-06-file-system-and-disk-scheduling.svg)

---

## ৫.২ ডিস্ক শিডিউলিং অ্যালগরিদম (Disk Scheduling Algorithms)
হার্ডডিস্কের Read/Write হেডকে সঠিক ট্র্যাকে নেওয়ার সময় (**Seek Time**) কমানোর জন্য ডিস্ক শিডিউলিং ব্যবহৃত হয়:
1. **FCFS:** যে রিকোয়েস্ট আগে আসে সেভাবেই হেড মুভ করে (সিম্পল, কিন্তু Seek Time বেশি)।
2. **SSTF (Shortest Seek Time First):** বর্তমান হেড পজিশনের সবচেয়ে কাছের রিকোয়েস্ট আগে সার্ভিস পায়।
3. **SCAN (Elevator Algorithm):** হেড এক প্রান্ত থেকে অন্য প্রান্তে যায় ও ফিরে আসে, পথে সব রিকোয়েস্ট নেয়।
4. **C-SCAN (Circular SCAN):** একদিকে যাওয়ার সময় সার্ভিস দেয় এবং দ্রুত শুরুতে ফিরে আসে।

---

## অনুশীলনী (Questions)
1. Contiguous, Linked এবং Indexed ফাইল অ্যালোকেশন পদ্ধতির তুলনা করো।
2. Seek Time ও Rotational Latency কী?
3. FCFS, SSTF এবং SCAN ডিস্ক শিডিউলিং অ্যালগরিদম সংক্ষেপে ব্যাখ্যা করো।

---

# অধ্যায় ৬: OS নিরাপত্তা, সুরক্ষা ও লিনাক্স শেল (Security & Linux Shell)

## ৬.১ সিস্টেম সুরক্ষা ও নিরাপত্তা (Protection & Security)
- **Protection (অভ্যন্তরীণ সুরক্ষা):** সিস্টেমের প্রসেস ও ইউজারদের মধ্যে রিসোর্স অ্যাক্সেস নিয়ন্ত্রণ (যেমন: **Access Control Matrix**, Access Control List - ACL)।
- **Security (বাহ্যিক নিরাপত্তা):** অননুমোদিত প্রবেশ, ভাইরাস, ওয়ার্ম ও ম্যালওয়্যার থেকে রক্ষা করা।
  - **Authentication:** Password, Biometric, 2FA/OTP।
  - **Encryption:** ডেটা ও ফাইল সিস্টেম এনক্রিপ্টেড রাখা।

## ৬.২ লিনাক্স (Linux) ও শেল কমান্ড (Shell Commands)
Linux হলো একটি ওপেন-সোর্স, মাল্টি-ইউজার, মাল্টিটাস্কিং অপারেটিং সিস্টেম।
- **গুরুত্বপূর্ণ Linux কমান্ড:**
  - `ls -la` (ফাইল তালিকা), `cd`, `pwd`, `mkdir`, `cp`, `mv`, `rm`
  - `chmod 755 file.sh` (ফাইল পারমিশন: Read=4, Write=2, Execute=1)
  - `ps aux`, `top`, `kill -9 PID` (প্রসেস ম্যানেজমেন্ট)
  - `grep`, `cat`, `df -h` (ডিস্ক স্পেস)

```bash
#!/bin/bash
# সহজ Bash Shell Script উদাহরণ
echo "Welcome to BTEB OS Lab (28555)"
read -p "Enter your name: " name
echo "Hello, $name! Current Directory: $(pwd)"
```

![চিত্র ৬.১: OS নিরাপত্তা মডেল ও লিনাক্স ফাইল পারমিশন/শেল কমান্ড](figures/fig-07-os-security-and-linux-shell.svg)

---

## অনুশীলনী (Questions)
1. Protection এবং Security-এর মধ্যে পার্থক্য লেখো।
2. Linux-এ `chmod 755` বলতে কী বোঝায়? Read, Write ও Execute বিটের মান লেখো।
3. `ps`, `kill`, `mkdir`, `grep` এবং `df` কমান্ডগুলোর কাজ লেখো।

---

# অধ্যায় ৭: ব্যবহারিক ল্যাব ও মডেল প্রশ্নাবলি (Practicals & Model Questions)

## ৭.১ নির্ধারিত ব্যবহারিক ল্যাবসমূহ (Practicals — ৫০ নম্বর)
1. **Lab 1:** Linux (Ubuntu) ও Windows OS ইনস্টলেশন (VirtualBox/VMware) এবং ডিস্ক পার্টিশন।
2. **Lab 2:** মৌলিক Linux টার্মিনাল কমান্ড (`ls`, `cd`, `mkdir`, `chmod`, `chown`, `ps`, `kill`) অনুশীলন।
3. **Lab 3:** Bash Shell Scripting (লুপ, কন্ডিশন, ফাইল চেক এবং প্রসেস মনিটরিং স্ক্রিপ্ট)।
4. **Lab 4:** C/Python/Java ব্যবহার করে **FCFS, SJF ও Round Robin** CPU শিডিউলিং সিমুলেশন।
5. **Lab 5:** **FIFO ও LRU Page Replacement** এবং **Banker's Algorithm** কোডের মাধ্যমে সিমুলেশন।

![চিত্র ৭.১: OS ল্যাব ও বোর্ড ফাইনাল পরীক্ষার প্রশ্নবিন্যাস](figures/fig-08-os-lab-and-exam-blueprint.svg)

---

## ৭.২ BTEB বোর্ড ফাইনাল পরীক্ষার মডেল প্রশ্ন (৬০ নম্বর)

### ক. অতি সংক্ষিপ্ত প্রশ্ন (১ × ১০ = ১০ নম্বর)
1. RTOS-এর পূর্ণরূপ কী? *(উত্তর: Real-Time Operating System)*
2. প্রসেসের তথ্য কোথায় সংরক্ষিত থাকে? *(উত্তর: PCB — Process Control Block)*
3. Semaphore-এর দুটি অপারেশনের নাম লেখো। *(উত্তর: `wait()` এবং `signal()`)*
4. পেজ রিপ্লেসমেন্টে Belady's Anomaly কোন অ্যালগরিদমে ঘটে? *(উত্তর: FIFO)*
5. Linux-এ `chmod 777` বলতে কী বোঝায়? *(উত্তর: Owner, Group ও Others সবার জন্য Read+Write+Execute অনুমতি)*

### খ. সংক্ষিপ্ত প্রশ্ন (২ × ১০ = ২০ নম্বর)
1. Monolithic Kernel এবং Microkernel-এর মধ্যে পার্থক্য লেখো।
2. Context Switch কীভাবে ঘটে তা সংক্ষেপে লেখো।
3. Deadlock-এর ৪টি শর্তের নাম লেখো।
4. Internal ও External Fragmentation উদাহরণসহ লেখো।
5. Sequential ও Direct ফাইল অ্যাক্সেসের মধ্যে পার্থক্য লেখো।

### গ. রচনামূলক প্রশ্ন (৬ × ৫ = ৩০ নম্বর)
1. প্রসেস স্টেট ডায়াগ্রাম এঁকে বর্ণনা করো এবং FCFS, SJF ও Round Robin শিডিউলিং অ্যালগরিদম তুলনা করো।
2. ডেডলক কী? Banker's Algorithm-এর মাধ্যমে কীভাবে Deadlock Avoidance করা হয় তা ব্যাখ্যা করো।
3. Virtual Memory ও Paging কীভাবে কাজ করে তা চিত্রসহ আলোচনা করো।
4. Disk Scheduling-এর FCFS, SSTF ও SCAN অ্যালগরিদম উদাহরণসহ ব্যাখ্যা করো।
5. Linux OS-এর বৈশিষ্ট্য এবং ৫টি গুরুত্বপূর্ণ Shell কমান্ড উদাহরণসহ লেখো।
