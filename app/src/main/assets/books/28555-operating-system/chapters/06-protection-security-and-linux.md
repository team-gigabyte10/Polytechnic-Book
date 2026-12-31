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

![চিত্র ৬.১: OS নিরাপত্তা মডেল ও লিনাক্স ফাইল পারমিশন/শেল কমান্ড](../figures/fig-07-os-security-and-linux-shell.svg)

---

## অনুশীলনী (Questions)
1. Protection এবং Security-এর মধ্যে পার্থক্য লেখো।
2. Linux-এ `chmod 755` বলতে কী বোঝায়? Read, Write ও Execute বিটের মান লেখো।
3. `ps`, `kill`, `mkdir`, `grep` এবং `df` কমান্ডগুলোর কাজ লেখো।
