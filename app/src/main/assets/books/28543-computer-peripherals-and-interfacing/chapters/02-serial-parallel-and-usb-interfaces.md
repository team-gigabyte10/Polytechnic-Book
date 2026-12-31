# অধ্যায় ২: সিরিয়াল, প্যারালাল ও USB ইন্টারফেস
## (Serial, Parallel and USB Interfaces)

### ২.১ সিরিয়াল বনাম প্যারালাল যোগাযোগ (Serial vs Parallel)
* **প্যারালাল ইন্টারফেস:** একাধিক ডেটা লাইনে (যেমন ৮-বিট) একই সাথে ডেটা যায়। স্বল্প দূরত্বে দ্রুত, তবে বেশি দূরত্বে **Crosstalk ও Skew** হয় (যেমন: পুরনো Centronics/IEEE 1284 প্রিন্টার পোর্ট)।
* **সিরিয়াল ইন্টারফেস:** একটি মাত্র ডেটা লাইনে এক বিট করে পরপর ডেটা যায়। কম তার লাগে, দীর্ঘ দূরত্বে নির্ভরযোগ্য এবং আধুনিক উচ্চগতির ডিভাইসে (USB, SATA, PCIe) ব্যবহৃত হয়।

---

### ২.২ RS-232 ও UART প্রোটোকল
* **UART (Universal Asynchronous Receiver-Transmitter):** প্যারালাল ডেটাকে সিরিয়াল বিটে রূপান্তর করে Start Bit ও Stop Bit যুক্ত করে পাঠায়। ডেটা পাঠানোর গতি **Baud Rate (bps)**-এ মাপা হয়।
* **RS-232 স্ট্যান্ডার্ড:** ৯-পিন (DB-9) সিরিয়াল পোর্ট; লজিক `1` = $-3\text{ V}$ থেকে $-15\text{ V}$, লজিক `0` = $+3\text{ V}$ থেকে $+15\text{ V}$।

![Serial vs Parallel and USB Architecture](../figures/fig-03-serial-vs-parallel-and-usb.svg)

---

### ২.৩ ইউএসবি (USB — Universal Serial Bus)
আধুনিক পেরিফেরাল সংযোগের সার্বজনীন স্ট্যান্ডার্ড, যা **Plug-and-Play** ও **Hot-Swapping** সমর্থন করে:
* **USB 2.0:** $480\text{ Mbps}$ (৪টি পিন: VBUS $+5\text{V}$, D-, D+, GND)।
* **USB 3.2 Gen 1/2:** $5\text{ Gbps}$ – $10\text{ Gbps}$ (নীল পোর্ট / SuperSpeed)।
* **USB Type-C (USB4):** রিভার্সিবল কানেক্টর, $40\text{ Gbps}$ পর্যন্ত গতি এবং USB Power Delivery (PD)-এর মাধ্যমে $100\text{ W}$–$240\text{ W}$ পাওয়ার সরবরাহ করে।

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. সিরিয়াল ও প্যারালাল ডেটা ট্রান্সমিশনের মধ্যে ৪টি পার্থক্য লেখো।
2. UART ও Baud Rate বলতে কী বোঝায়?
3. USB Type-C কানেক্টরের ৩টি প্রধান সুবিধা লেখো।
