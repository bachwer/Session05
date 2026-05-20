[Bài tập 1] Nguyên tắc cơ bản của REST

1. REST yêu cầu dùng danh từ (số nhiều) cho URL, không dùng động từ

Đúng.
Trong REST API, URL nên biểu diễn tài nguyên (resource) bằng danh từ số nhiều, còn hành động sẽ dùng HTTP Method.

* Ví dụ đúng: /students
* Ví dụ sai: /getStudents

2. Ví dụ API quản lý sinh viên

Ví dụ đúng

* GET /students
* POST /students

Ví dụ sai

* GET /getStudents
* POST /createStudent

3. Các phương thức HTTP

GET - Lấy dữ liệu - Không body
POST - Tạo dữ liệu - Có body
PUT - Cập nhật dữ liệu - có body
PATCH - Cập nhật một phần dữ liệu - có body
DELETE - Xóa dữ liệu - Thường không


4. Phân biệt PUT và PATCH

Giả sử sản phẩm ban đầu:
{ "id": 1, "name": "Bút bi", "price": 5000 }

Dùng PUT

PUT /products/1
Body:
{ "name": "Bút mực" }

Kết quả: { "id": 1, "name": "Bút mực", "price": 5000 }

Giải thích

* PUT: cập nhật/thay thế toàn bộ object.
* PATCH: chỉ cập nhật các trường được gửi lên.

5. HTTP Status Codes
200 OK - Thành công
201 Created - Đã tạo mới thành công
204 No Content - Thành công nhưng không có dữ liệu trả về
400 Bad Request - Yêu cầu không hợp lệ
404 Not Found - Không tìm thấy tài nguyên
500 Internal Server Error - Lỗi máy chủ








