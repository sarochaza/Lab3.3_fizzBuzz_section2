# Lab3.3_fizzBuzz_section2

# โปรเจกต์ Fizz Buzz (Lab 3.3 - Collaborative Development & TDD)

โปรเจกต์พัฒนาโปรแกรม **Fizz Buzz** ด้วยภาษา Java โดยใช้กระบวนการ **Test-Driven Development (TDD)** ร่วมกับ **JUnit 5** และทำงานร่วมกันเป็นทีมผ่านระบบควบคุมเวอร์ชัน Git และ GitHub

## เงื่อนไขการทำงานของโปรแกรม (Requirements)

โปรแกรมแสดงผลตัวเลขจำนวนเต็มตั้งแต่ 1–100 โดยตรวจสอบเงื่อนไขดังนี้:

- หากตัวเลขหารด้วย **3 และ 5** ลงตัว แสดงคำว่า `"FizzBuzz"`
- หากตัวเลขหารด้วย **3** ลงตัว แสดงคำว่า `"Fizz"`
- หากตัวเลขหารด้วย **5** ลงตัว แสดงคำว่า `"Buzz"`
- กรณีอื่น ๆ ให้แสดงตัวเลขนั้นตามปกติ

## การแบ่งหน้าที่ภายในทีม (Team Roles & Responsibilities)

สมาชิกทั้งหมด 4 คน แบ่งหน้าที่ในการพัฒนาโปรแกรมและเขียนชุดทดสอบ (Unit Testing) ดังนี้:

| ลำดับ | บทบาท (Role) | สมาชิก (Team Member) | หน้าที่รับผิดชอบ (Responsibilities) | ไฟล์ที่รับผิดชอบ |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Developer & Tester | สโรชา เสาทอง | พัฒนาโปรแกรมหลัก (Main Program) และเขียน Test Cases 1–10 | `FizzBuzz.java`, `FizzBuzzTest.java` |
| 2 | Tester 1 | กัญญาวี ศรีเหรา | เขียน Unit Test สำหรับ Test Cases 11–40 | `Project/FizzBuzzTest.java` |
| 3 | Tester 2 | รสริน เมืองหงษ์ | เขียน Unit Test สำหรับ Test Cases 41–70 | `Project/FizzBuzzTest.java` |
| 4 | Tester 3 | ปวริศร์ แพงมา | เขียน Unit Test สำหรับ Test Cases 71–100 | `Project/FizzBuzzTest.java` |

## โครงสร้างโฟลเดอร์ (Project Structure)

- `Project/` : จัดเก็บซอร์สโค้ดหลัก (`FizzBuzz.java`) และไฟล์ชุดทดสอบ (`FizzBuzzTest.java`)
- `AboutMyTeam/` : จัดเก็บไฟล์ `TeamWorkflow.md` ซึ่งอธิบายรายละเอียดสมาชิกและขั้นตอนการทำงานร่วมกันของทีม
- `About_Author.md` : จัดเก็บข้อมูลผู้เขียนและรายละเอียดของผู้พัฒนา
- `pom.xml` : ไฟล์กำหนดค่าการจัดการโปรเจกต์ Maven และ JUnit 5
- `.gitignore` : กำหนดไฟล์และโฟลเดอร์ที่ไม่ต้องการให้ Git ติดตาม เช่น `target/` และไฟล์ `.class`