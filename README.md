# Polytechnic-Book — Digital Book Store & Reader Plan

An Android mobile digital bookstore and offline reader for Polytechnic departmental books (BTEB curriculum across departments and semesters). Books are authored or generated in **Markdown (`.md`)** with embedded images, diagrams, math formulas, and code blocks. Students can browse by department and semester and buy individual books or **semester-wise bundles** using **bKash, Nagad, or Rocket**.

---


 
## 1. Tech Stack

| Layer | Technology | Purpose |
| :--- | :--- | :--- |
| **Android App** | **Kotlin + Jetpack Compose (Material 3)** | Native Android UI, fast offline reading, smooth performance on budget Android devices |
| **App Architecture** | **MVVM + Clean Architecture + Hilt + Navigation Compose** | Maintainable, testable separation of UI, domain, and data layers |
| **Local Storage** | **Room + Android Keystore / Tink (AES-256)** | Offline reading metadata (progress, bookmarks, notes) and encrypted book packages in app-private storage |
| **Background Downloads** | **WorkManager** | Reliable book package downloads and chapter/version updates |
| **Auth & User Profiles** | **Firebase Auth (Email & Password) + Cloud Firestore** | Email/password login with student profile (`department`, `semester`, `activeDevices`) stored in Firestore (`users/{uid}`) |
| **Database** | **Cloud Firestore** | Catalog (departments, semesters, books, bundles), orders, entitlements, and synced reading state |
| **File Storage** | **Firebase Storage** | Book covers, free sample chapters, and protected compiled Markdown book packages |
| **Backend Logic** | **Cloud Functions for Firebase (TypeScript)** | Server-side order pricing, bKash/Nagad/Rocket gateway checkout, webhook/IPN verification, and entitlement granting |
| **Book Build Pipeline** | **Node.js / TypeScript CLI (`book-builder/`)** | Validates `.md` books, pre-renders Mermaid/LaTeX to crisp SVGs, optimizes images, and packages offline bundles |
| **Payments (BD MFS)** | **SSLCommerz / aamarpay / ShurjoPay** *(or direct bKash/Nagad/Rocket APIs)* | Unified Bangladeshi checkout supporting bKash, Nagad, and Rocket |

---

## 2. System Architecture

```mermaid
flowchart TD
    Author["Markdown Books (.md + images + diagrams)"] --> CLI["Book Build CLI (Node/TS)"]
    CLI -->|"Validate, pre-render SVG diagrams/math, zip bundle"| Storage["Firebase Storage"]
    CLI -->|"Update book metadata & TOC"| Firestore[("Cloud Firestore")]
    App["Android App (Jetpack Compose)"] -->|"Email/Password Login"| Auth["Firebase Auth"]
    App -->|"Browse catalog & real-time entitlements"| Firestore
    App -->|"Download encrypted books"| Storage
    App -->|"Encrypted local cache + Room DB"| Local["Device App-Private Storage"]
    App -->|"Create Order & Start Checkout"| Functions["Cloud Functions for Firebase"]
    Functions -->|"Init Checkout Session"| PG["Payment Gateway (bKash / Nagad / Rocket)"]
    App -->|"Checkout WebView / Custom Tab"| PG
    PG -->|"Server-to-Server IPN / Webhook"| Functions
    Functions -->|"Verify payment & grant entitlements"| Firestore
```

---

## 3. Authentication (Email Login with Firestore)

- **No OTP and no Google Sign-In** — simple **Email & Password** registration and login.
- **How Auth & Firestore work together**:
  - **Firebase Authentication (Email/Password)** handles secure password hashing, login sessions, and password reset emails (`sendPasswordResetEmail`).
  - On registration, the app creates the corresponding **`users/{uid}`** document in **Cloud Firestore** containing `email`, `name`, `departmentId`, `semesterNumber`, and `activeDevices`.
  - Using Firebase Auth alongside Firestore lets **Firestore Security Rules** verify `request.auth.uid` securely so students can only download books they have legitimately purchased.

---

## 4. Markdown Book Format & Build Pipeline

Authoring books in Markdown while compiling them into offline packages keeps the Jetpack Compose reader fast and 100% functional without internet.

### Source Folder Layout (per Book)
```text
books/
  cst-66641-java-programming/
    manifest.yaml          # subjectCode, titleEn, titleBn, departmentId, semester, probidhan, version, toc
    cover.webp
    chapters/
      01-introduction.md
      02-oop-concepts.md
      ...
    assets/
      images/              # Optimized WebP / PNG photos, circuit figures, mechanical drawings
      diagrams/            # .mmd (Mermaid) or .svg diagrams
```

### Build & Packaging Pipeline (`book-builder/`)
1. **Validate**: Verify `manifest.yaml`, chapter ordering, and all image/diagram links.
2. **Pre-render Diagrams & Formulas**: Convert Mermaid diagrams and LaTeX math (`$...$`, `$$...$$`) into lightweight **SVG** assets at build time so the Android app renders them natively with **Coil SVG** with zero lag and full offline support.
3. **Typography & Academic Elements**:
   - Bundle **Bangla + English** fonts (`Hind Siliguri` / `Noto Sans Bengali`, `Inter`, `JetBrains Mono`) inside `app/src/main/res/font/`.
   - Support syntax-highlighted code blocks (CST subjects), scrollable tables (truth tables, pinouts), and callout boxes (Notes, Formulas, Important Questions).
4. **Package & Publish**:
   - Generate a versioned `.zip` bundle (`manifest.json` + chapters + assets) and SHA-256 checksum.
   - Extract Chapter 1 as a public sample preview.
   - Upload the full bundle to protected Firebase Storage (`/books/{bookId}/v{version}/bundle.zip`) and update the book metadata document in Firestore.

---

## 5. Cloud Firestore Data Model

```mermaid
erDiagram
    USERS ||--o{ ENTITLEMENTS : owns
    USERS ||--o{ READING_STATE : tracks
    USERS ||--o{ ORDERS : places
    DEPARTMENTS ||--o{ BOOKS : contains
    DEPARTMENTS ||--o{ BUNDLES : groups
    BUNDLES ||--o{ BOOKS : includes
    ORDERS ||--o{ ENTITLEMENTS : unlocks
```

### Collections & Key Fields

- **`users/{uid}`**
  - `email`, `name`, `departmentId`, `semesterNumber` (1–8), `instituteName`, `role` (`student` | `admin`), `activeDevices` (map of device IDs, max 2), `createdAt`
- **`users/{uid}/entitlements/{bookId}`** *(read-only by owner; written only by Cloud Functions)*
  - `bookId`, `bundleId` (nullable), `orderId`, `grantedAt`
- **`users/{uid}/readingState/{bookId}`**
  - `lastChapterIndex`, `scrollOffset`, `bookmarks` (array), `notes` (map), `updatedAt`
- **`departments/{deptId}`**
  - `code` (`CST`, `EE`, `CE`, `ME`, `ET`, `RAC`, `ARCH`), `nameEn`, `nameBn`, `sortOrder`
- **`books/{bookId}`**
  - `subjectCode`, `titleEn`, `titleBn`, `departmentId`, `semesterNumber` (1–8), `probidhan` (`2022`), `priceBdt`, `coverUrl`, `sampleStoragePath`, `bundleStoragePath`, `latestVersion`, `sizeBytes`, `toc` (chapter titles), `isPublished`
- **`bundles/{bundleId}`** *(Semester-Wise Book Packs)*
  - `titleEn`, `titleBn`, `departmentId`, `semesterNumber`, `probidhan`, `bookIds` (array), `originalPriceBdt`, `bundlePriceBdt`, `discountPercent`, `isPublished`
- **`orders/{orderId}`** *(read-only by owner; written only by Cloud Functions)*
  - `userId`, `itemType` (`book` | `bundle`), `itemId`, `bookIds` (array), `amountBdt`, `paymentMethod` (`bkash` | `nagad` | `rocket`), `gateway`, `trxId`, `status` (`pending` | `paid` | `failed` | `refunded`), `createdAt`, `verifiedAt`

### Firestore & Storage Security Rules
- **Catalog (`departments`, `books`, `bundles`)**: Read allowed for authenticated users when `isPublished == true`; writes restricted to `admin` role.
- **User Profile (`users/{uid}`)**: Authenticated user can read/write only their own document, and cannot escalate `role`.
- **Entitlements & Orders**: User can read only their own documents; **all client writes are denied** (only Cloud Functions with Admin SDK can write after verifying payment).
- **Firebase Storage**:
  - `/public/covers/**` and `/public/samples/**`: Readable by signed-in users.
  - `/books/{bookId}/**`: Blocked from direct unverified access; downloaded only via entitlement check in Security Rules or short-lived signed URLs returned by a Cloud Function.

---

## 6. Payment Flow (bKash, Nagad, Rocket)

> **Security Rule:** Never unlock books from an Android client callback alone. All payment verification and entitlement creation must happen inside **Cloud Functions for Firebase**.

### Checkout Sequence
1. Student selects a single book or **Full Semester Bundle** and taps **Buy Now**.
2. Android app calls the callable Cloud Function `createOrderAndInitPayment(itemType, itemId, paymentMethod)`.
3. Cloud Function calculates the authoritative price from Firestore (handling semester bundle pricing and any already-owned books), creates an `orders/{orderId}` doc with `status: "pending"`, and initializes checkout with the payment gateway.
4. App opens the returned checkout URL in a **Chrome Custom Tab** / secure in-app WebView for **bKash, Nagad, or Rocket**.
5. Gateway sends an **IPN/Webhook** to the HTTP Cloud Function `paymentWebhook`.
6. `paymentWebhook` calls the gateway's **Transaction Validation API** to verify `status`, `amountBdt`, `currency == "BDT"`, and `trxId`.
7. In a Firestore transaction, the function marks `orders/{orderId}` as `paid` and creates `users/{uid}/entitlements/{bookId}` for every book in the order/semester bundle.
8. Because the Jetpack Compose app listens to `users/{uid}/entitlements` in real time, the purchased books unlock immediately in **My Library**.

### Gateway Rollout Options
- **Recommended for Launch**: Integrate a Bangladeshi aggregator (**SSLCommerz**, **aamarpay**, or **ShurjoPay**) to support bKash, Nagad, and Rocket via a single API and webhook.
- **Optional Early Pilot Fallback**: Manual MFS payment mode (student sends payment to merchant bKash/Nagad/Rocket number and submits `TrxID` -> admin approves in Firestore/Admin Panel -> Cloud Function grants entitlement).
- **Future Optimization**: Direct bKash Tokenized Checkout & Nagad Merchant API to reduce transaction fees at scale.

---

## 7. Jetpack Compose Screens & User Experience

1. **Email Login & Registration**
   - Sign In with Email & Password + Forgot Password link.
   - Sign Up with Name, Email, Password, Department selector, and Semester selector (1st–8th) saved to Firestore `users/{uid}`.
2. **Home / Storefront**
   - Personalized **"Your Semester Bundle"** highlight card with savings badge (e.g., *CST 4th Semester — All 6 Books, Save 30%*).
   - Department chips + Semester filter tabs (1st–8th) + search bar (by subject code or title).
3. **Book & Semester Bundle Detail Screen**
   - Cover, subject code, Probidhan badge, file size, chapter list (TOC).
   - **"Read Free Sample"** button to preview Chapter 1 in the Compose reader.
   - Smart price comparison: single book vs. full semester bundle.
4. **Checkout & Payment History**
   - Choose **bKash**, **Nagad**, or **Rocket**, complete checkout, view order receipt and `TrxID` history.
5. **My Library (Offline Manager)**
   - Purchased books grouped by semester.
   - Download progress via **WorkManager**, offline availability badge, storage cleanup, and one-tap **"Update Available"** when a newer Markdown release is published.
6. **Markdown Book Reader (Core Screen)**
   - Fast `LazyColumn`-based Markdown renderer for long chapters.
   - Crisp Bangla + English typography, code blocks with copy button, horizontal-scroll tables, and pre-rendered SVG diagrams & LaTeX formulas.
   - **Tap-to-Zoom Diagram Viewer** (`graphicsLayer` pinch-to-zoom & pan).
   - Theme & Typography sheet: **Light / Sepia / Dark**, font size slider, line height.
   - Chapter navigation drawer (TOC), bookmarks, personal notes, and in-book search.
   - **Content Protection**:
     - Downloaded bundles stored encrypted in app-private storage (`context.filesDir`).
     - `WindowManager.LayoutParams.FLAG_SECURE` enabled on reader screens to deter screenshots/screen recording.
     - 2-device active login limit tracked on `users/{uid}.activeDevices`.

---

## 8. Proposed Repository Structure

```text
Polytechnic-Book/
├── android-app/                    # Kotlin + Jetpack Compose Android project
│   └── app/src/main/java/com/polytechnicbook/
│       ├── data/                   # Firebase sources, Room DB, EncryptedFile storage, repositories
│       ├── domain/                 # Models & use cases (Catalog, Purchase, Reader, Sync)
│       ├── ui/
│       │   ├── auth/               # Email login, signup, forgot password
│       │   ├── store/              # Home, department/semester filter, search, book & bundle details
│       │   ├── checkout/           # bKash / Nagad / Rocket flow & order status
│       │   ├── library/            # Purchased books & WorkManager download manager
│       │   ├── reader/             # Markdown renderer, SVG zoom viewer, TOC, bookmarks, themes
│       │   └── theme/              # Material 3 Light/Dark/Sepia themes & Bangla fonts
│       └── di/                     # Hilt modules
├── firebase/
│   ├── firestore.rules             # Firestore security rules
│   ├── storage.rules               # Firebase Storage security rules
│   ├── firestore.indexes.json      # Composite indexes (department + semester + published)
│   └── functions/                  # Cloud Functions (TypeScript): orders, payment webhooks, signed URLs
├── book-builder/                   # Node.js/TS CLI to compile Markdown + Mermaid/LaTeX -> book bundles
├── sample-books/                   # Sample Polytechnic Markdown books for testing
└── admin-web/                      # Optional Next.js / React admin portal using Firebase Auth & Firestore
```

---

## 9. Phased Implementation Roadmap

### Phase 1: Project Setup & Markdown Book Pipeline (Week 1–2)
- Initialize repository structure (`android-app/`, `firebase/`, `book-builder/`, `sample-books/`).
- Finalize `manifest.yaml` and Markdown authoring rules (Bangla text, Mermaid diagrams, LaTeX math, images).
- Build the `book-builder` CLI to validate, pre-render SVGs, package `.zip` bundles, and publish to Firebase Storage + Firestore.
- Create 2 sample Polytechnic books (with Bangla text, formulas, code blocks, and diagrams).

### Phase 2: Firebase Backend & Security Rules (Week 2–3)
- Configure Firebase project (Auth Email/Password, Firestore, Storage, Cloud Functions) and **Firebase Local Emulator Suite**.
- Write `firestore.rules`, `storage.rules`, and composite indexes.
- Seed departments (CST, EE, CE, ME, etc.), semesters (1–8), sample books, and semester bundles.

### Phase 3: Jetpack Compose Auth, Storefront & Library (Week 3–5)
- Implement Email/Password Login & Sign Up with Firestore `users/{uid}` profile creation.
- Build Home, Department/Semester catalog, Search, Book Detail, and Semester Bundle Detail screens.
- Build My Library with WorkManager encrypted downloads and Room offline state.

### Phase 4: Jetpack Compose Markdown & Diagram Reader (Week 5–6)
- Implement offline decrypted chapter loading and `LazyColumn` Markdown rendering.
- Integrate Coil SVG for diagrams/math, pinch-to-zoom diagram viewer, syntax-highlighted code blocks, and Bangla typography.
- Add Light/Sepia/Dark themes, TOC drawer, bookmarks, notes, reading progress sync, and `FLAG_SECURE`.

### Phase 5: bKash, Nagad & Rocket Payments via Cloud Functions (Week 6–7)
- Implement `createOrderAndInitPayment` and `paymentWebhook` Cloud Functions.
- Integrate gateway sandbox (SSLCommerz / aamarpay / ShurjoPay) and Android checkout flow.
- Handle pending/failed/cancelled payments, idempotent webhook processing, and instant Firestore entitlement unlocking.

### Phase 6: Testing, Admin Tools & Play Store Release (Week 7–9)
- Build lightweight Admin Panel (or CLI + web UI) to publish new book versions, manage semester bundles, and view payment logs.
- Test on budget Android devices (2–4 GB RAM) in airplane mode, verify Bangla text & diagram zoom, and test live BDT 10 bKash/Nagad/Rocket transactions.
- Prepare Google Play Store listing, privacy policy, and release build (App Bundle `.aab`).

---

## 10. Verification Checklist

- **Firebase Emulator Tests**: Verify Firestore & Storage Security Rules ensure students cannot write `entitlements`, tamper with `orders`, or download unpurchased book bundles.
- **Auth Flow Tests**: Sign up with email/password -> `users/{uid}` created in Firestore -> login persists across restarts -> password reset works.
- **Payment Sandbox Tests**: Test success, cancel, failure, network drop, and duplicate IPN webhooks for bKash, Nagad, and Rocket; confirm semester bundle purchase grants all included books.
- **Offline Reader Tests**: Download a book, enable Airplane Mode, reopen the app, verify smooth Bangla/English rendering, zoomed SVG diagrams, math formulas, bookmarks, and encrypted local files.
