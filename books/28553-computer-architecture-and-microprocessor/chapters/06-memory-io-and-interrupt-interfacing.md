# অধ্যায় ৬: মেমোরি, I/O ইন্টারফেসিং ও ইন্টারাপ্ট (Interfacing & Interrupts)

## ৬.১ মেমোরি ইন্টারফেসিং (Memory Interfacing with 8086)
8086 মাইক্রোপ্রসেসর $1\text{ MB}$ মেমোরিকে দুটি ৫১২ KB-এর **Even Bank** ($A_0 = 0$, $D_0$–$D_7$) এবং **Odd Bank** ($\overline{BHE} = 0$, $D_8$–$D_{15}$)-এ ভাগ করে, যাতে এক সাইকেলে ১৬-বিট ওয়ার্ড বা ৮-বিট বাইট রিড/রাইট করা যায়।
- **RAM ও ROM ইন্টারফেসিং:** `74LS138` (3-to-8 Decoder) দিয়ে চিপ সিলেক্ট ($\overline{CS}$) তৈরি করে `EPROM` (যেমন: 2764) এবং `SRAM` (যেমন: 6264) সংযুক্ত করা হয়।

## ৬.২ I/O ইন্টারফেসিং ও ৮২৫৫ PPI (Programmable Peripheral Interface)
8086-এ বাহ্যিক ডিভাইস (কীবোর্ড, ডিসপ্লে, মোটর) যুক্ত করতে **8255 PPI** চিপ ব্যবহৃত হয়, যাতে ৩টি ৮-বিট পোর্ট (`Port A`, `Port B`, `Port C`) এবং একটি Control Register থাকে।
- **I/O ডেটা ট্রান্সফার কৌশল:** Programmed I/O (Polling), Interrupt-Driven I/O এবং DMA (8237/8257)।

![চিত্র ৬.১: ৮০৮৬ মেমোরি ব্যাংক, ৮২৫৫ PPI এবং ইন্টারাপ্ট ভেক্টর টেবিল](../figures/fig-07-8086-interfacing-and-interrupts.svg)

---

## ৬.৩ ৮০৮৬ ইন্টারাপ্ট (Interrupts in 8086)
চলমান প্রোগ্রাম সাময়িকভাবে স্থগিত করে জরুরি **ISR (Interrupt Service Routine)** নির্বাহ করার প্রক্রিয়াকে **Interrupt** বলে।
8086-এ মোট **২৫৬টি ভেক্টর ইন্টারাপ্ট** (`INT 00H`–`INT FFH`) রয়েছে (IVT মেমোরির `00000H`–`003FFH`-এ থাকে):
1. **Hardware Interrupts:** `NMI` (Non-Maskable, `INT 2`) এবং `INTR` (Maskable, `IF` ফ্ল্যাগ দ্বারা নিয়ন্ত্রিত; `8259 PIC` দিয়ে ৮–৬৪টি ডিভাইস যুক্ত হয়)।
2. **Software Interrupts:** `INT n` নির্দেশ (যেমন: DOS `INT 21H`, BIOS `INT 10H`)।
3. **Internal Interrupts (Exceptions):** Divide by Zero (`INT 0`), Single Step (`INT 1`), Overflow (`INT 4`)।

---

## অনুশীলনী (Questions)
1. 8086-এ Even Bank ও Odd Bank মেমোরি সংগঠনে $A_0$ এবং $\overline{BHE}$-এর ভূমিকা কী?
2. 8255 PPI-এর পোর্টগুলো ও তাদের মোড সংক্ষেপে বর্ণনা করো।
3. 8086-এর Hardware ও Software ইন্টারাপ্টের মধ্যে পার্থক্য লেখো। `NMI` এবং `INTR` কী?
