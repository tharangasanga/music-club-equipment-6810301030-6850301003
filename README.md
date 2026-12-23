# Music Club Equipment Tracker (ระบบยืม-คืนอุปกรณ์ชมรมดนตรี)

[![CI](https://github.com/tharangasanga/music-club-equipment-6810301030-6850301003/actions/workflows/ci.yml/badge.svg)](https://github.com/tharangasanga/music-club-equipment-6810301030-6850301003/actions/workflows/ci.yml)
## ภาพรวมโครงงาน (Project Summary)
ระบบจัดการคลังและบันทึกการยืม-คืนอุปกรณ์ของชมรมดนตรี เพื่อช่วยสมาชิกชมรมและฝ่ายพัสดุตรวจสอบสถานะอุปกรณ์ (ว่าง / ถูกยืมพร้อมวันกำหนดคืน / ส่งซ่อม) บังคับใช้โควตาการยืม และลดปัญหาอุปกรณ์สูญหายหรือตกหล่นจากการจดบันทึกแบบเดิม

* **สมาชิกในทีม:**
  * คนที่ 1: `ธารา งาสง่า` (`6810301030`, `tharangasanga@gmail.com`)
  * คนที่ 2: `สุวิจักขณ์ ไพศาลภาณุมาศ` (`6850301003`, `suvijak.phaisan@gmail.com`)
* **Project Board:** [ลิงก์ไปยัง GitHub Project Board ของทีม](https://github.com/tharangasanga/music-club-equipment-6810301030-6850301003.git)

## เอกสารและหลักฐานของ Iteration 0
* หลักฐานจากลูกค้า: [`docs/customer-evidence.md`](docs/customer-evidence.md)
* วิสัยทัศน์และขอบเขตระบบ (Vision): [`docs/vision.md`](docs/vision.md)
* ภาพร่างหน้าจอ (Lo-Fi Storyboards อย่างน้อย 3 ข้อ): [`docs/storyboards/`](docs/storyboards/)
* ไฟล์ทดสอบพฤติกรรม (BDD Features): [`src/test/resources/features/`](src/test/resources/features/)

## วิธีรันการทดสอบ (Build & Test)
```bash
mvn -B test / mvn -B clean test "-Dcucumber.plugin=pretty" (เปิดดูไฟล์รายงานที่ Maven สร้างไว้ในโฟลเดอร์ target/surefire-reports/ หลังรันเทสต์เสร็จ)
