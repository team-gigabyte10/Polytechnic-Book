# PolyBook Sequential Book Production Plan (BTEB Probidhan-2022)

Master operational roadmap for sequentially authoring, illustrating (SVG), validating, and integrating every **non-practical textbook** (`Theory` and `Theory & Practical`) from [`docs/POLYTECHNIC_CURRICULUM_PROBIDHAN_2022.md`](POLYTECHNIC_CURRICULUM_PROBIDHAN_2022.md#51-computer-science--technology-code-85) starting at **Section 5.1 -- Computer Science & Technology (1st Semester)**.

> **Core Rules for Future Execution:**
> 1. **Follow strict sequential order** (`#001` -> `#204`), starting from CST 1st Semester (`25711 Bangla-I`).
> 2. **Skip all Practical-only subjects** (`Type: Practical` or `Practical / Training` -- 43 unique subjects listed in [Section 5](#5-skipped-practical-only-subjects-43-unique-codes)).
> 3. **Write once, reuse across technologies** -- shared BTEB subject codes (e.g., `25711`, `25911`, `25922`, `26711`) are authored on their first appearance and linked via `applicableTechnologies` in `book.json`.
> 4. **Update statuses and progress counters** in this file after completing and integrating each book.

---

## 1. Executive Progress Dashboard

| Metric | Count |
| :--- | :---: |
| Total Curriculum Subject Rows (10 Technologies x 8 Semesters) | `513` |
| **Unique Non-Practical Books to Create (`Theory` / `Theory & Practical`)** | **`204`** |
| Completed & App-Integrated (`v1.0.0`) | `31` (`25711`, `25712`, `25911`, `25912`, `26711`, `25721`, `25722`, `25913`, `26811`, `28521`, `25811`, `25922`, `26831`, `28531`, `28533`, `25831`, `26841`, `28541`, `28542`, `28543`, `28544`, `29041`, `25841`, `28551`, `28552`, `28553`, `28554`, `28555`, `25851`, `25852`, `28561`) |
| Remaining Books in Queue | `171` (`2` skipped: `25921`, `25931`) |
| Intentionally Skipped Practical-Only Subjects | `43` |
| **Next Book in Sequence** | **`#034 -- 28562 Computer Networking` (CST 6th Semester)** |

### Phase Overview by Technology

| Phase | Technology (First Appearance) | Short | New Unique Books | Completed | Remaining |
| :---: | :--- | :---: | :---: | :---: | :---: |
| Phase 1 | Computer Science & Technology (Code: 85) | `CST` | 42 | 31 | 9 |
| Phase 2 | Electrical Technology (Code: 67) | `ET` | 22 | 0 | 22 |
| Phase 3 | Electronics Technology (Code: 68) | `ENT` | 13 | 0 | 13 |
| Phase 4 | Civil Technology (Code: 64) | `CT` | 25 | 0 | 25 |
| Phase 5 | Mechanical Technology (Code: 70) | `MT` | 25 | 0 | 25 |
| Phase 6 | Power Technology (Code: 71) | `PT` | 12 | 0 | 12 |
| Phase 7 | Architecture Technology (Code: 61) | `AT` | 18 | 0 | 18 |
| Phase 8 | Refrigeration & Air-Conditioning / RAC Technology (Code: 72) | `RAC` | 10 | 0 | 10 |
| Phase 9 | Automobile Technology (Code: 62) | `AMT` | 9 | 0 | 9 |
| Phase 10 | Textile Engineering -- Yarn Manufacturing Track (Code: 11) | `TXT` | 28 | 0 | 28 |

---

## 2. Standard Book Blueprint & Quality Contract

Every book generated under this plan must follow the exact **PolyBook Hybrid MD + SVG + JSON** standard established by [`books/25922-physics-2/`](../books/25922-physics-2/book.json):

1. **Language & Pedagogy:** Academic **Bangla** with standard English technical/scientific terms in parentheses, except English language courses (`25712 English-I`, `25722 English-II`, `25831 Business Communication`) which are authored in clear academic English with Bangla explanatory notes.
2. **Original & Copyright-Free:** Aligned strictly to official BTEB Probidhan-2022 syllabi; never copied from proprietary publishers.
3. **Canonical Directory Layout (`books/<code>-<slug>/`):**
   - `book.json` -- Moshi-compatible manifest (`bookId`, `subjectCode`, `titleBn`, `titleEn`, `department`, `technology`, `applicableTechnologies`, `semester`, `applicableSemesters`, `author`, `priceBdt`, `pageCount`, `rating`, `coverResKey`, `isFeatured`, `description`, `chapters[]`).
   - `chapters/00-front-matter.md` -- Book overview, official BTEB marks distribution, syllabus summary, and clickable TOC.
   - `chapters/01-...md` through `chapters/NN-...md` -- Full syllabus chapters with Learning Outcomes, clear derivations/code/tables, solved BTEB numerical/worked examples, Board Exam Focus callouts, and chapter exercises (Very Short, Short, Essay, Numerical).
   - `chapters/NN+1-practical-lab-manual.md` -- Included for all **`Theory & Practical`** subjects (board-prescribed lab experiments + Viva-Voce Q&A); omitted for pure `Theory` subjects.
   - `chapters/NN+2-model-questions.md` -- 2 sets of BTEB-format Board Final Model Question Papers + answer hints.
   - `figures/fig-01-...svg` ... -- Clean vector **SVG** diagrams framed on a `#FFFFFF` card (`viewBox` defined, valid XML) so they remain crisp in Light, Sepia, and Night reader themes.
   - `<slug>-<code>-full.md` -- Single merged full-book Markdown export generated from `book.json` chapter order (with `../figures/` rewritten to `figures/`).
4. **App Integration Workflow (Zero Kotlin Changes Needed):**
   - `AssetBookLoader.kt` automatically discovers every folder under `app/src/main/assets/books/` that contains a `book.json`.
   - After completing and validating `books/<code>-<slug>/`, copy runtime assets (`book.json`, `chapters/*.md`, `figures/*.svg`) into `app/src/main/assets/books/<code>-<slug>/`:
   ```powershell
   $book = "25711-bangla-i"
   $dest = "app\src\main\assets\books\$book"
   New-Item -ItemType Directory -Force -Path "$dest\chapters","$dest\figures" | Out-Null
   Copy-Item -Force "books\$book\book.json" "$dest\book.json"
   Copy-Item -Force "books\$book\chapters\*.md" "$dest\chapters\"
   if (Test-Path "books\$book\figures\*.svg") { Copy-Item -Force "books\$book\figures\*.svg" "$dest\figures\" }
   ```
5. **Validation Checklist Before Commit:**
   - Parse `book.json` as valid JSON; verify every chapter file exists and has `status: "published"`.
   - Parse every `.svg` file with XML parser (`0` XML errors).
   - Verify `0` broken image links across all chapters and the merged full-book `.md`.
   - Commit book source + app assets + updated roadmap status in clean separate commits (`feat(book-<code>): ...`).

---

## 3. Recommended Execution Prompt for Future Sessions

Whenever you start a new session to build the next book(s), simply use:

> *"Follow `docs/BOOK_PRODUCTION_ROADMAP.md` and create the next pending book in sequence (chapters in Bangla with English terms, SVG figures, `book.json`, merged full `.md`, integrate into `app/src/main/assets/books/`, validate, and mark it Done in the roadmap)."*

---

## 4. Master Sequential Book Queue (`#001` - `#204`)

Ordered strictly from [`docs/POLYTECHNIC_CURRICULUM_PROBIDHAN_2022.md:L115`](POLYTECHNIC_CURRICULUM_PROBIDHAN_2022.md#51-computer-science--technology-code-85) downward, skipping all practical-only subjects and deduplicating shared codes on their first appearance.

### Phase 1: Computer Science & Technology (Code: 85) (42 books -- 31 done)

#### 1st Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [x] Done | `#001` | `25711` | Bangla-I | Theory | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | [`books/25711-bangla-i/`](../books/25711-bangla-i/book.json) |
| [x] Done | `#002` | `25712` | English-I | Theory | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | [`books/25712-english-i/`](../books/25712-english-i/book.json) |
| [x] Done | `#003` | `25911` | Mathematics-I | Theory & Practical | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | [`books/25911-mathematics-i/`](../books/25911-mathematics-i/book.json) |
| [x] Done | `#004` | `25912` | Physics-I | Theory & Practical | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | [`books/25912-physics-i/`](../books/25912-physics-i/book.json) |
| [x] Done | `#005` | `26711` | Basic Electricity | Theory & Practical | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | [`books/26711-basic-electricity/`](../books/26711-basic-electricity/book.json) |

#### 2nd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [x] Done | `#006` | `25721` | Bangla-II | Theory | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | [`books/25721-bangla-ii/`](../books/25721-bangla-ii/book.json) |
| [x] Done | `#007` | `25722` | English-II | Theory | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | [`books/25722-english-ii/`](../books/25722-english-ii/book.json) |
| [x] Done | `#008` | `25913` | Chemistry | Theory & Practical | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT | [`books/25913-chemistry/`](../books/25913-chemistry/book.json) |
| [-] Skipped | `#009` | `25921` | Mathematics-II | Theory & Practical | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | `books/25921-mathematics-ii/` |
| [x] Done | `#010` | `26811` | Basic Electronics | Theory & Practical | CST, ET, ENT, CT, MT, PT, RAC, AMT, TXT | [`books/26811-basic-electronics/`](../books/26811-basic-electronics/book.json) |
| [x] Done | `#011` | `28521` | Python Programming | Theory & Practical | CST | [`books/28521-python-programming/`](../books/28521-python-programming/book.json) |

#### 3rd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [x] Done | `#012` | `25811` | Social Science | Theory | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | [`books/25811-social-science/`](../books/25811-social-science/book.json) |
| [x] Done | `#013` | `25922` | Physics-II | Theory & Practical | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | [`books/25922-physics-2/`](../books/25922-physics-2/book.json) |
| [-] Skipped | `#014` | `25931` | Mathematics-III | Theory & Practical | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT | `books/25931-mathematics-iii/` |
| [x] Done | `#015` | `26831` | Digital Electronics-I | Theory & Practical | CST, ENT | [`books/26831-digital-electronics-i/`](../books/26831-digital-electronics-i/book.json) |
| [x] Done | `#016` | `28531` | Application Development Using Python | Theory & Practical | CST | [`books/28531-application-development-using-python/`](../books/28531-application-development-using-python/book.json) |
| [x] Done | `#017` | `28533` | IT Support Services | Theory & Practical | CST | [`books/28533-it-support-services/`](../books/28533-it-support-services/book.json) |

#### 4th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [x] Done | `#018` | `25831` | Business Communication | Theory | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | [`books/25831-business-communication/`](../books/25831-business-communication/book.json) |
| [x] Done | `#019` | `26841` | Digital Electronics-II | Theory & Practical | CST, ENT | [`books/26841-digital-electronics-ii/`](../books/26841-digital-electronics-ii/book.json) |
| [x] Done | `#020` | `28541` | Java Programming | Theory & Practical | CST | [`books/28541-java-programming/`](../books/28541-java-programming/book.json) |
| [x] Done | `#021` | `28542` | Data Structure & Algorithm | Theory & Practical | CST | [`books/28542-data-structure-and-algorithm/`](../books/28542-data-structure-and-algorithm/book.json) |
| [x] Done | `#022` | `28543` | Computer Peripherals & Interfacing | Theory & Practical | CST | [`books/28543-computer-peripherals-and-interfacing/`](../books/28543-computer-peripherals-and-interfacing/book.json) |
| [x] Done | `#023` | `28544` | Web Design & Development-I | Theory & Practical | CST | [`books/28544-web-design-and-development-i/`](../books/28544-web-design-and-development-i/book.json) |
| [x] Done (`v1.0.0`) | `#024` | `29041` | Environmental Studies | Theory & Practical | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | [`books/29041-environmental-studies/`](../books/29041-environmental-studies/book.json) |

#### 5th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [x] Done (`v1.0.0`) | `#025` | `25841` | Accounting | Theory | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT | [`books/25841-accounting/`](../books/25841-accounting/book.json) |
| [x] Done (`v1.0.0`) | `#026` | `28551` | Application Development Using Java | Theory & Practical | CST | [`books/28551-application-development-using-java/`](../books/28551-application-development-using-java/book.json) |
| [x] Done (`v1.0.0`) | `#027` | `28552` | Web Design & Development-II | Theory & Practical | CST | [`books/28552-web-design-and-development-ii/`](../books/28552-web-design-and-development-ii/book.json) |
| [x] Done (`v1.0.0`) | `#028` | `28553` | Computer Architecture & Microprocessor | Theory & Practical | CST | [`books/28553-computer-architecture-and-microprocessor/`](../books/28553-computer-architecture-and-microprocessor/book.json) |
| [x] Done (`v1.0.0`) | `#029` | `28554` | Data Communication | Theory & Practical | CST | [`books/28554-data-communication/`](../books/28554-data-communication/book.json) |
| [x] Done (`v1.0.0`) | `#030` | `28555` | Operating System | Theory & Practical | CST | [`books/28555-operating-system/`](../books/28555-operating-system/book.json) |

#### 6th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [x] Done (`v1.0.0`) | `#031` | `25851` | Principles of Marketing | Theory | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | [`books/25851-principles-of-marketing/`](../books/25851-principles-of-marketing/book.json) |
| [x] Done (`v1.0.0`) | `#032` | `25852` | Industrial Management | Theory | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | [`books/25852-industrial-management/`](../books/25852-industrial-management/book.json) |
| [x] Done (`v1.0.0`) | `#033` | `28561` | Database Management System | Theory & Practical | CST | [`books/28561-database-management-system/`](../books/28561-database-management-system/book.json) |
| [ ] Pending | `#034` | `28562` | Computer Networking | Theory & Practical | CST | `books/28562-computer-networking/` |
| [ ] Pending | `#035` | `28563` | Sensor & IoT System | Theory & Practical | CST | `books/28563-sensor-and-iot-system/` |
| [ ] Pending | `#036` | `28564` | Microcontroller Based System Design & Development | Theory & Practical | CST | `books/28564-microcontroller-based-system-design/` |
| [ ] Pending | `#037` | `28565` | Surveillance Security System | Theory & Practical | CST | `books/28565-surveillance-security-system/` |

#### 7th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#038` | `25853` | Innovation & Entrepreneurship | Theory | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT | `books/25853-innovation-and-entrepreneurship/` |
| [ ] Pending | `#039` | `28571` | Digital Marketing Technique | Theory & Practical | CST | `books/28571-digital-marketing-technique/` |
| [ ] Pending | `#040` | `28572` | Network Administration & Services | Theory & Practical | CST | `books/28572-network-administration-and-services/` |
| [ ] Pending | `#041` | `28573` | Cyber Security & Ethics | Theory & Practical | CST | `books/28573-cyber-security-and-ethics/` |
| [ ] Pending | `#042` | `28575` | Multimedia & Animation | Theory & Practical | CST | `books/28575-multimedia-and-animation/` |

### Phase 2: Electrical Technology (Code: 67) (22 books -- 0 done)

#### 1st Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#043` | `26712` | Electrical Engineering Materials | Theory | ET | `books/26712-electrical-engineering-materials/` |

#### 2nd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#044` | `26721` | Electrical Circuits-I | Theory & Practical | ET, ENT | `books/26721-electrical-circuits-i/` |

#### 3rd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#045` | `26731` | Electrical Circuits-II | Theory & Practical | ET, ENT | `books/26731-electrical-circuits-ii/` |
| [ ] Pending | `#046` | `26732` | Electrical Appliances | Theory & Practical | ET | `books/26732-electrical-appliances/` |
| [ ] Pending | `#047` | `26833` | Industrial Electronics | Theory & Practical | ET | `books/26833-industrial-electronics/` |

#### 4th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#048` | `26741` | Electrical Installation, Planning & Estimating | Theory & Practical | ET, ENT | `books/26741-electrical-installation-planning-and-estimating/` |
| [ ] Pending | `#049` | `26742` | DC Machine | Theory & Practical | ET, ENT | `books/26742-dc-machine/` |
| [ ] Pending | `#050` | `26845` | Digital Electronics | Theory & Practical | ET | `books/26845-digital-electronics/` |
| [ ] Pending | `#051` | `27044` | Applied Mechanics | Theory & Practical | ET | `books/27044-applied-mechanics/` |

#### 5th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#052` | `26751` | Generation of Electrical Power | Theory & Practical | ET, ENT | `books/26751-generation-of-electrical-power/` |
| [ ] Pending | `#053` | `26752` | Electrical & Electronic Measurements-I | Theory & Practical | ET, ENT | `books/26752-electrical-and-electronic-measurements-i/` |
| [ ] Pending | `#054` | `26753` | Testing & Maintenance of Electrical Equipments | Theory & Practical | ET | `books/26753-testing-and-maintenance-of-electrical-equipments/` |
| [ ] Pending | `#055` | `26853` | Microprocessor & Microcontroller | Theory & Practical | ET | `books/26853-microprocessor-and-microcontroller/` |

#### 6th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#056` | `26761` | AC Machine-I | Theory & Practical | ET, ENT | `books/26761-ac-machine-i/` |
| [ ] Pending | `#057` | `26762` | Transmission & Distribution of Electrical Power-I | Theory & Practical | ET | `books/26762-transmission-and-distribution-of-power-i/` |
| [ ] Pending | `#058` | `26763` | Electrical & Electronic Measurements-II | Theory & Practical | ET, ENT | `books/26763-electrical-and-electronic-measurements-ii/` |
| [ ] Pending | `#059` | `26842` | Communication Engineering | Theory & Practical | ET, ENT | `books/26842-communication-engineering/` |
| [ ] Pending | `#060` | `28567` | Programming in C | Theory & Practical | ET, ENT, MT, PT, RAC | `books/28567-programming-in-c/` |

#### 7th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#061` | `26771` | AC Machine-II | Theory & Practical | ET, ENT | `books/26771-ac-machine-ii/` |
| [ ] Pending | `#062` | `26772` | Transmission & Distribution of Electrical Power-II | Theory & Practical | ET, ENT | `books/26772-transmission-and-distribution-of-power-ii/` |
| [ ] Pending | `#063` | `26773` | Switchgear & Protection | Theory & Practical | ET | `books/26773-switchgear-and-protection/` |
| [ ] Pending | `#064` | `26875` | Automation Engineering & PLC | Theory & Practical | ET | `books/26875-automation-engineering-and-plc/` |

### Phase 3: Electronics Technology (Code: 68) (13 books -- 0 done)

#### 2nd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#065` | `26821` | Electronic Devices & Circuits | Theory & Practical | ENT | `books/26821-electronic-devices-and-circuits/` |

#### 3rd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#066` | `26832` | Power Electronics | Theory & Practical | ENT | `books/26832-power-electronics/` |

#### 4th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#067` | `26843` | Networks, Filters & Transmission Lines | Theory & Practical | ENT | `books/26843-networks-filters-and-transmission-lines/` |
| [ ] Pending | `#068` | `26844` | Electronic Servicing | Theory & Practical | ENT | `books/26844-electronic-servicing/` |

#### 5th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#069` | `26851` | Television Engineering | Theory & Practical | ENT | `books/26851-television-engineering/` |
| [ ] Pending | `#070` | `26852` | Electronic Appliances | Theory & Practical | ENT | `books/26852-electronic-appliances/` |
| [ ] Pending | `#071` | `28654` | Bio-Medical Instruments | Theory & Practical | ENT | `books/28654-bio-medical-instruments/` |

#### 6th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#072` | `26861` | TV Studio & Broadcasting | Theory & Practical | ENT | `books/26861-tv-studio-and-broadcasting/` |
| [ ] Pending | `#073` | `26862` | Microcontroller & Embedded System | Theory & Practical | ENT | `books/26862-microcontroller-and-embedded-system/` |
| [ ] Pending | `#074` | `26863` | PCB Design & Prototyping | Theory & Practical | ENT | `books/26863-pcb-design-and-prototyping/` |

#### 7th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#075` | `26871` | Microwave, Radar & Navigation Aids | Theory & Practical | ENT | `books/26871-microwave-radar-and-navigation-aids/` |
| [ ] Pending | `#076` | `26872` | Industrial Automation & PLC | Theory & Practical | ENT | `books/26872-industrial-automation-and-plc/` |
| [ ] Pending | `#077` | `26873` | Control System & Robotics | Theory & Practical | ENT | `books/26873-control-system-and-robotics/` |

### Phase 4: Civil Technology (Code: 64) (25 books -- 0 done)

#### 1st Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#078` | `26411` | Civil Engineering Materials | Theory & Practical | CT, AT | `books/26411-civil-engineering-materials/` |

#### 3rd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#079` | `26431` | Structural Mechanics | Theory & Practical | CT, AT | `books/26431-structural-mechanics/` |
| [ ] Pending | `#080` | `26432` | Surveying-I | Theory & Practical | CT | `books/26432-surveying-i/` |
| [ ] Pending | `#081` | `26433` | Construction Process-I | Theory & Practical | CT | `books/26433-construction-process-i/` |

#### 4th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#082` | `26441` | Estimating & Costing-I | Theory & Practical | CT | `books/26441-estimating-and-costing-i/` |
| [ ] Pending | `#083` | `26442` | Surveying-II | Theory & Practical | CT | `books/26442-surveying-ii/` |
| [ ] Pending | `#084` | `26443` | Construction Process-II | Theory & Practical | CT | `books/26443-construction-process-ii/` |
| [ ] Pending | `#085` | `26445` | Geotechnical Engineering | Theory & Practical | CT | `books/26445-geotechnical-engineering/` |
| [ ] Pending | `#086` | `26446` | Hydrology | Theory & Practical | CT | `books/26446-hydrology/` |

#### 5th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#087` | `26451` | Theory of Structure | Theory & Practical | CT | `books/26451-theory-of-structure/` |
| [ ] Pending | `#088` | `26452` | Foundation Engineering | Theory & Practical | CT | `books/26452-foundation-engineering/` |
| [ ] Pending | `#089` | `26453` | Estimating & Costing-II *(or Civil Elective)* | Theory & Practical | CT | `books/26453-estimating-and-costing-ii/` |
| [ ] Pending | `#090` | `26455` | Surveying-III | Theory & Practical | CT | `books/26455-surveying-iii/` |
| [ ] Pending | `#091` | `26456` | Water Supply Engineering | Theory & Practical | CT | `books/26456-water-supply-engineering/` |
| [ ] Pending | `#092` | `26457` | Hydraulics | Theory & Practical | CT, AT | `books/26457-hydraulics/` |

#### 6th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#093` | `26461` | Design of Structure-I | Theory & Practical | CT | `books/26461-design-of-structure-i/` |
| [ ] Pending | `#094` | `26462` | Transportation Engineering-I | Theory & Practical | CT | `books/26462-transportation-engineering-i/` |
| [ ] Pending | `#095` | `26463` | Water Resources Engineering | Theory & Practical | CT | `books/26463-water-resources-engineering/` |
| [ ] Pending | `#096` | `26464` | Advance Surveying | Theory & Practical | CT, AT | `books/26464-advance-surveying/` |
| [ ] Pending | `#097` | `26465` | Steel Structures | Theory & Practical | CT | `books/26465-steel-structures/` |

#### 7th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#098` | `26472` | Sanitary Engineering | Theory & Practical | CT | `books/26472-sanitary-engineering/` |
| [ ] Pending | `#099` | `26473` | Transportation Engineering-II | Theory & Practical | CT | `books/26473-transportation-engineering-ii/` |
| [ ] Pending | `#100` | `26474` | Design of Structure-II | Theory & Practical | CT | `books/26474-design-of-structure-ii/` |
| [ ] Pending | `#101` | `26475` | Estimating & Costing-II | Theory & Practical | CT | `books/26475-estimating-and-costing-ii/` |
| [ ] Pending | `#102` | `28871` | Construction Management & Documentation | Theory & Practical | CT | `books/28871-construction-management-and-documentation/` |

### Phase 5: Mechanical Technology (Code: 70) (25 books -- 0 done)

#### 1st Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#103` | `27012` | Machine Shop Practice-I | Theory & Practical | MT, PT, RAC, AMT | `books/27012-machine-shop-practice-i/` |

#### 2nd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#104` | `27021` | Mechanical Engineering Drawing | Theory & Practical | MT, RAC | `books/27021-mechanical-engineering-drawing/` |

#### 3rd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#105` | `27031` | Mechanical Engineering Materials | Theory | MT, RAC, AMT | `books/27031-mechanical-engineering-materials/` |
| [ ] Pending | `#106` | `27032` | Machine Shop Practice-II | Theory & Practical | MT | `books/27032-machine-shop-practice-ii/` |
| [ ] Pending | `#107` | `27231` | RAC Cycles & Components | Theory & Practical | MT, PT, RAC | `books/27231-rac-cycles-and-components/` |

#### 4th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#108` | `27041` | Engineering Mechanics | Theory & Practical | MT, PT, RAC, AMT | `books/27041-engineering-mechanics/` |
| [ ] Pending | `#109` | `27042` | Machine Shop Practice-III | Theory & Practical | MT | `books/27042-machine-shop-practice-iii/` |
| [ ] Pending | `#110` | `27043` | Metallurgy | Theory & Practical | MT, PT, RAC, AMT | `books/27043-metallurgy/` |
| [ ] Pending | `#111` | `27131` | Engineering Thermodynamics | Theory & Practical | MT, PT, RAC, AMT | `books/27131-engineering-thermodynamics/` |

#### 5th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#112` | `27051` | Fluid Mechanics & Machineries | Theory & Practical | MT, PT, RAC, AMT | `books/27051-fluid-mechanics-and-machineries/` |
| [ ] Pending | `#113` | `27052` | Mechanical Estimating & Costing | Theory & Practical | MT, RAC, AMT | `books/27052-mechanical-estimating-and-costing/` |
| [ ] Pending | `#114` | `27053` | Advanced Welding-I | Theory & Practical | MT, PT, AMT | `books/27053-advanced-welding-i/` |
| [ ] Pending | `#115` | `27054` | Foundry & Pattern Making | Theory & Practical | MT, AMT | `books/27054-foundry-and-pattern-making/` |
| [ ] Pending | `#116` | `27055` | Manufacturing Process | Theory & Practical | MT, RAC, AMT | `books/27055-manufacturing-process/` |

#### 6th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#117` | `26211` | Automobile Fundamentals | Theory & Practical | MT, RAC, AMT | `books/26211-automobile-fundamentals/` |
| [ ] Pending | `#118` | `27061` | Strength of Materials | Theory & Practical | MT, PT, RAC, AMT | `books/27061-strength-of-materials/` |
| [ ] Pending | `#119` | `27062` | Mechanical Measurement & Metrology | Theory & Practical | MT, PT, AMT | `books/27062-mechanical-measurement-and-metrology/` |
| [ ] Pending | `#120` | `27063` | CAD & CAM | Theory & Practical | MT, RAC | `books/27063-cad-and-cam/` |
| [ ] Pending | `#121` | `27064` | Advanced Welding-II | Theory & Practical | MT | `books/27064-advanced-welding-ii/` |
| [ ] Pending | `#122` | `27065` | Plant Engineering & Maintenance | Theory & Practical | MT, PT, RAC | `books/27065-plant-engineering-and-maintenance/` |

#### 7th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#123` | `27071` | Design of Machine Elements | Theory & Practical | MT, PT, AMT | `books/27071-design-of-machine-elements/` |
| [ ] Pending | `#124` | `27072` | Tool Design | Theory & Practical | MT | `books/27072-tool-design/` |
| [ ] Pending | `#125` | `27073` | Heat Treatment of Metal | Theory & Practical | MT, PT | `books/27073-heat-treatment-of-metal/` |
| [ ] Pending | `#126` | `27075` | Production Planning & Control | Theory & Practical | MT, RAC | `books/27075-production-planning-and-control/` |
| [ ] Pending | `#127` | `29231` | Mechatronics & PLC | Theory & Practical | MT, RAC, AMT | `books/29231-mechatronics-and-plc/` |

### Phase 6: Power Technology (Code: 71) (12 books -- 0 done)

#### 1st Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#128` | `27111` | Power Engineering Fundamentals | Theory & Practical | PT | `books/27111-power-engineering-fundamentals/` |

#### 2nd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#129` | `27121` | Power Equipment Management & Safety | Theory & Practical | PT | `books/27121-power-equipment-management-and-safety/` |

#### 4th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#130` | `26262` | Suspension, Brake, Steering & Transmission System of Vehicle | Theory & Practical | PT, AMT | `books/26262-suspension-brake-steering-and-transmission/` |
| [ ] Pending | `#131` | `27141` | IC Engine Details | Theory & Practical | PT | `books/27141-ic-engine-details/` |
| [ ] Pending | `#132` | `27142` | Fuels & Lubricants | Theory & Practical | PT, AMT | `books/27142-fuels-and-lubricants/` |

#### 5th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#133` | `26241` | Automotive Body Building | Theory & Practical | PT, AMT | `books/26241-automotive-body-building/` |
| [ ] Pending | `#134` | `27151` | Automotive Electricity, Electronics & Automation | Theory & Practical | PT | `books/27151-automotive-electricity-electronics-automation/` |
| [ ] Pending | `#135` | `27152` | Power Plant Engineering | Theory & Practical | PT | `books/27152-power-plant-engineering/` |

#### 6th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#136` | `26764` | Transmission & Distribution of Electrical Power | Theory & Practical | PT | `books/26764-transmission-and-distribution-of-power/` |
| [ ] Pending | `#137` | `27161` | Engine Overhauling, Inspection & Testing | Theory & Practical | PT | `books/27161-engine-overhauling-inspection-and-testing/` |

#### 7th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#138` | `27171` | Service Station Operation, Estimating & Vehicle Driving | Theory & Practical | PT | `books/27171-service-station-operation-and-vehicle-driving/` |
| [ ] Pending | `#139` | `27172` | Hybrid & Electric Vehicle | Theory & Practical | PT | `books/27172-hybrid-and-electric-vehicle/` |

### Phase 7: Architecture Technology (Code: 61) (18 books -- 0 done)

#### 1st Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#140` | `26111` | Creativity & Concept Development | Theory & Practical | AT | `books/26111-creativity-and-concept-development/` |

#### 2nd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#141` | `26121` | Architectural Design-I | Theory & Practical | AT | `books/26121-architectural-design-i/` |

#### 3rd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#142` | `26131` | Architectural Design-II | Theory & Practical | AT | `books/26131-architectural-design-ii/` |
| [ ] Pending | `#143` | `26134` | Climatology | Theory | AT | `books/26134-climatology/` |

#### 4th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#144` | `26141` | Architectural Design-III | Theory & Practical | AT | `books/26141-architectural-design-iii/` |
| [ ] Pending | `#145` | `26142` | History of Architecture-I | Theory | AT | `books/26142-history-of-architecture-i/` |
| [ ] Pending | `#146` | `26434` | Basic Construction Process | Theory & Practical | AT | `books/26434-basic-construction-process/` |
| [ ] Pending | `#147` | `26447` | Basic Estimating & Costing | Theory & Practical | AT | `books/26447-basic-estimating-and-costing/` |

#### 5th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#148` | `26151` | Architectural Design-IV | Theory & Practical | AT | `books/26151-architectural-design-iv/` |
| [ ] Pending | `#149` | `26152` | History of Architecture-II | Theory | AT | `books/26152-history-of-architecture-ii/` |

#### 6th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#150` | `26161` | Architectural Design-V | Theory & Practical | AT | `books/26161-architectural-design-v/` |
| [ ] Pending | `#151` | `26163` | Landscape Design | Theory & Practical | AT | `books/26163-landscape-design/` |
| [ ] Pending | `#152` | `26164` | Modern Architecture | Theory | AT | `books/26164-modern-architecture/` |
| [ ] Pending | `#153` | `26165` | Interior Design-I | Theory & Practical | AT | `books/26165-interior-design-i/` |

#### 7th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#154` | `26173` | Urban Planning | Theory & Practical | AT | `books/26173-urban-planning/` |
| [ ] Pending | `#155` | `26174` | Professional Practice | Theory | AT | `books/26174-professional-practice/` |
| [ ] Pending | `#156` | `26175` | Interior Design-II | Theory & Practical | AT | `books/26175-interior-design-ii/` |
| [ ] Pending | `#157` | `26435` | Fundamental Surveying | Theory & Practical | AT | `books/26435-fundamental-surveying/` |

### Phase 8: Refrigeration & Air-Conditioning / RAC Technology (Code: 72) (10 books -- 0 done)

#### 1st Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#158` | `27211` | RAC Fundamentals | Theory & Practical | RAC | `books/27211-rac-fundamentals/` |

#### 4th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#159` | `27241` | Circuits & Electrical Machine in RAC | Theory & Practical | RAC | `books/27241-circuits-and-electrical-machine-in-rac/` |
| [ ] Pending | `#160` | `27242` | Transport RAC | Theory & Practical | RAC | `books/27242-transport-rac/` |

#### 5th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#161` | `27251` | Heating, Ventilation & Air-Conditioning (HVAC) | Theory & Practical | RAC | `books/27251-heating-ventilation-and-air-conditioning/` |
| [ ] Pending | `#162` | `27252` | Commercial & Industrial RAC | Theory & Practical | RAC | `books/27252-commercial-and-industrial-rac/` |

#### 6th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#163` | `27261` | Cooling & Heating Load Calculation | Theory & Practical | RAC | `books/27261-cooling-and-heating-load-calculation/` |
| [ ] Pending | `#164` | `27262` | RAC Plant Installation, Maintenance & Operation | Theory & Practical | RAC | `books/27262-rac-plant-installation-maintenance-and-operation/` |

#### 7th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#165` | `27271` | RAC System Analysis | Theory & Practical | RAC | `books/27271-rac-system-analysis/` |
| [ ] Pending | `#166` | `27273` | Advance RAC | Theory & Practical | RAC | `books/27273-advance-rac/` |
| [ ] Pending | `#167` | `27274` | RAC for Food Preservation | Theory & Practical | RAC | `books/27274-rac-for-food-preservation/` |

### Phase 9: Automobile Technology (Code: 62) (9 books -- 0 done)

#### 2nd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#168` | `26221` | Automotive Engine System-I | Theory & Practical | AMT | `books/26221-automotive-engine-system-i/` |

#### 3rd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#169` | `26231` | Automotive Engine System-II | Theory & Practical | AMT | `books/26231-automotive-engine-system-ii/` |

#### 5th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#170` | `26251` | Automobile Air-Conditioning | Theory & Practical | AMT | `books/26251-automobile-air-conditioning/` |
| [ ] Pending | `#171` | `26252` | Advance Automotive Mechanisms & Vehicle Driving | Theory & Practical | AMT | `books/26252-advance-automotive-mechanisms-and-driving/` |

#### 6th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#172` | `26261` | Engine Overhauling & Inspection | Theory & Practical | AMT | `books/26261-engine-overhauling-and-inspection/` |
| [ ] Pending | `#173` | `26263` | Specialized Vehicles, Two & Three Wheelers | Theory & Practical | AMT | `books/26263-specialized-vehicles-two-and-three-wheelers/` |

#### 7th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#174` | `26271` | Automotive Electrical, Electronics & Automation | Theory & Practical | AMT | `books/26271-automotive-electrical-electronics-and-automation/` |
| [ ] Pending | `#175` | `26272` | Automotive Testing & Emission Control | Theory & Practical | AMT | `books/26272-automotive-testing-and-emission-control/` |
| [ ] Pending | `#176` | `26273` | Shop Equipment, Service Station Operation & Workshop Practice | Theory & Practical | AMT | `books/26273-shop-equipment-and-service-station-operation/` |

### Phase 10: Textile Engineering -- Yarn Manufacturing Track (Code: 11) (28 books -- 0 done)

#### 1st Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#177` | `21111` | General Textile Processing-I | Theory & Practical | TXT | `books/21111-general-textile-processing-i/` |
| [ ] Pending | `#178` | `25914` | Chemistry-I | Theory & Practical | TXT | `books/25914-chemistry-i/` |

#### 2nd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#179` | `21121` | General Textile Processing-II | Theory & Practical | TXT | `books/21121-general-textile-processing-ii/` |
| [ ] Pending | `#180` | `25924` | Chemistry-II | Theory & Practical | TXT | `books/25924-chemistry-ii/` |

#### 3rd Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#181` | `21131` | Natural Textile Fibre | Theory | TXT | `books/21131-natural-textile-fibre/` |
| [ ] Pending | `#182` | `21132` | Yarn Manufacturing-I | Theory & Practical | TXT | `books/21132-yarn-manufacturing-i/` |
| [ ] Pending | `#183` | `21231` | Fabric Manufacturing-I | Theory & Practical | TXT | `books/21231-fabric-manufacturing-i/` |
| [ ] Pending | `#184` | `25915` | Statistics | Theory | TXT | `books/25915-statistics/` |

#### 4th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#185` | `21141` | Man-Made Fibre & Filament | Theory | TXT | `books/21141-man-made-fibre-and-filament/` |
| [ ] Pending | `#186` | `21142` | Yarn Manufacturing-II | Theory & Practical | TXT | `books/21142-yarn-manufacturing-ii/` |
| [ ] Pending | `#187` | `21241` | Fabric Manufacturing-II | Theory & Practical | TXT | `books/21241-fabric-manufacturing-ii/` |
| [ ] Pending | `#188` | `21341` | Wet Processing-I | Theory & Practical | TXT | `books/21341-wet-processing-i/` |
| [ ] Pending | `#189` | `21342` | Sustainability in Textile Industry | Theory | TXT | `books/21342-sustainability-in-textile-industry/` |
| [ ] Pending | `#190` | `21441` | Apparel Manufacturing-I | Theory & Practical | TXT | `books/21441-apparel-manufacturing-i/` |

#### 5th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#191` | `21151` | Textile Testing & Quality Control-I | Theory & Practical | TXT | `books/21151-textile-testing-and-quality-control-i/` |
| [ ] Pending | `#192` | `21251` | Fabric Structure & Design | Theory & Practical | TXT | `books/21251-fabric-structure-and-design/` |
| [ ] Pending | `#193` | `21351` | Wet Processing-II | Theory & Practical | TXT | `books/21351-wet-processing-ii/` |
| [ ] Pending | `#194` | `21451` | Apparel Manufacturing-II | Theory & Practical | TXT | `books/21451-apparel-manufacturing-ii/` |
| [ ] Pending | `#195` | `21452` | Compliance in Textile Industry | Theory | TXT | `books/21452-compliance-in-textile-industry/` |
| [ ] Pending | `#196` | `21861` | General Maintenance & Utility Service | Theory & Practical | TXT | `books/21861-general-maintenance-and-utility-service/` |

#### 6th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#197` | `21161` | Advanced Yarn Manufacturing-I | Theory & Practical | TXT | `books/21161-advanced-yarn-manufacturing-i/` |
| [ ] Pending | `#198` | `21162` | Spinning Process Control | Theory & Practical | TXT | `books/21162-spinning-process-control/` |
| [ ] Pending | `#199` | `21163` | Textile Calculation | Theory | TXT | `books/21163-textile-calculation/` |
| [ ] Pending | `#200` | `21164` | Application of Computer in Textile Manufacturing | Theory & Practical | TXT | `books/21164-application-of-computer-in-textile-manufacturing/` |

#### 7th Semester
| Status | Seq | Code | Subject Name | Type | Shared Across | Target Folder |
| :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| [ ] Pending | `#201` | `21171` | Advanced Yarn Manufacturing-II | Theory & Practical | TXT | `books/21171-advanced-yarn-manufacturing-ii/` |
| [ ] Pending | `#202` | `21172` | Special Yarn Production | Theory & Practical | TXT | `books/21172-special-yarn-production/` |
| [ ] Pending | `#203` | `21173` | Production Planning & Control (Textile) | Theory | TXT | `books/21173-production-planning-and-control/` |
| [ ] Pending | `#204` | `21174` | Textile Waste Recycling | Theory & Practical | TXT | `books/21174-textile-waste-recycling/` |

---

## 5. Skipped Practical-Only Subjects (43 Unique Codes)

These subjects have **no written theory board exam** (`Type: Practical` or `Practical / Training`) and are intentionally excluded from the sequential textbook queue:

| Code | Subject Name | Type | Technologies |
| :---: | :--- | :--- | :--- |
| `21011` | Engineering Drawing | Practical | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT |
| `28511` | Computer Office Application | Practical | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT |
| `25812` | Physical Education & Life Skills Development | Practical | CST, ET, ENT, CT, MT, PT, AT, RAC, AMT, TXT |
| `28522` | Computer Graphics Design-I | Practical | CST |
| `28532` | Computer Graphics Design-II | Practical | CST |
| `28556` | Project Work-I | Practical | CST |
| `28566` | Web Development Project | Practical | CST |
| `28574` | Apps Development Project | Practical | CST |
| `28576` | Project Work-II | Practical | CST |
| `28581` | Industrial Attachment | Practical / Training | CST |
| `26722` | Electrical Engineering Drawing | Practical | ET |
| `26743` | Electrical Engineering Project-I | Practical | ET |
| `26754` | Electrical Engineering Project-II | Practical | ET |
| `26774` | Electrical Engineering Project-III | Practical | ET |
| `26781` | Industrial Attachment | Practical / Training | ET |
| `26874` | Electronic Project | Practical | ENT |
| `26881` | Industrial Attachment | Practical / Training | ENT |
| `26421` | Civil Engineering Drawing | Practical | CT |
| `27011` | Basic Workshop Practice | Practical | CT, MT, PT, RAC, AMT, TXT |
| `26444` | Civil CAD-I | Practical | CT |
| `26454` | Civil CAD-II | Practical | CT |
| `26471` | Civil Engineering Project | Practical | CT |
| `26481` | Industrial Attachment | Practical / Training | CT |
| `27074` | Mechanical Engineering Project | Practical | MT |
| `27081` | Industrial Attachment | Practical / Training | MT |
| `27173` | Power Engineering Project | Practical | PT |
| `27181` | Industrial Attachment | Practical / Training | PT |
| `26132` | Architectural Graphics | Practical | AT |
| `26133` | Working Drawing-I | Practical | AT |
| `26135` | Computer Aided Drawing-I | Practical | AT |
| `26143` | Working Drawing-II | Practical | AT |
| `26144` | Computer Aided Drawing-II | Practical | AT |
| `26153` | Model Making | Practical | AT |
| `26154` | Presentation & Visual Technique | Practical | AT |
| `26162` | Computer Rendering & Animation-I | Practical | AT |
| `26171` | Architectural Project | Practical | AT |
| `26172` | Computer Rendering & Animation-II | Practical | AT |
| `26181` | Industrial Attachment | Practical / Training | AT |
| `27272` | RAC Project | Practical | RAC |
| `27281` | Industrial Attachment | Practical / Training | RAC |
| `26274` | Automobile Engineering Project | Practical | AMT |
| `26281` | Industrial Attachment | Practical / Training | AMT |
| `21181` | Industrial Attachment | Practical / Training | TXT |
