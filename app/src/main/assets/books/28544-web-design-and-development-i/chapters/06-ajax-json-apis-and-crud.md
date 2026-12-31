# অধ্যায় ৬: ডেটা ম্যানিপুলেশন, AJAX, JSON ও API
## (AJAX, JSON, REST APIs and CRUD Operations)

### ৬.১ AJAX ও JSON পরিচিতি
* **AJAX (Asynchronous JavaScript and XML):** সম্পূর্ণ ওয়েব পেজ রিফ্রেশ (Reload) না করেই ব্যাকগ্রাউন্ডে সার্ভার থেকে ডেটা আনা-নেওয়া করার প্রযুক্তি (আধুনিক `fetch()` API বা jQuery `$.ajax()`)।
* **JSON (JavaScript Object Notation):** API-এর মাধ্যমে ডেটা আদান-প্রদানের সবচেয়ে হালকা ও জনপ্রিয় টেক্সট ফরম্যাট (`key: value` জোড়া)।
  ```json
  { "id": 28544, "subject": "Web Design-I", "credit": 3 }
  ```

![AJAX JSON API CRUD Flow](../figures/fig-07-ajax-json-api-crud-flow.svg)

---

### ৬.২ REST API ও CRUD অপারেশন
ওয়েব অ্যাপ্লিকেশনের সাথে ডেটাবেজের (MySQL/SQLite) যোগাযোগের ৪টি মূল অপারেশন ও HTTP মেথড:

| CRUD অপারেশন | HTTP মেথড | SQL কমান্ড | কাজ |
| :--- | :---: | :---: | :--- |
| **Create** | `POST` | `INSERT` | নতুন রেকর্ড তৈরি করা |
| **Read** | `GET` | `SELECT` | ডেটা খুঁজে এনে দেখানো |
| **Update** | `PUT` / `PATCH` | `UPDATE` | বিদ্যমান ডেটা পরিবর্তন করা |
| **Delete** | `DELETE` | `DELETE` | অপ্রয়োজনীয় ডেটা মুছে ফেলা |

```javascript
// Modern Fetch API দিয়ে JSON ডেটা আনা
fetch("api/books.php")
  .then(res => res.json())
  .then(data => console.log(data));
```

---

### অনুশীলনী প্রশ্ন (Practice Questions)
1. AJAX কী? পেজ রিলোড ছাড়া কীভাবে সার্ভার থেকে ডেটা আনা হয়?
2. JSON-এর পূর্ণরূপ ও একটি নমুনা JSON অবজেক্ট লেখো।
3. CRUD-এর সাথে HTTP মেথড (`GET`, `POST`, `PUT`, `DELETE`)-এর সম্পর্ক লেখো।
