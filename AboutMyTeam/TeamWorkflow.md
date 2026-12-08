# Team Workflow

## Members
| Name | Student ID | Branch | Responsible for |
|---|---|---|---|
| Nattacha Ackahat | 673380582-6 | Nattacha_5826 | Fizz |
| Patipan Pantale | 673380411-3 | Patipan_4113 | Buzz |
| Ratchanon Pradabkaew | 673380599-9 | Ratchanon_5999 | FizzBuzz + แสดงผล 1–100 |

## Workflow
1. Clone repo แล้วสร้าง branch ของตัวเอง (`ชื่อจริง_รหัส4ตัวท้าย`) ทำงานบน branch ตัวเองเท่านั้น
2. ทำงานแบบ TDD: เขียน test ที่ fail ก่อน (Red) → เขียนโค้ดให้ test ผ่าน (Green) → ปรับโค้ด (Refactor) แล้ว commit แต่ละขั้น
3. Source code ทั้งหมดอยู่ในโฟลเดอร์ `Project/`
4. ก่อน merge ให้ `git pull origin main` เข้า branch ตัวเอง แก้ conflict และรัน test ให้ผ่านทั้งหมด
5. Merge branch ตัวเองเข้า `main` แล้ว push ถ้ามี conflict ที่ไม่แน่ใจ ให้คุยและแก้ร่วมกันในทีม
