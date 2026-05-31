# Phân Tích Hệ Thống Bảo Mật Động Bằng Custom Annotation

### 1. Định nghĩa Input / Output của hệ thống Aspect chặn OTP
* **Input:** * Các tham số của phương thức kinh doanh bị can thiệp (Target Method), cụ thể Aspect sẽ tìm kiếm và trích 
xuất giá trị của tham số có tên là `otp` (kiểu dữ liệu `String`).
* **Output:**
    * **Trường hợp hợp lệ:** Cho phép phương thức gốc tiếp tục thực thi bình thường và trả về kết quả vốn có của nó 
(ví dụ: chuỗi `"Rút tiền thành công"`).
    * **Trường hợp bất hợp lệ (Bẫy dữ liệu OTP null/rỗng hoặc sai OTP):** Aspect sẽ lập tức chặn đứng chuỗi xử lý và ném
ra các ngoại lệ tương ứng (`IllegalArgumentException` hoặc `SecurityException`) thay vì để code chạy tiếp.

### 2. Tại sao dùng Custom Annotation (`@RequiresOTP`) tối ưu hơn Pointcut theo tên hàm thông thường?

Dù việc quét Pointcut theo tên hàm (ví dụ: `execution(* *..service.*.with*(..))`) có thể chạy được, nhưng việc dùng 
Custom Annotation mang lại các ưu điểm vượt trội sau:

* **Tránh rủi ro lỗ hổng bảo mật do đặt sai tên hàm (Sai sót con người):** Nếu lập trình viên tạo ra một hàm nhạy cảm 
mới nhưng lại đặt tên là `sendMoneyToAnAccount()` thay vì bắt đầu bằng `transfer*`, Pointcut theo tên hàm thông thường 
sẽ **bỏ sót** hàm này, tạo ra lỗ hổng bảo mật nghiêm trọng. Với Annotation, dev chỉ cần khai báo tường minh 
`@RequiresOTP` ngay trên đầu hàm là an toàn.
* **Tính cơ động và linh hoạt cao (Explicit Intent):** Không phải mọi hàm có tên giống nhau đều có chung một logic bảo 
mật. Custom Annotation cho phép dev chủ động "bật/tắt" tính năng kiểm tra OTP cho bất kỳ hàm nào ở bất kỳ lớp nào 
(không bị giới hạn bởi cấu trúc đặt tên hay cấu trúc package).
* **Code tự tường minh (Self-Documenting Code):** Khi nhìn vào một phương thức được đính kèm `@RequiresOTP`, lập trình 
viên khác hoặc người đọc code sẽ hiểu ngay lập tức điều kiện tiên quyết của hàm này mà không cần phải đi lục lọi xem 
cấu hình cấu trúc Pointcut của hệ thống đang quét những gì.
* **Dễ bảo trì khi Refactor code:** Nếu sau này bạn đổi tên phương thức `withdraw` thành `executeWithdrawal`, hệ thống 
bảo mật dựa trên Annotation vẫn chạy hoàn hảo mà không cần phải cập nhật lại biểu thức Pointcut phức tạp trong file 
Aspect.