# অধ্যায় ৫: সুইং (Swing) GUI ও ইভেন্ট হ্যান্ডলিং (Swing GUI & Event Handling)

## ৫.১ AWT বনাম Swing (Desktop GUI)
- **AWT (Abstract Window Toolkit):** হেভিওয়েট (Heavyweight) ও অপারেটিং সিস্টেম-নির্ভর।
- **Swing (`javax.swing`):** লাইটওয়েট (Lightweight), প্ল্যাটফর্ম-স্বাধীন এবং MVC (Model-View-Controller) আর্কিটেকচার সমর্থিত। Swing কম্পোনেন্টগুলোর নামের শুরুতে `J` থাকে।

**প্রধান Swing কম্পোনেন্টসমূহ:**
- **কন্টেইনার:** `JFrame` (মূল উইন্ডো), `JPanel`, `JDialog`।
- **কন্ট্রোলস:** `JLabel`, `JTextField`, `JPasswordField`, `JButton`, `JCheckBox`, `JRadioButton`, `JComboBox`, `JTable`।

![চিত্র ৫.১: সুইং GUI কম্পোনেন্ট ও ডেলিগেশন ইভেন্ট মডেল](../figures/fig-06-swing-gui-event-model.svg)

---

## ৫.২ লেআউট ম্যানেজার ও ডেলিগেশন ইভেন্ট মডেল
- **Layout Managers:** `FlowLayout`, `BorderLayout` (North, South, East, West, Center), `GridLayout`।
- **Event Handling:** ইউজার যখন বাটনে ক্লিক করে (**Event Source**), তখন একটি **Event Object** (`ActionEvent`) তৈরি হয় এবং তা নিবন্ধিত **Event Listener** (`ActionListener`)-এর `actionPerformed()` মেথডে পাঠানো হয়।

```java
JFrame frame = new JFrame("Login App");
JButton btn = new JButton("Submit");
btn.addActionListener(e -> System.out.println("Button Clicked!"));
frame.add(btn);
frame.setSize(300, 200);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setVisible(true);
```

---

## অনুশীলনী (Questions)
1. AWT এবং Swing-এর মধ্যে ৪টি পার্থক্য লেখো।
2. `BorderLayout` এবং `GridLayout`-এর কাজ ব্যাখ্যা করো।
3. `ActionListener` ব্যবহার করে একটি বাটন ক্লিক ইভেন্ট হ্যান্ডলিং প্রোগ্রাম লেখো।
