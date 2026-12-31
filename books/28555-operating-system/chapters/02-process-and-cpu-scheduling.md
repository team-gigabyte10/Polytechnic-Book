# অধ্যায় ২: প্রসেস ম্যানেজমেন্ট ও CPU শিডিউলিং (Process & CPU Scheduling)

## ২.১ প্রসেস, প্রসেস স্টেটস ও PCB
একটি চলমান প্রোগ্রামকে **প্রসেস (Process)** বলে। প্রসেসের **৫টি অবস্থা (Process States)** রয়েছে:
`New` -> `Ready` -> `Running` -> `Waiting (Blocked)` -> `Terminated`।
- **PCB (Process Control Block):** অপারেটিং সিস্টেম প্রতিটি প্রসেসের তথ্য (Process ID, State, Program Counter, Registers, Memory Limits) যে ডেটা স্ট্রাকচারে রাখে, তাকে **PCB** বলে।
- **Context Switch:** CPU-কে এক প্রসেস থেকে সরিয়ে অন্য প্রসেসে দেওয়ার সময় বর্তমান প্রসেসের স্টেট PCB-তে সংরক্ষণ ও নতুন প্রসেসের স্টেট লোড করা।

![চিত্র ২.১: প্রসেস স্টেট ডায়াগ্রাম ও CPU শিডিউলিং অ্যালগরিদম](../figures/fig-03-process-states-and-scheduling.svg)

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
