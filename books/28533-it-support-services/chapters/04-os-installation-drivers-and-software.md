# অধ্যায় ৪: অপারেটিং সিস্টেম ইনস্টলেশন ও ড্রাইভার
## (OS Installation, Drivers and Software Management)

### ৪.১ BIOS বনাম UEFI এবং MBR বনাম GPT
* **BIOS (Basic Input/Output System):** পুরনো ১৬-বিট ফার্মওয়্যার, যা কেবল `MBR` (Master Boot Record — সর্বোচ্চ $2\text{ TB}$ ডিস্ক ও ৪টি প্রাইমারি পার্টিশন) সমর্থন করে।
* **UEFI (Unified Extensible Firmware Interface):** আধুনিক ৩২/৬৪-বিট গ্রাফিক্যাল ফার্মওয়্যার, যা দ্রুত বুট, Secure Boot এবং **`GPT` (GUID Partition Table)** সমর্থন করে ($2\text{ TB}$-এর বেশি ডিস্ক ও ১২৮টি পার্টিশন)।

![OS Boot and Partition Architecture](../figures/fig-04-os-boot-and-partition-architecture.svg)

---

### ৪.২ অপারেটিং সিস্টেম ইনস্টলেশন (Windows / Linux)
1. **বুটেবল USB তৈরি:** Rufus বা Ventoy ব্যবহার করে ISO ফাইল থেকে বুটেবল পেনড্রাইভ তৈরি।
2. **বুট মেনু (`F12`/`F10`/`Del`):** বুট অর্ডারে USB ড্রাইভ প্রথমে সেট করা।
3. **পার্টিশনিং ও ফরম্যাটিং:** Windows-এর জন্য **NTFS** এবং Linux (Ubuntu)-এর জন্য **ext4** ফাইল সিস্টেম ব্যবহার।
4. **ডিভাইস ড্রাইভার (Device Drivers):** OS-এর সাথে হার্ডওয়্যারের (Chipset, Graphics, Audio, Wi-Fi/LAN) যোগাযোগ স্থাপনের সফটওয়্যার। **Device Manager** থেকে ড্রাইভার স্ট্যাটাস দেখা ও আপডেট করা যায়।

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. BIOS ও UEFI-এর মধ্যে ৩টি পার্থক্য লেখো।
2. MBR ও GPT পার্টিশন স্টাইলের মধ্যে মূল পার্থক্য কী?
3. ডিভাইস ড্রাইভার কী এবং কেন এটি ইনস্টল করা প্রয়োজন?
