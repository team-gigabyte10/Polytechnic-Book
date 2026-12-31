# অধ্যায় ৭: ব্যবহারিক ল্যাব ও মডেল প্রশ্নাবলি (Practicals & Model Questions)

## ৭.১ নির্ধারিত ব্যবহারিক ল্যাবসমূহ (Practicals — ৫০ নম্বর)
1. **Lab 1:** Linux (Ubuntu) ও Windows OS ইনস্টলেশন (VirtualBox/VMware) এবং ডিস্ক পার্টিশন।
2. **Lab 2:** মৌলিক Linux টার্মিনাল কমান্ড (`ls`, `cd`, `mkdir`, `chmod`, `chown`, `ps`, `kill`) অনুশীলন।
3. **Lab 3:** Bash Shell Scripting (লুপ, কন্ডিশন, ফাইল চেক এবং প্রসেস মনিটরিং স্ক্রিপ্ট)।
4. **Lab 4:** C/Python/Java ব্যবহার করে **FCFS, SJF ও Round Robin** CPU শিডিউলিং সিমুলেশন।
5. **Lab 5:** **FIFO ও LRU Page Replacement** এবং **Banker's Algorithm** কোডের মাধ্যমে সিমুলেশন।

![চিত্র ৭.১: OS ল্যাব ও বোর্ড ফাইনাল পরীক্ষার প্রশ্নবিন্যাস](../figures/fig-08-os-lab-and-exam-blueprint.svg)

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
