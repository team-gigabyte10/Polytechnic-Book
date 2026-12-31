# অধ্যায় ৫: ৮০৮৬ অ্যাসেম্বলি ল্যাঙ্গুয়েজ প্রোগ্রামিং (8086 Assembly Programming)

## ৫.১ ৮০৮৬ ইনস্ট্রাকশন সেট (Instruction Set)
8086-এর নির্দেশগুলোকে ৬টি প্রধান ভাগে ভাগ করা যায়:
1. **Data Transfer Instructions:** `MOV`, `PUSH`, `POP`, `XCHG`, `IN`, `OUT`, `LEA`।
2. **Arithmetic Instructions:** `ADD`, `ADC`, `SUB`, `INC`, `DEC`, `MUL`, `DIV`, `CMP`।
3. **Logical & Shift Instructions:** `AND`, `OR`, `XOR`, `NOT`, `SHL`, `SHR`, `ROL`, `ROR`।
4. **String Instructions:** `MOVSB`, `CMPSB`, `SCASB`, `REP`।
5. **Control Transfer (Branching):** `JMP`, `JZ`, `JNZ`, `JC`, `CALL`, `RET`, `LOOP`।
6. **Processor Control:** `CLC`, `STC`, `CLI`, `STI`, `HLT`, `NOP`।

![চিত্র ৫.১: ৮০৮৬ অ্যাসেম্বলি প্রোগ্রাম কাঠামো ও এক্সিকিউশন প্রবাহ](../figures/fig-06-8086-assembly-instruction-flow.svg)

---

## ৫.২ ব্যবহারিক অ্যাসেম্বলি প্রোগ্রাম (emu8086 / MASM)

### উদাহরণ ১: দুটি ১৬-বিট সংখ্যার যোগফল নির্ণয়
```asm
.MODEL SMALL
.STACK 100H
.DATA
    NUM1 DW 1234H
    NUM2 DW 2345H
    SUM  DW ?
.CODE
MAIN PROC
    MOV AX, @DATA
    MOV DS, AX
    MOV AX, NUM1
    ADD AX, NUM2
    MOV SUM, AX
    MOV AH, 4CH
    INT 21H
MAIN ENDP
END MAIN
```

### উদাহরণ ২: `LOOP` ব্যবহার করে ১ থেকে ১০ পর্যন্ত যোগফল
```asm
MOV CX, 10      ; কাউন্টার ১০
MOV AX, 0       ; যোগফল শুরুতে ০
MOV BX, 1
AGAIN:
    ADD AX, BX
    INC BX
    LOOP AGAIN  ; CX এক কমিয়ে শূন্য না হওয়া পর্যন্ত পুনরাবৃত্তি
```

---

## অনুশীলনী (Questions)
1. `MOV`, `ADD`, `CMP`, `JMP` এবং `LOOP` নির্দেশের কাজ উদাহরণসহ লেখো।
2. `.MODEL SMALL`, `.DATA` এবং `.CODE` ডাইরেক্টিভের কাজ কী?
3. দুটি ৮-বিট সংখ্যা গুণ করার জন্য একটি 8086 অ্যাসেম্বলি প্রোগ্রাম লেখো।
