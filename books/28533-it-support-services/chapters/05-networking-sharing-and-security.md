# অধ্যায় ৫: নেটওয়ার্কিং, রিসোর্স শেয়ারিং ও নিরাপত্তা
## (Networking, Resource Sharing and System Security)

### ৫.১ LAN ক্যাবলিং ও ওয়ার্কগ্রুপ নেটওয়ার্কিং
* **ক্যাবল ও কানেক্টর:** Cat5e / Cat6 UTP ক্যাবল এবং **RJ-45** কানেক্টর (T568B কালার কোড অনুসারে ক্রিম্পিং)।
* **IP অ্যাড্রেস ও পিং টেস্ট:** প্রতিটি ডিভাইসে স্ট্যাটিক বা DHCP IP (`192.168.1.x`) থাকে। কমান্ড প্রম্পটে `ipconfig` দিয়ে IP দেখা এবং `ping 192.168.1.1` দিয়ে সংযোগ যাচাই করা হয়।

![SOHO Network and Resource Sharing](../figures/fig-05-soho-network-and-sharing.svg)

---

### ৫.২ ফাইল ও প্রিন্টার শেয়ারিং
একই LAN বা ওয়ার্কগ্রুপে থাকা একাধিক কম্পিউটারের মধ্যে ফোল্ডার ও প্রিন্টার শেয়ার করা যায়:
* **ফোল্ডার শেয়ারিং:** Folder Properties $\rightarrow$ Sharing $\rightarrow$ Advanced Sharing $\rightarrow$ Permissions (Read / Full Control)।
* **প্রিন্টার শেয়ারিং:** Control Panel $\rightarrow$ Devices and Printers $\rightarrow$ Printer Properties $\rightarrow$ Sharing $\rightarrow$ "Share this printer"।

---

### ৫.৩ সিস্টেম সিকিউরিটি (Antivirus & Firewall)
1. **অ্যান্টিভাইরাস / অ্যান্টি-ম্যালওয়্যার:** ভাইরাস, ট্রোজান ও র‍্যানসমওয়্যার থেকে সিস্টেমকে রক্ষা করে (যেমন: Windows Defender)।
2. **ফায়ারওয়াল (Firewall):** নেটওয়ার্ক ট্রাফিক মনিটর করে অননুমোদিত অ্যাক্সেস ব্লক করে।
3. **নিয়মিত OS আপডেট:** সিকিউরিটি প্যাচ ইনস্টল করে সিস্টেমের দুর্বলতা দূর করে।

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. `ipconfig` এবং `ping` কমান্ডের কাজ লেখো।
2. ওয়ার্কগ্রুপ নেটওয়ার্কে কীভাবে একটি প্রিন্টার শেয়ার করা যায়?
3. ফায়ারওয়াল ও অ্যান্টিভাইরাসের মধ্যে মূল পার্থক্য কী?
