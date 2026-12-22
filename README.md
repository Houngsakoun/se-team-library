# CDTI Library Loans (ระบบยืมคืนหนังสือห้องสมุด CDTI)

![ci](https://github.com/Houngsakoun/se-team-library/actions/workflows/ci.yml/badge.svg)

## Vision

- For: นักศึกษา CDTI ที่ยืมหนังสือ และบรรณารักษ์
- Who: ลืมวันคืนจนโดนปรับ ต่ออายุลำบาก และหาหนังสือที่เว็บบอกว่าว่างไม่เจอ
- The product is: ระบบยืมคืนหนังสือที่ใช้งานบนมือถือ
- That: เตือนวันคืนทาง LINE ต่ออายุได้ และดูได้ว่าหนังสืออยู่บนชั้นไหม
- Unlike: เว็บสถานะหนังสือ เคาน์เตอร์ และตู้บริการตนเองที่ใช้อยู่
- Our product: เตือนก่อนถึงวันคืน และให้บรรณารักษ์แจ้งเล่มที่หาไม่เจอได้

## สรุปงาน Iteration 0

เก็บความต้องการจากบรรณารักษ์ (customer proxy) และใช้ AI ช่วยร่าง story แล้วทีมตรวจแก้
ได้ 6 story รวม 13 points และจัดลำดับความสำคัญแล้ว
story ที่เลือกทำ feature คือ #1, #2 และ #3

## ลำดับ story

1. #5 Link my LINE account to my student ID
2. #1 LINE reminder before the due date
3. #4 See my loans and due dates
4. #2 Renew a loan on the phone
5. #3 See if a book is on the shelf
6. #6 Librarian marks a book missing or found

Velocity: Iteration 0 ยังไม่มี velocity เริ่มวัดเมื่อถึง Iteration 1

## ลิงก์

- Board: https://github.com/users/Houngsakoun/projects/1
- Intent และคำตอบของลูกค้า: docs/intent/product.md
- Lo-Fi storyboard: docs/lofi/
- ตารางความเสี่ยง: docs/risks.md

## วิธี build

ต้องใช้ JDK 25 แล้วรัน `./mvnw -B verify` (Windows: `mvnw.cmd -B verify`)

## สมาชิกและหน้าที่
- ใช้ Claude ช่วยร่าง story (ดู docs/ai/) โดย Houngsakoun ตรวจแก้
- Houngsakoun: ใช้ Claude ช่วยอธิบายงาน ให้ค่าตั้ง Cucumber ใน pom.xml และให้โครงประโยคของ renew_loan.feature โดย Houngsakoun เติมเนื้อหาและแก้เอง
- Patinya : ใช้ Claude ช่วยตรวจ SMART เสนอลำดับ ร่าง README และร่างตารางความเสี่ยง โดย Patinya ตรวจก่อนใช้

## การใช้ AI

ใช้ Claude ช่วยร่าง story (ดู docs/ai/) โดย Houngsakoun ตรวจแก้
Houngsakoun ใช้ Claude ช่วยอธิบายงาน
Patinya ใช้ Claude ช่วยตรวจ SMART เสนอลำดับ และร่าง README โดย Patinya ตรวจก่อนใช้

## อ้างอิง

1. Cucumber, "Gherkin Reference", https://cucumber.io/docs/gherkin/reference/ (ใช้กับการเขียน feature)
2. GitHub Docs, "About Projects", https://docs.github.com/en/issues/planning-and-tracking-with-projects/learning-about-projects/about-projects (ใช้กับบอร์ด)
