# অধ্যায় ৫: OSI ও TCP/IP মডেল এবং সুইচিং কৌশল (OSI, TCP/IP & Switching)

## ৫.১ ৭-স্তরের OSI রেফারেন্স মডেল (OSI 7-Layer Model)
ISO কর্তৃক প্রণীত **OSI (Open Systems Interconnection)** মডেলে ৭টি লেয়ার রয়েছে:

| লেয়ার নং | লেয়ারের নাম | ডেটা ইউনিট (PDU) | প্রধান কাজ ও প্রোটোকল/ডিভাইস |
| :---: | :--- | :--- | :--- |
| **৭** | Application Layer | Data | ইউজার ইন্টারফেস (HTTP, FTP, SMTP, DNS) |
| **৬** | Presentation Layer | Data | এনক্রিপশন, কম্প্রেশন, ফরম্যাটিং (SSL/TLS) |
| **৫** | Session Layer | Data | সেশন তৈরি, নিয়ন্ত্রণ ও সমাপ্তি |
| **৪** | Transport Layer | Segment | এন্ড-টু-এন্ড ডেলিভারি, ফ্লো কন্ট্রোল (TCP, UDP) |
| **৩** | Network Layer | Packet | লজিক্যাল অ্যাড্রেসিং ও রাউটিং (IP, Router) |
| **২** | Data Link Layer | Frame | ফিজিক্যাল অ্যাড্রেসিং (MAC), ফ্রেমিং, ইরর চেক (Switch) |
| **১** | Physical Layer | Bit | কেবল/সিগন্যালের মাধ্যমে বিট ট্রান্সমিশন (Hub, Repeater) |

## ৫.২ TCP/IP মডেল (৪ স্তর)
বাস্তব ইন্টারনেট **TCP/IP মডেলে** চলে, যার ৪টি স্তর: `Application`, `Transport`, `Internet` (Network), এবং `Network Access` (Link)।

![চিত্র ৫.১: OSI ও TCP/IP লেয়ার তুলনা এবং সুইচিং কৌশল](../figures/fig-06-osi-tcpip-and-switching.svg)

---

## ৫.৩ সুইচিং কৌশল (Switching Techniques)
1. **Circuit Switching:** ডেটা পাঠানোর আগে প্রেরক ও প্রাপকের মধ্যে ডেডিকেটেড ফিজিক্যাল পাথ তৈরি হয় (যেমন: প্রচলিত PSTN টেলিফোন)।
2. **Message Switching:** পুরো মেসেজকে একসাথে Store-and-Forward পদ্ধতিতে পাঠানো হয়।
3. **Packet Switching:** ডেটাকে ছোট ছোট **Packet**-এ ভাগ করে নেটওয়ার্কে পাঠানো হয় (আধুনিক ইন্টারনেটের ভিত্তি)।

---

## অনুশীলনী (Questions)
1. OSI মডেলের ৭টি লেয়ারের নাম ও প্রতিটি লেয়ারের PDU লেখো।
2. OSI ও TCP/IP মডেলের মধ্যে তুলনা করো।
3. Circuit Switching এবং Packet Switching-এর মধ্যে পার্থক্য কী?
