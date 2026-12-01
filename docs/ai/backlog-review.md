# Review of docs/ai/backlog-draft.md
Reviewers: Houngsakoun. PatinyaNarathong asked Houngsakoun to decide Story 6-10 for the team. Checked against docs/intent/product.md and SMART.

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด หรือเก็บ |
|---|---|---|
| 27 Story 2 "when it is 3 days before the due date" | ร่างตอบ Open question แทนลูกค้า (แจ้งเตือนก่อนกี่วัน) | แก้: ถาม customer proxy ว่าควรแจ้งก่อนวันคืนกี่วัน |
| 49 Story 4 "I already renewed "Clean Code" 2 times" | ร่างตอบ Open question แทนลูกค้า (ต่ออายุได้กี่ครั้ง) | แก้: ถาม customer proxy ว่าต่ออายุได้กี่ครั้ง |
| 51 Story 4 "the book is already overdue ... returned at the counter" | intent ไม่ได้ขอ ร่างคิดกฎขึ้นเอง | แก้: ถาม customer proxy ว่าหนังสือที่เกินกำหนดต่ออายุในมือถือได้ไหม |
| 60 Story 5 "I see "On the shelf" and the shelf number" | intent ไม่ได้พูดถึงเลขชั้นวาง (ร่างสันนิษฐานเอง ข้อ 7) | แก้: แสดงแค่ว่าหนังสืออยู่บนชั้นหรือไม่ |
| 64 Story 6 "Librarian marks a book as missing from the shelf" | ตรงกับปัญหาใน intent แต่ยังไม่มีกรณีที่หาหนังสือเจอแล้ว | แก้: เพิ่มกรณีบรรณารักษ์กดว่าหนังสือกลับมาอยู่บนชั้นแล้ว |
| 74 Story 7 "Reserve a book that is on loan" | ร่างติดป้าย NOT IN INTENT แต่ลูกค้าขอคิวจองที่บอกลำดับตอนสัมภาษณ์ | แก้: เอาป้าย NOT IN INTENT ออก และเพิ่มเรื่องการจองลงใน intent |
| 87 Story 8 "the book is held for me until a pickup date" | ร่างตอบ Open question แทนลูกค้า (เก็บหนังสือที่จองไว้กี่วัน) | แก้: ถาม customer proxy ว่าเก็บหนังสือที่จองไว้กี่วัน |
| 99 Story 9 "Librarian sees the list of overdue loans" | ดูรายการได้อย่างเดียว ยังไม่ช่วยให้นักศึกษาคืนหนังสือ | แก้: ให้บรรณารักษ์ส่ง LINE หานักศึกษาที่เกินกำหนดจากรายการได้ |
| 111 Story 10 "Librarian sets the reminder and renewal rules" | intent ไม่ได้ขอ และเลขทั้งสองยังเป็น Open questions | ตัด |

Kept: รายการข้อสันนิษฐาน (Assumptions) ร่างบอกเองว่าเลขไหนเดาขึ้นมา ทำให้เราเห็นจุดที่ต้องถามลูกค้า
Counts: แก้ 8 ตัด 1 เก็บ 0
Customer proxy: รอยืนยัน (บรรณารักษ์และนักศึกษาที่ใช้ห้องสมุด)
