## 1. So sánh tiêu chí

| Tiêu chí | `@RestControllerAdvice` (Spring Web) | `@AfterThrowing` (Spring AOP) |
| :--- | :--- | :--- |
| **Phạm vi hoạt động** | Tầng Web (Controller). Chỉ bắt được lỗi khi lỗi đã bị ném văng ra khỏi tầng Service và lọt tới Controller. | Khắp mọi nơi (Controller, Service, Repository). Bắt chính xác lỗi ngay tại hàm phát sinh lỗi. |
| **Can thiệp JSON/HTTP Response** | **Cực kỳ mạnh mẽ.** Có thể thoải mái tùy chỉnh mã lỗi HTTP (400, 404, 500) và cấu trúc Body (JSON) trả về cho Client. | **Không thể.** Aspect chỉ "đứng xem" và chạy code phụ trợ, không thể chặn hoặc biến đổi HTTP Response trả về cho Frontend. |
| **Khả năng ghi Log ngầm** | Có thể ghi log, nhưng không bắt được chính xác tên hàm (method) ở tầng Service đã gây ra lỗi, do lỗi đã bị ném ra ngoài. | **Hoàn hảo.** Bắt được chính xác Class, tên hàm, tham số truyền vào lúc xảy ra lỗi (thông qua `JoinPoint`). |

---

## 2. Lựa chọn chiến lược

Để hệ thống quản lý khóa học (E-learning) vận hành chuẩn xác và không lộ mã nguồn:

* **`@RestControllerAdvice` (Làm "Lễ tân"):** Chuyên xử lý **HTTP Response**. Nó sẽ chặn mọi lỗi văng ra tới cửa, giấu kín StackTrace và đóng gói thành một chuỗi JSON chuẩn mực (`{"status": 404, "message": "Không tìm thấy"}`) để trả về cho Frontend / App Mobile.
* **`@AfterThrowing` (Làm "Camera an ninh"):** Chuyên quản lý **Audit Log ngầm**. Nó đứng ở tầng Service, âm thầm ghi lại chi tiết mọi ngoại lệ (thời gian, tên hàm, nguyên nhân) vào file log để đội ngũ Dev debug, mà không làm ảnh hưởng đến luồng chạy trả về của Controller.