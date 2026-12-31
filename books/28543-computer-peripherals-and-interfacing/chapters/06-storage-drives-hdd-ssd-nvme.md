# অধ্যায় ৬: স্টোরেজ পেরিফেরালস ও ড্রাইভ ইন্টারফেসিং
## (Storage Peripherals: HDD, SSD, SATA and NVMe)

### ৬.১ হার্ড ডিস্ক ড্রাইভ (HDD) ও অপটিক্যাল ড্রাইভ
* **HDD (Hard Disk Drive):** ম্যাগনেটিক প্ল্যাটার (Platter), স্পিন্ডল মোটর (5400/7200 RPM) এবং রিড/রাইট হেড (Actuator Arm) দ্বারা গঠিত। ডেটা **Track**, **Sector** ($512\text{ B}$ / $4\text{ KB}$) ও **Cylinder** আকারে সংরক্ষিত থাকে।
* **অপটিক্যাল ড্রাইভ (CD/DVD/Blu-ray):** লেজার রশ্মির প্রতিফলন (Pits & Lands) ব্যবহার করে ডেটা পড়ে।

---

### ৬.২ সলিড স্টেট ড্রাইভ (SSD) ও ড্রাইভ ইন্টারফেস (SATA vs NVMe)
* **SSD:** কোনো ঘূর্ণায়মান যন্ত্রাংশ ছাড়াই **NAND Flash** মেমোরি চিপে ডেটা সংরক্ষণ করে; ফলে শক-প্রতিরোধী ও অতি দ্রুতগতির।
* **ইন্টারফেস স্ট্যান্ডার্ডসমূহ:**
  1. **SATA III:** সিরিয়াল ATA ইন্টারফেস, সর্বোচ্চ গতি **$600\text{ MB/s}$** ($6\text{ Gbps}$)।
  2. **NVMe (Non-Volatile Memory Express):** সরাসরি **PCIe Bus** (M.2 স্লট) ব্যবহার করে; গতি **$3,500\text{ MB/s}$** (PCIe 3.0) থেকে **$7,000+\text{ MB/s}$** (PCIe 4.0) বা **$14,000\text{ MB/s}$** (PCIe 5.0)।

![HDD SSD SATA and NVMe Interfaces](../figures/fig-07-hdd-ssd-sata-nvme-interfaces.svg)

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. HDD ও SSD-এর মধ্যে ৪টি পার্থক্য লেখো।
2. SATA III এবং NVMe (PCIe) ইন্টারফেসের গতির পার্থক্য কেন এত বেশি?
3. হার্ড ডিস্কের Track, Sector ও Cylinder বলতে কী বোঝায়?
