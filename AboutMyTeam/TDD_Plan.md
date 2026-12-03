# แผน TDD (Red -> Green -> Refactor)

ทุกรอบ: เขียน test -> รัน `mvn test` ต้อง **fail** -> commit -> เขียนโค้ดน้อยที่สุดให้ผ่าน -> รัน `mvn test` ต้อง **pass** -> commit -> refactor

## PersonA (1-50) – ไฟล์ FizzBuzzPartA
| รอบ | Test ที่เขียนก่อน | โค้ดที่เขียนให้ผ่าน |
|---|---|---|
| 1 | convert(1)="1", convert(2)="2" | return String.valueOf(n) |
| 2 | convert(3)="Fizz", convert(6)="Fizz" | if (n % 3 == 0) return "Fizz" |
| 3 | convert(5)="Buzz", convert(10)="Buzz" | if (n % 5 == 0) return "Buzz" |
| 4 | convert(15)="FizzBuzz", convert(30)="FizzBuzz" | เช็ก % 15 ก่อน |
| 5 | generate() ได้ 50 ตัว, ตัวแรก "1", ตัวที่ 15 "FizzBuzz", ตัวสุดท้าย (50) "Buzz" | loop 1..50 เรียก convert |

## PersonB (51-100) – ไฟล์ FizzBuzzPartB
| รอบ | Test ที่เขียนก่อน | โค้ดที่เขียนให้ผ่าน |
|---|---|---|
| 1 | convert(52)="52", convert(53)="53" | return String.valueOf(n) |
| 2 | convert(51)="Fizz", convert(54)="Fizz" | if (n % 3 == 0) return "Fizz" |
| 3 | convert(55)="Buzz", convert(70)="Buzz" | if (n % 5 == 0) return "Buzz" |
| 4 | convert(60)="FizzBuzz", convert(75)="FizzBuzz", convert(90)="FizzBuzz" | เช็ก % 15 ก่อน |
| 5 | generate() ได้ 50 ตัว, ตัวแรก (51) "Fizz", ตัวสุดท้าย (100) "Buzz" | loop 51..100 เรียก convert |

## Refactor ร่วมกัน (หลัง merge ทั้งคู่)
- ดึง logic `convert` ที่ซ้ำกัน ไปไว้ที่ `FizzBuzz.convert(int)` ที่เดียว
- เทสต์เดิมของทั้งสองคนต้องยังผ่านทั้งหมด
- เพิ่ม `Main` ที่พิมพ์ PartA.generate() ต่อด้วย PartB.generate()
