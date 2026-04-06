1. XSS là gì? Vì sao <c:out> an toàn hơn ${}?
   XSS (Cross-Site Scripting)

Là lỗ hổng cho phép attacker chèn mã JavaScript vào dữ liệu đầu vào, sau đó được render lại trên trình duyệt của người khác.

Ví dụ input:

<script>alert('xss')</script>
So sánh:
Cách 1 (KHÔNG an toàn)
${keyword}

Output HTML:

<script>alert('xss')</script>

→ Trình duyệt thực thi script → popup → bị hack

Cách 2 (AN TOÀN)
<c:out value="${keyword}" escapeXml="true"/>

Output HTML:

&lt;script&gt;alert('xss')&lt;/script&gt;

→ Trình duyệt hiển thị text thuần
→ không thực thi

Kết luận:
${}: chỉ in ra value (không escape)
<c:out>: escape HTML → chống XSS

→ Luôn dùng <c:out> cho dữ liệu user nhập

2. So sánh <c:if> và <c:choose>
   <c:if>
   Dùng cho điều kiện đơn giản (1 nhánh)
   <c:if test="${price == 0}">
   <c:choose>
   Giống if - else if - else
   <c:choose>
   <c:when test="..."/>
   <c:otherwise/>
   </c:choose>
   Áp dụng trong bài:
   Giá vé:
   Có 2 trường hợp: miễn phí / có giá
   → có thể dùng <c:if> hoặc <c:choose>
   Vé còn lại:
   Có 3 trạng thái:
   = 0 → HẾT VÉ
   < 10 → Sắp hết

= 10 → Bình thường

→ Bắt buộc dùng <c:choose>

3. <c:url> giải quyết vấn đề gì?
   Hardcode:
   href="/events/1/book"
   Vấn đề:

Nếu deploy app với context path:

/ticketing

URL đúng phải là:

/ticketing/events/1/book

→ Hardcode sẽ bị sai → lỗi 404

<c:url>:
<c:url value="/events/${event.id}/book"/>

→ Tự động thêm context path:

/ticketing/events/1/book
Kết luận:

→ <c:url> giúp:

Không hardcode path
Tự động đúng với mọi môi trường deploy