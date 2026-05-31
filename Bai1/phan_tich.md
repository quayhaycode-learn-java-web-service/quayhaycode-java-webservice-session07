# Phân Tích Vi Phạm Nguyên Tắc Thiết Kế - Đo Hiệu Năng Thủ Công

Việc chèn mã nguồn tính thời gian chạy bằng `System.currentTimeMillis()` thủ công vào đầu và cuối các phương thức nghiệp
vụ đã vi phạm nghiêm trọng các nguyên tắc thiết kế phần mềm sau:

### 1. Vi phạm nguyên tắc Đơn nhiệm (Single Responsibility Principle - SRP)
* **Lý thuyết:** Một lớp hoặc một phương thức chỉ nên chịu một trách nhiệm duy nhất (chỉ nên có một lý do duy nhất để 
* thay đổi).
* **Thực tế trong code cũ:** Lớp `TransactionService` và phương thức `processPayment` vừa phải xử lý nghiệp vụ ngân hàng
* (thanh toán), vừa phải lo thêm việc giám sát hiệu năng (đo thời gian và ghi log). Khi yêu cầu về định dạng log thay 
* đổi, ta lại phải vào sửa code nghiệp vụ.

### 2. Vi phạm nguyên tắc DRY (Don't Repeat Yourself)
* **Lý thuyết:** Hệ thống không nên tồn tại các đoạn mã trùng lặp lặp đi lặp lại ở nhiều nơi.
* **Thực tế trong code cũ:** Đoạn code lấy `startTime`, `endTime` và tính hiệu số sẽ phải copy-paste vào **tất cả** các 
* hàm khác trong hệ thống. Nếu hệ thống có hàng trăm hàm giao dịch, lượng code trùng lặp sẽ cực kỳ lớn.

### 3. Gây ra hiện tượng Code Tangling (Đan xen mã) và Code Scattering (Tản mát mã)
* **Code Tangling:** Mã nguồn nghiệp vụ cốt lõi bị trộn lẫn với mã nguồn hạ tầng 
* (Cross-cutting concern như logging, security, performance). Điều này làm code trở nên rối rắm, khó đọc.
* **Code Scattering:** Code phục vụ cho một tính năng hệ thống (đo hiệu năng) lại bị rải rác ở khắp mọi file, mọi phương
* thức, gây khó khăn lớn cho việc bảo trì, bật/tắt hoặc nâng cấp hệ thống giám sát.