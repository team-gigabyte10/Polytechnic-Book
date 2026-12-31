# অধ্যায় ৬: JDBC ও ডেটাবেস অ্যাপ্লিকেশন ডেভেলপমেন্ট (JDBC & Database Apps)

## ৬.১ JDBC কী ও এর আর্কিটেকচার
**JDBC (Java Database Connectivity)** হলো জাভার একটি স্ট্যান্ডার্ড API (`java.sql`), যা জাভা অ্যাপ্লিকেশনকে MySQL, PostgreSQL, Oracle বা SQLite ডেটাবেসের সাথে সংযুক্ত করে SQL কুয়েরি চালানোর সুবিধা দেয়।

**JDBC-এর প্রধান ইন্টারফেস ও ক্লাস:**
1. `DriverManager` — ডেটাবেস ড্রাইভার লোড ও কানেকশন তৈরি করে।
2. `Connection` — ডেটাবেসের সাথে সেশন স্থাপন করে।
3. `Statement` / `PreparedStatement` — SQL কুয়েরি (`SELECT`, `INSERT`, `UPDATE`, `DELETE`) চালায়। (`PreparedStatement` SQL Injection প্রতিরোধ করে)।
4. `ResultSet` — `SELECT` কুয়েরি থেকে প্রাপ্ত টেবিলের ডেটা ধারণ করে।

![চিত্র ৬.১: JDBC আর্কিটেকচার ও ডেটাবেস সংযোগের ৫টি ধাপ](../figures/fig-07-jdbc-architecture-flow.svg)

---

## ৬.২ JDBC কানেকশনের ৫টি ধাপ (5 Steps of JDBC)
1. ড্রাইভার রেজিস্টার করা (`Class.forName("com.mysql.cj.jdbc.Driver")`)
2. কানেকশন তৈরি (`DriverManager.getConnection(url, user, pass)`)
3. স্টেটমেন্ট তৈরি (`conn.prepareStatement(sql)`)
4. কুয়েরি এক্সিকিউট (`executeQuery()` / `executeUpdate()`)
5. কানেকশন বন্ধ (`conn.close()`)

```java
String url = "jdbc:mysql://localhost:3306/polytechnic_db";
try (Connection conn = DriverManager.getConnection(url, "root", "");
     PreparedStatement ps = conn.prepareStatement("INSERT INTO students(name, roll) VALUES(?, ?)")) {
    ps.setString(1, "Nayem");
    ps.setInt(2, 101);
    ps.executeUpdate();
}
```

---

## অনুশীলনী (Questions)
1. JDBC কী? এর মাধ্যমে ডেটাবেসে সংযোগ স্থাপনের ৫টি ধাপ লেখো।
2. `Statement` এবং `PreparedStatement`-এর মধ্যে পার্থক্য কী? কোনটি বেশি নিরাপদ এবং কেন?
3. `ResultSet`-এর কাজ কী? `executeQuery()` ও `executeUpdate()`-এর পার্থক্য লেখো।
