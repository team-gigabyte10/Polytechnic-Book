# Bangladesh Polytechnic Curriculum Catalog — BTEB Probidhan-2022

Official reference catalog of **Departments**, **Technologies**, **Semesters (1st–8th)**, and **Subject Lists** under the **Bangladesh Technical Education Board (BTEB)** active **Probidhan-2022** (4-Year Diploma-in-Engineering & Diploma-in-Textile Engineering curriculum).

Designed for both human reference and direct ingestion into the PolyBook Android app (`AcademicTaxonomyEntity` in Room DB and `taxonomy/` in Cloud Firestore).

---

## Table of Contents

1. [Probidhan-2022 Subject Code Guide](#1-probidhan-2022-subject-code-guide)
2. [Master Department & Technology Directory](#2-master-department--technology-directory)
3. [Semester Structure (1st–8th Semester)](#3-semester-structure-1st8th-semester)
4. [Common Non-Tech & Basic Science Subjects](#4-common-non-tech--basic-science-subjects)
5. [Technology-Wise & Semester-Wise Subject Lists](#5-technology-wise--semester-wise-subject-lists)
   - [5.1 Computer Science & Technology (Code: 85)](#51-computer-science--technology-code-85)
   - [5.2 Electrical Technology (Code: 67)](#52-electrical-technology-code-67)
   - [5.3 Electronics Technology (Code: 68)](#53-electronics-technology-code-68)
   - [5.4 Civil Technology (Code: 64)](#54-civil-technology-code-64)
   - [5.5 Mechanical Technology (Code: 70)](#55-mechanical-technology-code-70)
   - [5.6 Power Technology (Code: 71)](#56-power-technology-code-71)
   - [5.7 Architecture Technology (Code: 61)](#57-architecture-technology-code-61)
   - [5.8 Refrigeration & Air-Conditioning / RAC Technology (Code: 72)](#58-refrigeration--air-conditioning--rac-technology-code-72)
   - [5.9 Automobile Technology (Code: 62)](#59-automobile-technology-code-62)
   - [5.10 Textile Engineering — Yarn Manufacturing Track (Code: 11)](#510-textile-engineering--yarn-manufacturing-track-code-11)
6. [PolyBook App Mapping & Sync Notes](#6-polybook-app-mapping--sync-notes)

---

## 1. Probidhan-2022 Subject Code Guide

Under **BTEB Probidhan-2022**, every subject uses a **5-digit code** (`2TTSS`):

| Digit Position | Meaning | Example (`28542`) |
| :--- | :--- | :--- |
| **1st digit (`2`)** | Probidhan-2022 curriculum series (replaces `6` from Probidhan-2016) | `2` → Probidhan-2022 |
| **2nd–3rd digits (`TT`)** | Technology or Related Subject Group code (`85` CST, `67` Electrical, `59` Math/Physics/Chemistry, `57` Language, `58` Management/Humanities) | `85` → Computer Science & Technology |
| **4th digit (`S`)** | Semester number (`1` to `8`) | `4` → 4th Semester |
| **5th digit (`N`)** | Subject serial number within that semester | `2` → 2nd CST subject in 4th Semester (`Data Structure & Algorithm`) |

---

## 2. Master Department & Technology Directory

Grouped by the PolyBook `Department -> Technology` filter hierarchy.

### A. Engineering (`Department: Engineering`)

| BTEB Tech Code | Technology Name | Short Code | Subject List Status |
| :---: | :--- | :---: | :--- |
| `85` | Computer Science & Technology | CST | Full 1st–8th Semester (Section 5.1) |
| `67` | Electrical Technology | ET | Full 1st–8th Semester (Section 5.2) |
| `68` | Electronics Technology | ENT | Full 1st–8th Semester (Section 5.3) |
| `64` | Civil Technology | CT | Full 1st–8th Semester (Section 5.4) |
| `70` | Mechanical Technology | MT | Full 1st–8th Semester (Section 5.5) |
| `71` | Power Technology | PT | Full 1st–8th Semester (Section 5.6) |
| `61` | Architecture Technology | AT | Full 1st–8th Semester (Section 5.7) |
| `72` | Refrigeration & Air-Conditioning Technology | RAC | Full 1st–8th Semester (Section 5.8) |
| `62` | Automobile Technology | AMT | Full 1st–8th Semester (Section 5.9) |
| `63` | Chemical Technology | CHT | Directory Entry (Expandable) |
| `69` | Food Technology | FT | Directory Entry (Expandable) |
| `86` | Electromedical Technology | EMT | Directory Entry (Expandable) |
| `90` | Environmental Technology | ENVT | Directory Entry (Expandable) |
| `92` | Mechatronics Technology | MCT | Directory Entry (Expandable) |
| `94` | Telecommunication Technology | TCT | Directory Entry (Expandable) |

### B. Textile & Apparel (`Department: Textile & Apparel`)

| BTEB Tech Code | Technology Name | Short Code | Subject List Status |
| :---: | :--- | :---: | :--- |
| `11` | Textile Engineering (Yarn Manufacturing) | YM | Full 1st–8th Semester (Section 5.10) |
| `12` | Fabric Manufacturing Technology | FM | Shares 1st–3rd Sem Core (Expandable) |
| `13` | Wet Processing Technology | WP | Shares 1st–3rd Sem Core (Expandable) |
| `14` | Apparel Manufacturing Technology | AM | Shares 1st–3rd Sem Core (Expandable) |
| `15` | Jute Product Manufacturing Technology | JPM | Directory Entry (Expandable) |
| `16` | Fashion Design Technology | FD | Directory Entry (Expandable) |
| `17` | Merchandising & Marketing Technology | MM | Directory Entry (Expandable) |

---

## 3. Semester Structure (1st–8th Semester)

| Semester | Academic Focus | Typical Load |
| :--- | :--- | :--- |
| `1st Semester` | Foundation Science, Languages, Engineering Drawing & Introductory Core | 7–8 subjects (~19–23 credits) |
| `2nd Semester` | Foundation II, Basic Electricity/Electronics/Workshop & Core I | 7–8 subjects (~20–23 credits) |
| `3rd Semester` | Mathematics-III, Physics-II & Core Departmental Fundamentals | 6–8 subjects (~18–23 credits) |
| `4th Semester` | Intermediate Departmental Core, Labs & Allied Engineering | 7–8 subjects (~19–21 credits) |
| `5th Semester` | Core Systems, Design, Lab Instrumentation & Management | 6–8 subjects (~19–22 credits) |
| `6th Semester` | Advanced Engineering Systems, CAD/Networks/Machines & Projects | 6–8 subjects (~19–22 credits) |
| `7th Semester` | Specialization Electives, Capstone Project & Entrepreneurship | 6–8 subjects (~18–22 credits) |
| `8th Semester` | Full-Time Industrial Attachment & Practical Evaluation | 1 placement (8–12 credits) |

---

## 4. Common Non-Tech & Basic Science Subjects

Shared across Diploma-in-Engineering and Diploma-in-Textile technologies under Probidhan-2022:

| Subject Code | Subject Name | Group | Type |
| :---: | :--- | :--- | :--- |
| `21011` | Engineering Drawing | General Engineering | Practical |
| `25711` | Bangla-I | Language (`57`) | Theory |
| `25712` | English-I | Language (`57`) | Theory |
| `25721` | Bangla-II | Language (`57`) | Theory |
| `25722` | English-II | Language (`57`) | Theory |
| `25811` | Social Science | Humanities (`58`) | Theory |
| `25812` | Physical Education & Life Skills Development | Life Skills (`58`) | Practical |
| `25831` | Business Communication | Management (`58`) | Theory |
| `25841` | Accounting | Management (`58`) | Theory |
| `25851` | Principles of Marketing | Management (`58`) | Theory |
| `25852` | Industrial Management | Management (`58`) | Theory |
| `25853` | Innovation & Entrepreneurship | Management (`58`) | Theory |
| `25911` | Mathematics-I | Basic Science (`59`) | Theory & Practical |
| `25912` | Physics-I | Basic Science (`59`) | Theory & Practical |
| `25913` | Chemistry | Basic Science (`59`) | Theory & Practical |
| `25921` | Mathematics-II | Basic Science (`59`) | Theory & Practical |
| `25922` | Physics-II | Basic Science (`59`) | Theory & Practical |
| `25931` | Mathematics-III | Basic Science (`59`) | Theory & Practical |
| `29041` | Environmental Studies | Environmental (`90`) | Theory & Practical |

---

## 5. Technology-Wise & Semester-Wise Subject Lists

### 5.1 Computer Science & Technology (Code: 85)

- **Department**: `Engineering`
- **Technology**: `Computer Science & Technology`

#### 1st Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21011` | Engineering Drawing | Related | Practical |
| `25711` | Bangla-I | Non-Tech | Theory |
| `25712` | English-I | Non-Tech | Theory |
| `25911` | Mathematics-I | Related | Theory & Practical |
| `25912` | Physics-I | Related | Theory & Practical |
| `26711` | Basic Electricity | Related | Theory & Practical |
| `28511` | Computer Office Application | Core | Practical |

#### 2nd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25721` | Bangla-II | Non-Tech | Theory |
| `25722` | English-II | Non-Tech | Theory |
| `25812` | Physical Education & Life Skills Development | Non-Tech | Practical |
| `25913` | Chemistry | Related | Theory & Practical |
| `25921` | Mathematics-II | Related | Theory & Practical |
| `26811` | Basic Electronics | Related | Theory & Practical |
| `28521` | Python Programming | Core | Theory & Practical |
| `28522` | Computer Graphics Design-I | Core | Practical |

#### 3rd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25811` | Social Science | Non-Tech | Theory |
| `25922` | Physics-II | Related | Theory & Practical |
| `25931` | Mathematics-III | Related | Theory & Practical |
| `26831` | Digital Electronics-I | Related | Theory & Practical |
| `28531` | Application Development Using Python | Core | Theory & Practical |
| `28532` | Computer Graphics Design-II | Core | Practical |
| `28533` | IT Support Services | Core | Theory & Practical |

#### 4th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25831` | Business Communication | Non-Tech | Theory |
| `26841` | Digital Electronics-II | Related | Theory & Practical |
| `28541` | Java Programming | Core | Theory & Practical |
| `28542` | Data Structure & Algorithm | Core | Theory & Practical |
| `28543` | Computer Peripherals & Interfacing | Core | Theory & Practical |
| `28544` | Web Design & Development-I | Core | Theory & Practical |
| `29041` | Environmental Studies | Related | Theory & Practical |

#### 5th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25841` | Accounting | Non-Tech | Theory |
| `28551` | Application Development Using Java | Core | Theory & Practical |
| `28552` | Web Design & Development-II | Core | Theory & Practical |
| `28553` | Computer Architecture & Microprocessor | Core | Theory & Practical |
| `28554` | Data Communication | Core | Theory & Practical |
| `28555` | Operating System | Core | Theory & Practical |
| `28556` | Project Work-I | Core | Practical |

#### 6th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25851` | Principles of Marketing | Non-Tech | Theory |
| `25852` | Industrial Management | Non-Tech | Theory |
| `28561` | Database Management System | Core | Theory & Practical |
| `28562` | Computer Networking | Core | Theory & Practical |
| `28563` | Sensor & IoT System | Core | Theory & Practical |
| `28564` | Microcontroller Based System Design & Development | Core | Theory & Practical |
| `28565` | Surveillance Security System | Core | Theory & Practical |
| `28566` | Web Development Project | Core | Practical |

#### 7th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25853` | Innovation & Entrepreneurship | Non-Tech | Theory |
| `28571` | Digital Marketing Technique | Core | Theory & Practical |
| `28572` | Network Administration & Services | Core | Theory & Practical |
| `28573` | Cyber Security & Ethics | Core | Theory & Practical |
| `28574` | Apps Development Project | Core | Practical |
| `28575` | Multimedia & Animation | Core | Theory & Practical |
| `28576` | Project Work-II | Core | Practical |

#### 8th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `28581` | Industrial Attachment | Core | Practical / Training |

---

### 5.2 Electrical Technology (Code: 67)

- **Department**: `Engineering`
- **Technology**: `Electrical Technology`

#### 1st Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21011` | Engineering Drawing | Related | Practical |
| `25711` | Bangla-I | Non-Tech | Theory |
| `25712` | English-I | Non-Tech | Theory |
| `25812` | Physical Education & Life Skills Development | Non-Tech | Practical |
| `25911` | Mathematics-I | Related | Theory & Practical |
| `25912` | Physics-I | Related | Theory & Practical |
| `26711` | Basic Electricity | Core | Theory & Practical |
| `26712` | Electrical Engineering Materials | Core | Theory |

#### 2nd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25721` | Bangla-II | Non-Tech | Theory |
| `25722` | English-II | Non-Tech | Theory |
| `25921` | Mathematics-II | Related | Theory & Practical |
| `25922` | Physics-II | Related | Theory & Practical |
| `26721` | Electrical Circuits-I | Core | Theory & Practical |
| `26722` | Electrical Engineering Drawing | Core | Practical |
| `26811` | Basic Electronics | Related | Theory & Practical |

#### 3rd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25913` | Chemistry | Related | Theory & Practical |
| `25931` | Mathematics-III | Related | Theory & Practical |
| `26731` | Electrical Circuits-II | Core | Theory & Practical |
| `26732` | Electrical Appliances | Core | Theory & Practical |
| `26833` | Industrial Electronics | Related | Theory & Practical |
| `28511` | Computer Office Application | Related | Practical |

#### 4th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25811` | Social Science | Non-Tech | Theory |
| `25841` | Accounting | Non-Tech | Theory |
| `26741` | Electrical Installation, Planning & Estimating | Core | Theory & Practical |
| `26742` | DC Machine | Core | Theory & Practical |
| `26743` | Electrical Engineering Project-I | Core | Practical |
| `26845` | Digital Electronics | Related | Theory & Practical |
| `27044` | Applied Mechanics | Related | Theory & Practical |

#### 5th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25851` | Principles of Marketing | Non-Tech | Theory |
| `25852` | Industrial Management | Non-Tech | Theory |
| `26751` | Generation of Electrical Power | Core | Theory & Practical |
| `26752` | Electrical & Electronic Measurements-I | Core | Theory & Practical |
| `26753` | Testing & Maintenance of Electrical Equipments | Core | Theory & Practical |
| `26754` | Electrical Engineering Project-II | Core | Practical |
| `26853` | Microprocessor & Microcontroller | Related | Theory & Practical |

#### 6th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `26761` | AC Machine-I | Core | Theory & Practical |
| `26762` | Transmission & Distribution of Electrical Power-I | Core | Theory & Practical |
| `26763` | Electrical & Electronic Measurements-II | Core | Theory & Practical |
| `26842` | Communication Engineering | Related | Theory & Practical |
| `28567` | Programming in C | Related | Theory & Practical |
| `29041` | Environmental Studies | Related | Theory & Practical |

#### 7th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25831` | Business Communication | Non-Tech | Theory |
| `25853` | Innovation & Entrepreneurship | Non-Tech | Theory |
| `26771` | AC Machine-II | Core | Theory & Practical |
| `26772` | Transmission & Distribution of Electrical Power-II | Core | Theory & Practical |
| `26773` | Switchgear & Protection | Core | Theory & Practical |
| `26774` | Electrical Engineering Project-III | Core | Practical |
| `26875` | Automation Engineering & PLC | Related | Theory & Practical |

#### 8th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `26781` | Industrial Attachment | Core | Practical / Training |

---

### 5.3 Electronics Technology (Code: 68)

- **Department**: `Engineering`
- **Technology**: `Electronics Technology`

#### 1st Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21011` | Engineering Drawing | Related | Practical |
| `25711` | Bangla-I | Non-Tech | Theory |
| `25712` | English-I | Non-Tech | Theory |
| `25911` | Mathematics-I | Related | Theory & Practical |
| `25912` | Physics-I | Related | Theory & Practical |
| `26711` | Basic Electricity | Related | Theory & Practical |
| `26811` | Basic Electronics | Core | Theory & Practical |

#### 2nd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25721` | Bangla-II | Non-Tech | Theory |
| `25722` | English-II | Non-Tech | Theory |
| `25811` | Social Science | Non-Tech | Theory |
| `25812` | Physical Education & Life Skills Development | Non-Tech | Practical |
| `25913` | Chemistry | Related | Theory & Practical |
| `25921` | Mathematics-II | Related | Theory & Practical |
| `26721` | Electrical Circuits-I | Related | Theory & Practical |
| `26821` | Electronic Devices & Circuits | Core | Theory & Practical |

#### 3rd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25922` | Physics-II | Related | Theory & Practical |
| `25931` | Mathematics-III | Related | Theory & Practical |
| `26731` | Electrical Circuits-II | Related | Theory & Practical |
| `26831` | Digital Electronics-I | Core | Theory & Practical |
| `26832` | Power Electronics | Core | Theory & Practical |
| `28511` | Computer Office Application | Related | Practical |

#### 4th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25841` | Accounting | Non-Tech | Theory |
| `26741` | Electrical Installation, Planning & Estimating | Related | Theory & Practical |
| `26742` | DC Machine | Related | Theory & Practical |
| `26841` | Digital Electronics-II | Core | Theory & Practical |
| `26842` | Communication Engineering | Core | Theory & Practical |
| `26843` | Networks, Filters & Transmission Lines | Core | Theory & Practical |
| `26844` | Electronic Servicing | Core | Theory & Practical |

#### 5th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25851` | Principles of Marketing | Non-Tech | Theory |
| `25852` | Industrial Management | Non-Tech | Theory |
| `26751` | Generation of Electrical Power | Related | Theory & Practical |
| `26752` | Electrical & Electronic Measurements-I | Related | Theory & Practical |
| `26851` | Television Engineering | Core | Theory & Practical |
| `26852` | Electronic Appliances | Core | Theory & Practical |
| `28567` | Programming in C | Related | Theory & Practical |
| `28654` | Bio-Medical Instruments | Related | Theory & Practical |

#### 6th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `26761` | AC Machine-I | Related | Theory & Practical |
| `26763` | Electrical & Electronic Measurements-II | Related | Theory & Practical |
| `26861` | TV Studio & Broadcasting | Core | Theory & Practical |
| `26862` | Microcontroller & Embedded System | Core | Theory & Practical |
| `26863` | PCB Design & Prototyping | Core | Theory & Practical |
| `29041` | Environmental Studies | Related | Theory & Practical |

#### 7th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25831` | Business Communication | Non-Tech | Theory |
| `25853` | Innovation & Entrepreneurship | Non-Tech | Theory |
| `26771` | AC Machine-II | Related | Theory & Practical |
| `26772` | Transmission & Distribution of Electrical Power-II | Related | Theory & Practical |
| `26871` | Microwave, Radar & Navigation Aids | Core | Theory & Practical |
| `26872` | Industrial Automation & PLC | Core | Theory & Practical |
| `26873` | Control System & Robotics | Core | Theory & Practical |
| `26874` | Electronic Project | Core | Practical |

#### 8th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `26881` | Industrial Attachment | Core | Practical / Training |

---

### 5.4 Civil Technology (Code: 64)

- **Department**: `Engineering`
- **Technology**: `Civil Technology`

#### 1st Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21011` | Engineering Drawing | Related | Practical |
| `25711` | Bangla-I | Non-Tech | Theory |
| `25712` | English-I | Non-Tech | Theory |
| `25811` | Social Science | Non-Tech | Theory |
| `25911` | Mathematics-I | Related | Theory & Practical |
| `25913` | Chemistry | Related | Theory & Practical |
| `26411` | Civil Engineering Materials | Core | Theory & Practical |
| `26711` | Basic Electricity | Related | Theory & Practical |

#### 2nd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25721` | Bangla-II | Non-Tech | Theory |
| `25722` | English-II | Non-Tech | Theory |
| `25812` | Physical Education & Life Skills Development | Non-Tech | Practical |
| `25912` | Physics-I | Related | Theory & Practical |
| `25921` | Mathematics-II | Related | Theory & Practical |
| `26421` | Civil Engineering Drawing | Core | Practical |
| `26811` | Basic Electronics | Related | Theory & Practical |
| `27011` | Basic Workshop Practice | Related | Practical |

#### 3rd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25831` | Business Communication | Non-Tech | Theory |
| `25922` | Physics-II | Related | Theory & Practical |
| `25931` | Mathematics-III | Related | Theory & Practical |
| `26431` | Structural Mechanics | Core | Theory & Practical |
| `26432` | Surveying-I | Core | Theory & Practical |
| `26433` | Construction Process-I | Core | Theory & Practical |
| `28511` | Computer Office Application | Related | Practical |

#### 4th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25841` | Accounting | Non-Tech | Theory |
| `26441` | Estimating & Costing-I | Core | Theory & Practical |
| `26442` | Surveying-II | Core | Theory & Practical |
| `26443` | Construction Process-II | Core | Theory & Practical |
| `26444` | Civil CAD-I | Core | Practical |
| `26445` | Geotechnical Engineering | Core | Theory & Practical |
| `26446` | Hydrology | Core | Theory & Practical |

#### 5th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `26451` | Theory of Structure | Core | Theory & Practical |
| `26452` | Foundation Engineering | Core | Theory & Practical |
| `26453` | Estimating & Costing-II *(or Civil Elective)* | Core | Theory & Practical |
| `26454` | Civil CAD-II | Core | Practical |
| `26455` | Surveying-III | Core | Theory & Practical |
| `26456` | Water Supply Engineering | Core | Theory & Practical |
| `26457` | Hydraulics | Core | Theory & Practical |

#### 6th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25852` | Industrial Management | Non-Tech | Theory |
| `26461` | Design of Structure-I | Core | Theory & Practical |
| `26462` | Transportation Engineering-I | Core | Theory & Practical |
| `26463` | Water Resources Engineering | Core | Theory & Practical |
| `26464` | Advance Surveying | Core | Theory & Practical |
| `26465` | Steel Structures | Core | Theory & Practical |
| `29041` | Environmental Studies | Related | Theory & Practical |

#### 7th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25851` | Principles of Marketing | Non-Tech | Theory |
| `25853` | Innovation & Entrepreneurship | Non-Tech | Theory |
| `26471` | Civil Engineering Project | Core | Practical |
| `26472` | Sanitary Engineering | Core | Theory & Practical |
| `26473` | Transportation Engineering-II | Core | Theory & Practical |
| `26474` | Design of Structure-II | Core | Theory & Practical |
| `26475` | Estimating & Costing-II | Core | Theory & Practical |
| `28871` | Construction Management & Documentation | Related | Theory & Practical |

#### 8th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `26481` | Industrial Attachment | Core | Practical / Training |

---

### 5.5 Mechanical Technology (Code: 70)

- **Department**: `Engineering`
- **Technology**: `Mechanical Technology`

#### 1st Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21011` | Engineering Drawing | Related | Practical |
| `25711` | Bangla-I | Non-Tech | Theory |
| `25712` | English-I | Non-Tech | Theory |
| `25812` | Physical Education & Life Skills Development | Non-Tech | Practical |
| `25911` | Mathematics-I | Related | Theory & Practical |
| `25912` | Physics-I | Related | Theory & Practical |
| `27011` | Basic Workshop Practice | Core | Practical |
| `27012` | Machine Shop Practice-I | Core | Theory & Practical |

#### 2nd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25721` | Bangla-II | Non-Tech | Theory |
| `25722` | English-II | Non-Tech | Theory |
| `25913` | Chemistry | Related | Theory & Practical |
| `25921` | Mathematics-II | Related | Theory & Practical |
| `25922` | Physics-II | Related | Theory & Practical |
| `26711` | Basic Electricity | Related | Theory & Practical |
| `27021` | Mechanical Engineering Drawing | Core | Theory & Practical |

#### 3rd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25811` | Social Science | Non-Tech | Theory |
| `25831` | Business Communication | Non-Tech | Theory |
| `25931` | Mathematics-III | Related | Theory & Practical |
| `27031` | Mechanical Engineering Materials | Core | Theory |
| `27032` | Machine Shop Practice-II | Core | Theory & Practical |
| `27231` | RAC Cycles & Components | Related | Theory & Practical |
| `28511` | Computer Office Application | Related | Practical |

#### 4th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25841` | Accounting | Non-Tech | Theory |
| `26811` | Basic Electronics | Related | Theory & Practical |
| `27041` | Engineering Mechanics | Core | Theory & Practical |
| `27042` | Machine Shop Practice-III | Core | Theory & Practical |
| `27043` | Metallurgy | Core | Theory & Practical |
| `27131` | Engineering Thermodynamics | Related | Theory & Practical |
| `29041` | Environmental Studies | Related | Theory & Practical |

#### 5th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25852` | Industrial Management | Non-Tech | Theory |
| `27051` | Fluid Mechanics & Machineries | Core | Theory & Practical |
| `27052` | Mechanical Estimating & Costing | Core | Theory & Practical |
| `27053` | Advanced Welding-I | Core | Theory & Practical |
| `27054` | Foundry & Pattern Making | Core | Theory & Practical |
| `27055` | Manufacturing Process | Core | Theory & Practical |
| `28567` | Programming in C | Related | Theory & Practical |

#### 6th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25851` | Principles of Marketing | Non-Tech | Theory |
| `26211` | Automobile Fundamentals | Related | Theory & Practical |
| `27061` | Strength of Materials | Core | Theory & Practical |
| `27062` | Mechanical Measurement & Metrology | Core | Theory & Practical |
| `27063` | CAD & CAM | Core | Theory & Practical |
| `27064` | Advanced Welding-II | Core | Theory & Practical |
| `27065` | Plant Engineering & Maintenance | Core | Theory & Practical |

#### 7th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25853` | Innovation & Entrepreneurship | Non-Tech | Theory |
| `27071` | Design of Machine Elements | Core | Theory & Practical |
| `27072` | Tool Design | Core | Theory & Practical |
| `27073` | Heat Treatment of Metal | Core | Theory & Practical |
| `27074` | Mechanical Engineering Project | Core | Practical |
| `27075` | Production Planning & Control | Core | Theory & Practical |
| `29231` | Mechatronics & PLC | Related | Theory & Practical |

#### 8th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `27081` | Industrial Attachment | Core | Practical / Training |

---

### 5.6 Power Technology (Code: 71)

- **Department**: `Engineering`
- **Technology**: `Power Technology`

#### 1st Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21011` | Engineering Drawing | Related | Practical |
| `25711` | Bangla-I | Non-Tech | Theory |
| `25712` | English-I | Non-Tech | Theory |
| `25811` | Social Science | Non-Tech | Theory |
| `25812` | Physical Education & Life Skills Development | Non-Tech | Practical |
| `25911` | Mathematics-I | Related | Theory & Practical |
| `25912` | Physics-I | Related | Theory & Practical |
| `27111` | Power Engineering Fundamentals | Core | Theory & Practical |

#### 2nd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25721` | Bangla-II | Non-Tech | Theory |
| `25722` | English-II | Non-Tech | Theory |
| `25913` | Chemistry | Related | Theory & Practical |
| `25921` | Mathematics-II | Related | Theory & Practical |
| `26711` | Basic Electricity | Related | Theory & Practical |
| `27011` | Basic Workshop Practice | Related | Practical |
| `27121` | Power Equipment Management & Safety | Core | Theory & Practical |
| `28511` | Computer Office Application | Related | Practical |

#### 3rd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25922` | Physics-II | Related | Theory & Practical |
| `25931` | Mathematics-III | Related | Theory & Practical |
| `26811` | Basic Electronics | Related | Theory & Practical |
| `27012` | Machine Shop Practice-I | Related | Theory & Practical |
| `27131` | Engineering Thermodynamics | Core | Theory & Practical |
| `27231` | RAC Cycles & Components | Related | Theory & Practical |

#### 4th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25841` | Accounting | Non-Tech | Theory |
| `26262` | Suspension, Brake, Steering & Transmission System of Vehicle | Related | Theory & Practical |
| `27041` | Engineering Mechanics | Related | Theory & Practical |
| `27043` | Metallurgy | Related | Theory & Practical |
| `27141` | IC Engine Details | Core | Theory & Practical |
| `27142` | Fuels & Lubricants | Core | Theory & Practical |
| `28567` | Programming in C | Related | Theory & Practical |

#### 5th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25831` | Business Communication | Non-Tech | Theory |
| `25852` | Industrial Management | Non-Tech | Theory |
| `26241` | Automotive Body Building | Related | Theory & Practical |
| `27051` | Fluid Mechanics & Machineries | Related | Theory & Practical |
| `27053` | Advanced Welding-I | Related | Theory & Practical |
| `27151` | Automotive Electricity, Electronics & Automation | Core | Theory & Practical |
| `27152` | Power Plant Engineering | Core | Theory & Practical |

#### 6th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `26764` | Transmission & Distribution of Electrical Power | Related | Theory & Practical |
| `27061` | Strength of Materials | Related | Theory & Practical |
| `27062` | Mechanical Measurement & Metrology | Related | Theory & Practical |
| `27065` | Plant Engineering & Maintenance | Related | Theory & Practical |
| `27161` | Engine Overhauling, Inspection & Testing | Core | Theory & Practical |
| `29041` | Environmental Studies | Related | Theory & Practical |

#### 7th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25851` | Principles of Marketing | Non-Tech | Theory |
| `25853` | Innovation & Entrepreneurship | Non-Tech | Theory |
| `27071` | Design of Machine Elements | Related | Theory & Practical |
| `27073` | Heat Treatment of Metal | Related | Theory & Practical |
| `27171` | Service Station Operation, Estimating & Vehicle Driving | Core | Theory & Practical |
| `27172` | Hybrid & Electric Vehicle | Core | Theory & Practical |
| `27173` | Power Engineering Project | Core | Practical |

#### 8th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `27181` | Industrial Attachment | Core | Practical / Training |

---

### 5.7 Architecture Technology (Code: 61)

- **Department**: `Engineering`
- **Technology**: `Architecture Technology`

#### 1st Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21011` | Engineering Drawing | Related | Practical |
| `25711` | Bangla-I | Non-Tech | Theory |
| `25712` | English-I | Non-Tech | Theory |
| `25812` | Physical Education & Life Skills Development | Non-Tech | Practical |
| `25911` | Mathematics-I | Related | Theory & Practical |
| `25913` | Chemistry | Related | Theory & Practical |
| `26111` | Creativity & Concept Development | Core | Theory & Practical |
| `26711` | Basic Electricity | Related | Theory & Practical |

#### 2nd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25721` | Bangla-II | Non-Tech | Theory |
| `25722` | English-II | Non-Tech | Theory |
| `25912` | Physics-I | Related | Theory & Practical |
| `25921` | Mathematics-II | Related | Theory & Practical |
| `26121` | Architectural Design-I | Core | Theory & Practical |
| `26411` | Civil Engineering Materials | Related | Theory & Practical |
| `28511` | Computer Office Application | Related | Practical |

#### 3rd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25922` | Physics-II | Related | Theory & Practical |
| `25931` | Mathematics-III | Related | Theory & Practical |
| `26131` | Architectural Design-II | Core | Theory & Practical |
| `26132` | Architectural Graphics | Core | Practical |
| `26133` | Working Drawing-I | Core | Practical |
| `26134` | Climatology | Core | Theory |
| `26135` | Computer Aided Drawing-I | Core | Practical |

#### 4th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25811` | Social Science | Non-Tech | Theory |
| `25841` | Accounting | Non-Tech | Theory |
| `26141` | Architectural Design-III | Core | Theory & Practical |
| `26142` | History of Architecture-I | Core | Theory |
| `26143` | Working Drawing-II | Core | Practical |
| `26144` | Computer Aided Drawing-II | Core | Practical |
| `26434` | Basic Construction Process | Related | Theory & Practical |
| `26447` | Basic Estimating & Costing | Related | Theory & Practical |

#### 5th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25831` | Business Communication | Non-Tech | Theory |
| `26151` | Architectural Design-IV | Core | Theory & Practical |
| `26152` | History of Architecture-II | Core | Theory |
| `26153` | Model Making | Core | Practical |
| `26154` | Presentation & Visual Technique | Core | Practical |
| `26431` | Structural Mechanics | Related | Theory & Practical |
| `26457` | Water Supply & Sanitary Engineering | Related | Theory & Practical |

#### 6th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25852` | Industrial Management | Non-Tech | Theory |
| `26161` | Architectural Design-V | Core | Theory & Practical |
| `26162` | Computer Rendering & Animation-I | Core | Practical |
| `26163` | Landscape Design | Core | Theory & Practical |
| `26164` | Modern Architecture | Core | Theory |
| `26165` | Interior Design-I | Core | Theory & Practical |
| `26464` | Design of Structure-I | Related | Theory & Practical |
| `29041` | Environmental Studies | Related | Theory & Practical |

#### 7th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25851` | Principles of Marketing | Non-Tech | Theory |
| `25853` | Innovation & Entrepreneurship | Non-Tech | Theory |
| `26171` | Architectural Project | Core | Practical |
| `26172` | Computer Rendering & Animation-II | Core | Practical |
| `26173` | Urban Planning | Core | Theory & Practical |
| `26174` | Professional Practice | Core | Theory |
| `26175` | Interior Design-II | Core | Theory & Practical |
| `26435` | Fundamental Surveying | Related | Theory & Practical |

#### 8th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `26181` | Industrial Attachment | Core | Practical / Training |

---

### 5.8 Refrigeration & Air-Conditioning / RAC Technology (Code: 72)

- **Department**: `Engineering`
- **Technology**: `Refrigeration & Air-Conditioning Technology`

#### 1st Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21011` | Engineering Drawing | Related | Practical |
| `25711` | Bangla-I | Non-Tech | Theory |
| `25712` | English-I | Non-Tech | Theory |
| `25811` | Social Science | Non-Tech | Theory |
| `25911` | Mathematics-I | Related | Theory & Practical |
| `25912` | Physics-I | Related | Theory & Practical |
| `27011` | Basic Workshop Practice | Related | Practical |
| `27211` | RAC Fundamentals | Core | Theory & Practical |

#### 2nd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25721` | Bangla-II | Non-Tech | Theory |
| `25722` | English-II | Non-Tech | Theory |
| `25812` | Physical Education & Life Skills Development | Non-Tech | Practical |
| `25913` | Chemistry | Related | Theory & Practical |
| `25921` | Mathematics-II | Related | Theory & Practical |
| `26711` | Basic Electricity | Related | Theory & Practical |
| `27021` | Mechanical Engineering Drawing | Related | Theory & Practical |
| `27031` | Mechanical Engineering Materials | Related | Theory |

#### 3rd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25831` | Business Communication | Non-Tech | Theory |
| `25922` | Physics-II | Related | Theory & Practical |
| `25931` | Mathematics-III | Related | Theory & Practical |
| `26211` | Automobile Fundamentals | Related | Theory & Practical |
| `26811` | Basic Electronics | Related | Theory & Practical |
| `27131` | Engineering Thermodynamics | Related | Theory & Practical |
| `27231` | RAC Cycles & Components | Core | Theory & Practical |

#### 4th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25841` | Accounting | Non-Tech | Theory |
| `27012` | Machine Shop Practice-I | Related | Theory & Practical |
| `27041` | Engineering Mechanics | Related | Theory & Practical |
| `27241` | Circuits & Electrical Machine in RAC | Core | Theory & Practical |
| `27242` | Transport RAC | Core | Theory & Practical |
| `28511` | Computer Office Application | Related | Practical |
| `29041` | Environmental Studies | Related | Theory & Practical |

#### 5th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25851` | Principles of Marketing | Non-Tech | Theory |
| `27043` | Metallurgy | Related | Theory & Practical |
| `27051` | Fluid Mechanics & Machineries | Related | Theory & Practical |
| `27052` | Mechanical Estimating & Costing | Related | Theory & Practical |
| `27251` | Heating, Ventilation & Air-Conditioning (HVAC) | Core | Theory & Practical |
| `27252` | Commercial & Industrial RAC | Core | Theory & Practical |
| `28567` | Programming in C | Related | Theory & Practical |

#### 6th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25852` | Industrial Management | Non-Tech | Theory |
| `27055` | Manufacturing Process | Related | Theory & Practical |
| `27061` | Strength of Materials | Related | Theory & Practical |
| `27063` | CAD & CAM | Related | Theory & Practical |
| `27065` | Plant Engineering & Maintenance | Related | Theory & Practical |
| `27261` | Cooling & Heating Load Calculation | Core | Theory & Practical |
| `27262` | RAC Plant Installation, Maintenance & Operation | Core | Theory & Practical |

#### 7th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25853` | Innovation & Entrepreneurship | Non-Tech | Theory |
| `27075` | Production Planning & Control | Related | Theory & Practical |
| `27271` | RAC System Analysis | Core | Theory & Practical |
| `27272` | RAC Project | Core | Practical |
| `27273` | Advance RAC | Core | Theory & Practical |
| `27274` | RAC for Food Preservation | Core | Theory & Practical |
| `29231` | Mechatronics & PLC | Related | Theory & Practical |

#### 8th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `27281` | Industrial Attachment | Core | Practical / Training |

---

### 5.9 Automobile Technology (Code: 62)

- **Department**: `Engineering`
- **Technology**: `Automobile Technology`

#### 1st Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21011` | Engineering Drawing | Related | Practical |
| `25711` | Bangla-I | Non-Tech | Theory |
| `25712` | English-I | Non-Tech | Theory |
| `25911` | Mathematics-I | Related | Theory & Practical |
| `25912` | Physics-I | Related | Theory & Practical |
| `26211` | Automobile Fundamentals | Core | Theory & Practical |
| `26711` | Basic Electricity | Related | Theory & Practical |

#### 2nd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25721` | Bangla-II | Non-Tech | Theory |
| `25722` | English-II | Non-Tech | Theory |
| `25812` | Physical Education & Life Skills Development | Non-Tech | Practical |
| `25913` | Chemistry | Related | Theory & Practical |
| `25921` | Mathematics-II | Related | Theory & Practical |
| `25922` | Physics-II | Related | Theory & Practical |
| `26221` | Automotive Engine System-I | Core | Theory & Practical |
| `27011` | Basic Workshop Practice | Related | Practical |

#### 3rd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25811` | Social Science | Non-Tech | Theory |
| `25931` | Mathematics-III | Related | Theory & Practical |
| `26231` | Automotive Engine System-II | Core | Theory & Practical |
| `26811` | Basic Electronics | Related | Theory & Practical |
| `27012` | Machine Shop Practice-I | Related | Theory & Practical |
| `27031` | Mechanical Engineering Materials | Related | Theory |
| `28511` | Computer Office Application | Related | Practical |

#### 4th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25841` | Accounting | Non-Tech | Theory |
| `26241` | Automotive Body Building | Core | Theory & Practical |
| `27041` | Engineering Mechanics | Related | Theory & Practical |
| `27043` | Metallurgy | Related | Theory & Practical |
| `27131` | Engineering Thermodynamics | Related | Theory & Practical |
| `27142` | Fuels & Lubricants | Related | Theory & Practical |
| `29041` | Environmental Studies | Related | Theory & Practical |

#### 5th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25852` | Industrial Management | Non-Tech | Theory |
| `26251` | Automobile Air-Conditioning | Core | Theory & Practical |
| `26252` | Advance Automotive Mechanisms & Vehicle Driving | Core | Theory & Practical |
| `27051` | Fluid Mechanics & Machineries | Related | Theory & Practical |
| `27052` | Mechanical Estimating & Costing | Related | Theory & Practical |
| `27053` | Advanced Welding-I | Related | Theory & Practical |
| `27055` | Manufacturing Process | Related | Theory & Practical |

#### 6th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25831` | Business Communication | Non-Tech | Theory |
| `25851` | Principles of Marketing | Non-Tech | Theory |
| `26261` | Engine Overhauling & Inspection | Core | Theory & Practical |
| `26262` | Suspension, Brake, Steering & Transmission System of Vehicle | Core | Theory & Practical |
| `26263` | Specialized Vehicles, Two & Three Wheelers | Core | Theory & Practical |
| `27054` | Foundry & Pattern Making | Related | Theory & Practical |
| `27061` | Strength of Materials | Related | Theory & Practical |
| `27062` | Mechanical Measurement & Metrology | Related | Theory & Practical |

#### 7th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `25853` | Innovation & Entrepreneurship | Non-Tech | Theory |
| `26271` | Automotive Electrical, Electronics & Automation | Core | Theory & Practical |
| `26272` | Automotive Testing & Emission Control | Core | Theory & Practical |
| `26273` | Shop Equipment, Service Station Operation & Workshop Practice | Core | Theory & Practical |
| `26274` | Automobile Engineering Project | Core | Practical |
| `27071` | Design of Machine Elements | Related | Theory & Practical |
| `29231` | Mechatronics & PLC | Related | Theory & Practical |

#### 8th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `26281` | Industrial Attachment | Core | Practical / Training |

---

### 5.10 Textile Engineering — Yarn Manufacturing Track (Code: 11)

- **Department**: `Textile & Apparel`
- **Technology**: `Textile Engineering` *(Diploma in Textile Engineering, Probidhan-2022; 1st–3rd semesters are largely shared across Yarn, Fabric, Wet Processing, and Apparel specializations)*

#### 1st Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21111` | General Textile Processing-I | Core | Theory & Practical |
| `25711` | Bangla-I | Non-Tech | Theory |
| `25712` | English-I | Non-Tech | Theory |
| `25811` | Social Science | Non-Tech | Theory |
| `25812` | Physical Education & Life Skills Development | Non-Tech | Practical |
| `25911` | Mathematics-I | Related | Theory & Practical |
| `25912` | Physics-I | Related | Theory & Practical |
| `25914` | Chemistry-I | Related | Theory & Practical |

#### 2nd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21011` | Engineering Drawing | Related | Practical |
| `21121` | General Textile Processing-II | Core | Theory & Practical |
| `25721` | Bangla-II | Non-Tech | Theory |
| `25722` | English-II | Non-Tech | Theory |
| `25921` | Mathematics-II | Related | Theory & Practical |
| `25922` | Physics-II | Related | Theory & Practical |
| `25924` | Chemistry-II | Related | Theory & Practical |
| `28511` | Computer Office Application | Related | Practical |

#### 3rd Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21131` | Natural Textile Fibre | Core | Theory |
| `21132` | Yarn Manufacturing-I | Core | Theory & Practical |
| `21231` | Fabric Manufacturing-I | Core | Theory & Practical |
| `25831` | Business Communication | Non-Tech | Theory |
| `25915` | Statistics | Related | Theory |
| `26711` | Basic Electricity | Related | Theory & Practical |
| `27011` | Basic Workshop Practice | Related | Practical |

#### 4th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21141` | Man-Made Fibre & Filament | Core | Theory |
| `21142` | Yarn Manufacturing-II | Core | Theory & Practical |
| `21241` | Fabric Manufacturing-II | Core | Theory & Practical |
| `21341` | Wet Processing-I | Core | Theory & Practical |
| `21342` | Sustainability in Textile Industry | Core | Theory |
| `21441` | Apparel Manufacturing-I | Core | Theory & Practical |
| `26811` | Basic Electronics | Related | Theory & Practical |

#### 5th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21151` | Textile Testing & Quality Control-I | Core | Theory & Practical |
| `21251` | Fabric Structure & Design | Core | Theory & Practical |
| `21351` | Wet Processing-II | Core | Theory & Practical |
| `21451` | Apparel Manufacturing-II | Core | Theory & Practical |
| `21452` | Compliance in Textile Industry | Core | Theory |
| `21861` | General Maintenance & Utility Service | Related | Theory & Practical |

#### 6th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21161` | Advanced Yarn Manufacturing-I | Core | Theory & Practical |
| `21162` | Spinning Process Control | Core | Theory & Practical |
| `21163` | Textile Calculation | Core | Theory |
| `21164` | Application of Computer in Textile Manufacturing | Core | Theory & Practical |
| `25851` | Principles of Marketing | Non-Tech | Theory |
| `29041` | Environmental Studies | Related | Theory & Practical |

#### 7th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21171` | Advanced Yarn Manufacturing-II | Core | Theory & Practical |
| `21172` | Special Yarn Production | Core | Theory & Practical |
| `21173` | Production Planning & Control (Textile) | Core | Theory |
| `21174` | Textile Waste Recycling | Core | Theory & Practical |
| `25852` | Industrial Management | Non-Tech | Theory |
| `25853` | Innovation & Entrepreneurship | Non-Tech | Theory |

#### 8th Semester
| Subject Code | Subject Name | Category | Type |
| :---: | :--- | :--- | :--- |
| `21181` | Industrial Attachment | Core | Practical / Training |

---

## 6. PolyBook App Mapping & Sync Notes

### Mapping to `AcademicTaxonomyEntity` & Firestore `taxonomy/`
Each row in Section 5 maps directly to the PolyBook app taxonomy schema:

| Markdown Field | Room (`AcademicTaxonomyEntity`) / Firestore (`taxonomy/{id}`) |
| :--- | :--- |
| Section `Department` | `department` (`"Engineering"` or `"Textile & Apparel"`) |
| Section `Technology` | `technology` (e.g., `"Computer Science & Technology"`) |
| Subsection heading (`1st Semester`…`8th Semester`) | `semester` (e.g., `"4th Semester"`) |
| `Subject Code` | `subjectCode` (5-digit string, e.g., `"28542"`) |
| `Subject Name` | `subjectName` (e.g., `"Data Structure & Algorithm"`) |

### Alignment Notes for Existing Demo Seed (`PolyBookSeedData.kt`)
During verification against official BTEB Probidhan-2022 booklists, the following demo entries in `app/src/main/java/com/example/data/local/PolyBookSeedData.kt` were noted for future alignment:

| Seed Entry in `PolyBookSeedData.kt` | Official BTEB Probidhan-2022 Mapping |
| :--- | :--- |
| `28541` — Data Structure & Algorithm (CST 4th Sem) | `28541` is **Java Programming**; **Data Structure & Algorithm** is `28542` |
| `28552` — Operating System Application (CST 5th Sem) | `28552` is **Web Design & Development-II**; **Operating System** is `28555` |
| `28561` — Principles of Software Engineering (CST 6th Sem) | `28561` is **Database Management System** |
| `26841` — Digital Electronics-1 (Electronics 4th Sem) | `26831` is **Digital Electronics-I** (3rd Sem); `26841` is **Digital Electronics-II** (4th Sem) |
| `27041` — Thermodynamics & Heat Engine (Mechanical 4th Sem) | `27041` is **Engineering Mechanics**; **Engineering Thermodynamics** is `27131` |
| `21931` — Yarn Manufacturing-1 (Textile 3rd Sem) | Official Textile Probidhan-2022 code is `21132` (**Yarn Manufacturing-I**) |
| `26741`, `26751`, `26451`, `26442` | Already match official BTEB Probidhan-2022 codes |
