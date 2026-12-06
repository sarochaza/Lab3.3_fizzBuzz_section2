<div align="center">

# 🧩 FizzBuzz — ตัวเลข 1–10

**Lab 3.3 · Working with Collaborators**

![Java](https://img.shields.io/badge/Java-17-B7472A?style=flat-square)
![JUnit](https://img.shields.io/badge/JUnit-5.10.2-269B68?style=flat-square)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?style=flat-square)
![Branch](https://img.shields.io/badge/Branch-sarocha__2967-555555?style=flat-square)

รายวิชา CP353004 Software Engineering<br>
วิทยาลัยการคอมพิวเตอร์ มหาวิทยาลัยขอนแก่น

</div>

---

## 👩‍💻 ผู้รับผิดชอบ

| รายการ | รายละเอียด |
| :--- | :--- |
| ผู้พัฒนา | Sarocha Saothong |
| Branch | `sarocha_2967` |
| ขอบเขตงาน | พัฒนาโค้ดและเขียน Unit Test สำหรับตัวเลข 1–10 |
| จำนวนกรณีทดสอบ | 10 กรณี |

## 🎯 หน้าที่และขอบเขตการทำงาน

พัฒนาโปรแกรม FizzBuzz ในส่วนของตัวเลข 1–10 ด้วยภาษา Java และเขียน Unit Test ด้วย JUnit 5 เพื่อเปรียบเทียบผลลัพธ์จริงกับผลลัพธ์ที่คาดหวัง ตามแนวทาง Test-Driven Development (TDD)

- ตัวเลขที่หาร 3 ลงตัว ให้คืนค่า `Fizz`
- ตัวเลขที่หาร 5 ลงตัว ให้คืนค่า `Buzz`
- ตัวเลขอื่น ให้คืนค่าตัวเลขในรูปแบบ String

เงื่อนไข `FizzBuzz` สำหรับตัวเลขที่หารทั้ง 3 และ 5 ลงตัวเป็นส่วนหนึ่งของโจทย์รวม แต่ไม่มีตัวเลขที่เข้าเงื่อนไขนี้ในช่วง 1–10

## 🧪 ตารางกรณีทดสอบ

| Test Case | Input | Expected Output |
| :--- | :---: | :---: |
| `test1()` | 1 | `1` |
| `test2()` | 2 | `2` |
| `test3()` | 3 | `Fizz` |
| `test4()` | 4 | `4` |
| `test5()` | 5 | `Buzz` |
| `test6()` | 6 | `Fizz` |
| `test7()` | 7 | `7` |
| `test8()` | 8 | `8` |
| `test9()` | 9 | `Fizz` |
| `test10()` | 10 | `Buzz` |

### ตัวอย่าง Unit Test

```java
@Test
void test3() {
    assertEquals("Fizz", FizzBuzz.check(3));
}
```

## 🔄 แนวทางการพัฒนาแบบ TDD

| ขั้นตอน | รายละเอียด |
| :--- | :--- |
| 🔴 Red | เขียนกรณีทดสอบก่อนพัฒนาโค้ด |
| 🟢 Green | พัฒนาโค้ดให้ตรงตามเงื่อนไขและผ่านการทดสอบ |
| 🔵 Refactor | ปรับปรุงโค้ดให้กระชับและอ่านง่าย โดยไม่เปลี่ยนพฤติกรรม |

## 📁 ไฟล์ที่เกี่ยวข้อง

| ไฟล์ | รายละเอียด |
| :--- | :--- |
| `FizzBuzz.java` | โค้ดหลักของโปรแกรม |
| `FizzBuzzTest.java` | กรณีทดสอบด้วย JUnit |
| `pom.xml` | การตั้งค่า Maven และ dependencies |
| `README.md` | รายละเอียดหน้าที่ของสมาชิก |

## 🚀 วิธีรันการทดสอบ

เปิด Terminal ในโฟลเดอร์โปรเจกต์ แล้วใช้คำสั่ง

```bash
mvn test
```

ตรวจสอบผลการทดสอบจาก Terminal โดยผลที่คาดหวังของทั้ง 10 กรณีแสดงไว้ในตารางด้านบน

## 📸 หลักฐานการทดสอบ

แนบภาพ Screenshot ผลการรัน Unit Test ใน Branch ของผู้รับผิดชอบเพื่อประกอบการตรวจสอบ

---

<div align="center">

**Lab 3.3 — Configuration Management using Git**

`Java` · `JUnit 5` · `Maven` · `Git & GitHub`

</div>
