1. Vì sao thông báo lỗi đăng nhập phải dùng Request Scope?

Bản chất:

Thông báo lỗi (sai username/password) chỉ cần hiển thị một lần duy nhất sau khi submit form.
Sau khi user reload hoặc chuyển trang → thông báo phải biến mất.

Nếu dùng Request Scope:

Dữ liệu sống trong 1 request duy nhất.
Sau khi render xong → tự mất.

Nếu dùng Session Scope (sai):

Thông báo sẽ bị giữ lại trong toàn bộ session.
Hệ quả:
User login đúng rồi nhưng vẫn thấy lỗi cũ.
Phải xóa thủ công → dễ quên → bug UI.
Có thể gây hiểu nhầm hệ thống.

Kết luận:
→ Error message phải dùng Request Scope để đảm bảo “hiển thị 1 lần rồi biến mất”.

2. Vì sao totalViewCount phải dùng Application Scope?

Mục tiêu bài toán:

Đếm tổng số lượt xem đơn hàng của toàn hệ thống (mọi user).

Application Scope:

Dùng chung cho toàn bộ ứng dụng (tất cả user, tất cả session).
Mỗi lần /orders được gọi → tăng 1 → đúng yêu cầu global counter.

Nếu dùng Session Scope (sai):

Mỗi user có bản copy riêng.

Ví dụ:

Nhân viên A xem 2 lần → thấy = 2
Nhân viên B mới vào → thấy = 0 (hoặc 1)

→ Không còn là “tổng hệ thống” nữa mà là “theo từng user”.

Kết luận:
→ Phải dùng Application Scope để chia sẻ dữ liệu toàn cục.

3. Race Condition là gì?

Định nghĩa:
Race Condition xảy ra khi:

Nhiều thread cùng truy cập & thay đổi cùng một dữ liệu
Kết quả phụ thuộc vào thứ tự thực thi → gây sai lệch
4. Vì sao đoạn code sau bị Race Condition?
   Integer count = (Integer) application.getAttribute("totalViewCount");
   if (count == null) count = 0;
   count++;
   application.setAttribute("totalViewCount", count);
   Vấn đề:

Giả sử có 2 request đồng thời:

Thread A	Thread B
đọc count = 5	đọc count = 5
tăng → 6	tăng → 6
set = 6	set = 6

Kết quả cuối: 6
Đáng lẽ phải là: 7

→ Mất dữ liệu (lost update)

5. Cách phòng tránh Race Condition
   Cách 1 — Synchronization (đơn giản, đủ cho bài học)
   synchronized (application) {
   Integer count = (Integer) application.getAttribute("totalViewCount");
   if (count == null) count = 0;
   count++;
   application.setAttribute("totalViewCount", count);
   }

→ Đảm bảo chỉ 1 thread được update tại 1 thời điểm

Cách 2 — AtomicInteger (chuẩn hơn)
AtomicInteger counter = (AtomicInteger) application.getAttribute("totalViewCount");

if (counter == null) {
counter = new AtomicInteger(0);
application.setAttribute("totalViewCount", counter);
}

counter.incrementAndGet();

→ Thread-safe, hiệu năng tốt hơn