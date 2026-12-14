# Bài 2 Session 06 – Patient Service

## Chạy trong IntelliJ

1. Chạy `medical-discovery-server` của bài 1 ở cổng `8761`.
2. Mở PowerShell tại thư mục bài này và chạy `.\start-postgres.ps1`. Script dùng PostgreSQL 18 để tạo và khởi động `patient_db` ở cổng `55438` trên máy thực hành.
3. Mở project bằng IntelliJ, chọn JDK 21 cho Gradle và chạy `PatientServiceApplication` ở cổng `8081`. Kiểm tra `PATIENT-SERVICE` trên [Eureka Dashboard](http://localhost:8761/).

Nếu dùng PostgreSQL ở cổng `5432` như trong đề, tạo sẵn `patient_db` và đặt ba biến môi trường trong IntelliJ gồm `PATIENT_DB_URL=jdbc:postgresql://localhost:5432/patient_db`, `PATIENT_DB_USERNAME` và `PATIENT_DB_PASSWORD` theo tài khoản của máy.

## Thêm bệnh nhân bằng Postman

Chọn **POST** `http://localhost:8081/api/v1/patients`, vào **Body → raw → JSON** và gửi dữ liệu mẫu.

```json
{
  "fullName": "Nguyễn Văn An",
  "dateOfBirth": "2000-05-15",
  "gender": "Nam",
  "phoneNumber": "0900000000",
  "address": "Đà Nẵng",
  "medicalHistory": "Chưa ghi nhận dị ứng"
}
```

PostgreSQL tự sinh `id`. Có thể bỏ qua `dateOfBirth`, `gender` và `phoneNumber` khi chưa có thông tin. API trả `201 Created` cùng bốn trường `id`, `fullName`, `address` và `medicalHistory`.
