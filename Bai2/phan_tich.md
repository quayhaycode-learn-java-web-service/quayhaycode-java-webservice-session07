# Phân Tích Cơ Chế Chặn Luồng Thực Thi Trong Spring AOP

### Tại sao việc chỉ in log trong `@Before` Advice không thể ngăn chặn phương thức gốc?

1. **Cơ chế hoạt động của `@Before` Advice:**
    * Trong Spring AOP, `@Before` Advice được thiết kế để chạy **trước** khi phương thức đích (Target Method) được kích 
hoạt.
    * Bản chất luồng đi qua một Proxy. Nếu `@Before` chạy xong và kết thúc bình thường (trả về `void`), Proxy sẽ hiểu 
rằng không có sự cố nào xảy ra và tiếp tục chuyển tiếp lời gọi hàm đến phương thức gốc.

2. **Hậu quả của việc chỉ dùng lệnh in log (`System.out.println`):**
    * Lệnh `System.out.println` chỉ có tác dụng xuất dữ liệu ra console của hệ thống chứ không hề làm thay đổi cấu trúc 
hay luồng điều khiển của luồng (Thread) đang thực thi.
    * Do đó, dù màn hình có in ra `"TRUY CẬP BỊ TỪ CHỐI"`, luồng chạy vẫn tiếp tục trôi xuống phương 
thức `addProduct()`, dẫn đến việc dữ liệu vẫn bị thêm trái phép vào cơ sở dữ liệu.

3. **Giải pháp triệt để:**
    * Để "chặt đứt" (short-circuit) luồng thực thi khi không đủ thẩm quyền, cách duy nhất trong `@Before` Advice 
là **ném ra một RuntimeException**.
    * Khi một ngoại lệ không được bắt (unhandled exception) xuất hiện ngay trong Advice, Proxy sẽ lập tức dừng toàn bộ 
chuỗi xử lý và ném ngoại lệ đó ngược lại cho nơi gọi (Caller), phương thức gốc sẽ hoàn toàn bị cô lập và không bao giờ 
được chạy.