# PolyBook — Online Polytechnic Digital Bookstore Structural Framework

## 1. Application Architecture

PolyBook follows **Clean Architecture + MVVM (Unidirectional Data Flow)** with strict separation of concerns across Presentation, Domain, and Data layers:

- **Presentation Layer (`ui/`)**: Jetpack Compose Material 3 screens, adaptive navigation (`NavigationBar` on phones, `NavigationRail` on tablets/foldables), and stateful `ViewModel`s exposing `StateFlow<UiState>`.
- **Domain Layer (`domain/`)**: Pure Kotlin models, role-based access enums (`STUDENT`, `ADMIN`), payment gateway abstractions (`BKASH`, `NAGAD`, `ROCKET`, `SEND_MONEY`), and repository interfaces.
- **Data Layer (`data/`)**:
  - **Local Persistence (`data/local/`)**: Room SQLite database (`PolyBookDatabase`) with reactive `Flow` DAOs, PBKDF2-SHA256 salted password hashing, and Jetpack DataStore for session & reader preferences.
  - **Remote Payment Contracts (`data/remote/`)**: Retrofit + Moshi interfaces (`PaymentGatewayApi`) structured for server-side bKash Tokenized Checkout, Nagad Checkout, Rocket DBBL, and Send Money verification endpoints.
  - **Cloud-Ready Abstraction**: Repository interfaces (`AuthRepository`, `BookstoreRepository`, `CommerceRepository`, `ReaderRepository`, `AdminRepository`) isolate data sources so Firebase Auth, Firestore, and Firebase Storage can be connected without refactoring UI or ViewModels.

---

## 2. Screen / Page Hierarchy & Navigation Flow

```text
RootNavHost
├── AuthScreen (Unauthenticated)
│   ├── Sign In Tab (Student / Admin)
│   └── Student Sign Up Tab (Name, Polytechnic, Department, Technology, Semester)
│
├── StudentMainShell (Role == STUDENT)
│   ├── StoreScreen (Department → Technology → Semester → Subject filters + Search)
│   │   └── BookDetailScreen (Cover, Metadata, Price, Preview snippet, Cart/Read CTA)
│   │       └── ReaderScreen (Markdown Engine: Preview-only or Full Unlocked)
│   ├── StudentDashboardScreen (My Library)
│   │   ├── Purchased Books Tab
│   │   ├── Semester Collection Tab
│   │   ├── Reading History & Bookmarks Tab → ReaderScreen(bookId, scrollIndex)
│   │   └── Transaction History Tab
│   ├── CartScreen
│   │   └── CheckoutScreen (bKash / Nagad / Rocket Gateway + Send Money TrxID)
│   └── ProfileScreen (Edit Polytechnic Details, Theme Settings, Sign Out)
│
└── AdminMainShell (Role == ADMIN)
    ├── AdminAnalyticsTab (Revenue KPIs, Gateway Chart, Technology Sales)
    ├── AdminBooksTab (Create/Edit/Delete Books, Price Control, .md File Import, Cover Picker)
    ├── AdminTaxonomyTab (Manage Departments → Technologies → Semesters → Subjects)
    └── AdminOrdersStudentsTab (Verify/Reject Send Money Orders, Student Directory)
```

---

## 3. Firestore Database Structure (Cloud Migration Schema)

When Firebase Firestore & Firebase Storage are enabled, the data layer maps 1:1 to this schema:

| Collection / Path | Document Fields | Access Policy |
|---|---|---|
| `users/{uid}` | `fullName`, `email`, `role` (`STUDENT`/`ADMIN`), `polytechnicName`, `department`, `technology`, `semester`, `createdAt` | Owner read/update (non-role fields); Admin read all |
| `taxonomy/{taxonomyId}` | `department`, `technology`, `semester`, `subjectCode`, `subjectName` | Authenticated read; Admin write |
| `books/{bookId}` | `title`, `subjectCode`, `subjectName`, `department`, `technology`, `semester`, `author`, `priceBdt`, `description`, `coverUrl`, `previewMarkdown`, `pageCount`, `rating`, `isFeatured`, `publishedAt` | Authenticated read; Admin write |
| `books/{bookId}/content/full` | `fullMarkdown`, `storageMarkdownPath`, `assetUrls[]`, `updatedAt` | **Restricted**: Read allowed ONLY if `exists(/databases/$(db)/documents/users/$(uid)/entitlements/$(bookId))` OR caller is `ADMIN` |
| `users/{uid}/cart/{bookId}` | `bookId`, `addedAt` | Owner read/write |
| `orders/{orderId}` | `userId`, `studentName`, `bookIds[]`, `totalAmountBdt`, `gateway`, `paymentMode`, `senderPhone`, `transactionId`, `status`, `createdAt`, `verifiedAt` | Owner create/read own; Admin read/update verification status |
| `users/{uid}/entitlements/{bookId}` | `bookId`, `orderId`, `unlockedAt` | Owner read; Written only by verified Payment Cloud Function / Admin |
| `users/{uid}/readingProgress/{bookId}` | `scrollIndex`, `progressPercent`, `lastReadAt` | Owner read/write |
| `users/{uid}/bookmarks/{bookmarkId}` | `bookId`, `sectionTitle`, `scrollIndex`, `note`, `createdAt` | Owner read/write |

---

## 4. Backend Modules & API Structure

All sensitive merchant credentials (`BKASH_APP_KEY`, `BKASH_APP_SECRET`, `NAGAD_PRIVATE_KEY`, `ROCKET_MERCHANT_SECRET`) stay exclusively on the backend server (Cloud Functions / Node.js / Kotlin Ktor):

1. **Auth & Role Verification Middleware**: Verifies Firebase ID token + custom claims (`role: admin | student`).
2. **bKash Tokenized Checkout Module**:
   - `POST /api/v1/payments/bkash/create` — Generates tokenized checkout session and `paymentID`.
   - `POST /api/v1/payments/bkash/execute` — Executes payment, validates `trxID` & amount server-side, atomically creates `orders/{id}` (`VERIFIED`) and writes `entitlements/{bookId}`.
3. **Nagad Checkout Module**:
   - `POST /api/v1/payments/nagad/initialize` — Initializes signed Nagad payment reference.
   - `POST /api/v1/payments/nagad/verify` — Verifies callback signature & unlocks books.
4. **Rocket (DBBL) Payment Module**:
   - `POST /api/v1/payments/rocket/verify` — Validates Rocket transaction reference & unlocks books.
5. **Send Money Manual Verification Module**:
   - `POST /api/v1/payments/send-money/submit` — Records sender phone + `TrxID` as `PENDING_VERIFICATION`.
   - `POST /api/v1/admin/orders/{orderId}/approve` — Admin verifies TrxID against merchant statement, sets `VERIFIED`, and unlocks entitlements.
6. **Protected Content Delivery Module**:
   - `GET /api/v1/books/{bookId}/content` — Checks entitlement before issuing short-lived signed URLs for Markdown & diagram assets.

---

## 5. Component Hierarchy

- **Theme System**: `PolyBookTheme`, `PolyBookColors` (Blue & White academic palette), `PolyBookTypography` (`Plus Jakarta Sans`, `Inter`, `JetBrains Mono`).
- **Bookstore Components**: `BookCoverCard`, `BookGridCard`, `TaxonomyFilterBar` (Department → Technology → Semester → Subject), `HeroSearchBanner`, `PriceBadge`.
- **Markdown Reader Components**: `MarkdownReaderEngine`, `MarkdownHeadingBlock`, `MarkdownParagraphBlock`, `MarkdownCodeBlock`, `MarkdownMathFormulaBlock`, `MarkdownDiagramBlock`, `MarkdownTableBlock`, `MarkdownCalloutBlock`, `LockedPreviewPaywallCard`, `ReaderSettingsSheet`.
- **Commerce & Payment Components**: `GatewaySelectorCard` (bKash / Nagad / Rocket), `SendMoneyInstructionsCard`, `OrderStatusChip`, `TransactionRowCard`.
- **Admin Components**: `KpiMetricCard`, `GatewayRevenueChart` (Compose Canvas), `AdminBookEditorDialog`, `TaxonomyEditorDialog`, `PendingOrderVerificationCard`.

---

## 6. Authentication & Payment Workflows

### Authentication & RBAC Workflow
1. Student registers with Name, Email, Password (salted PBKDF2-SHA256 hash), Polytechnic Institute, Department, Technology, and Semester.
2. Session persists via Jetpack DataStore (`currentUserId`).
3. Role-based routing strictly separates `StudentMainShell` from `AdminMainShell`.

### Payment & Automatic Unlock Workflow
1. Student adds books to Cart and proceeds to Checkout.
2. Student chooses **bKash**, **Nagad**, or **Rocket** and selects either:
   - **Official Gateway Checkout**: Enters wallet number + OTP confirmation → verifies payment → writes `OrderEntity(VERIFIED)` → immediately inserts `PurchasedBookEntity` entitlements → full Markdown unlocks instantly.
   - **Send Money Option**: Copies merchant number, transfers exact `৳` amount, enters Sender Phone & `TrxID` → creates `OrderEntity(PENDING_VERIFICATION)` → Admin reviews in Admin Dashboard → tapping **Verify & Unlock** marks order `VERIFIED` and unlocks all books in the order automatically.

---

## 7. Project Folder Structure

```text
app/src/main/java/com/example/
├── MainActivity.kt
├── PolyBookApp.kt
├── data/
│   ├── local/
│   │   ├── PolyBookDatabase.kt
│   │   ├── PolyBookSeedData.kt
│   │   ├── PasswordHasher.kt
│   │   ├── UserPreferencesStore.kt
│   │   ├── dao/
│   │   │   ├── UserDao.kt
│   │   │   ├── CatalogDao.kt
│   │   │   ├── CommerceDao.kt
│   │   │   └── ReaderDao.kt
│   │   └── entity/
│   │       └── PolyBookEntities.kt
│   ├── remote/
│   │   ├── PaymentGatewayApi.kt
│   │   └── PaymentVerificationService.kt
│   └── repository/
│       └── PolyBookRepository.kt
├── domain/
│   └── model/
│       └── DomainModels.kt
└── ui/
    ├── theme/
    │   ├── Color.kt
    │   ├── Type.kt
    │   └── Theme.kt
    ├── components/
    │   ├── BookstoreComponents.kt
    │   ├── MarkdownParser.kt
    │   └── MarkdownReaderView.kt
    ├── navigation/
    │   └── PolyBookNavRoutes.kt
    ├── viewmodel/
    │   └── PolyBookViewModel.kt
    └── screens/
        ├── AuthScreen.kt
        ├── StoreScreen.kt
        ├── BookDetailScreen.kt
        ├── ReaderScreen.kt
        ├── CartCheckoutScreens.kt
        ├── StudentDashboardScreen.kt
        ├── ProfileScreen.kt
        └── AdminDashboardScreen.kt
```
