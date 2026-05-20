[Bài tập 2] Thiết kế REST API hệ thống mượn sách



Chức năng: Lấy danh sách sách (có phân trang & lọc theo tác giả)
Method: GET
URL: /books
Query params: ?page=1&limit=10&author=…
Status thành công: 200 OK
Status lỗi: 400 Bad Request

Chức năng: Lấy chi tiết một sách
Method: GET
URL: /books/{id}
Query params: Không
Status thành công: 200 OK
Status lỗi: 404 Not Found

Chức năng: Thêm sách mới
Method: POST
URL: /books
Query params: Không
Status thành công: 201 Created
Status lỗi: 400 Bad Request

Chức năng: Cập nhật toàn bộ thông tin sách
Method: PUT
URL: /books/{id}
Query params: Không
Status thành công: 200 OK
Status lỗi: 404 Not Found

Chức năng: Cập nhật số lượng sách (chỉ 1 trường)
Method: PATCH
URL: /books/{id}
Query params: Không
Status thành công: 200 OK
Status lỗi: 400 Bad Request

Chức năng: Xóa sách
Method: DELETE
URL: /books/{id}
Query params: Không
Status thành công: 204 No Content
Status lỗi: 404 Not Found

Chức năng: Lấy danh sách thẻ mượn của một sách (sub-resource)
Method: GET
URL: /books/{id}/loans
Query params: ?page=1&limit=5
Status thành công: 200 OK
Status lỗi: 404 Not Found

Chức năng: Lấy danh sách tất cả thẻ mượn
Method: GET
URL: /loans
Query params: ?borrowerName=…
Status thành công: 200 OK
Status lỗi: 400 Bad Request

Chức năng: Tạo thẻ mượn mới
Method: POST
URL: /loans
Query params: Không
Status thành công: 201 Created
Status lỗi: 400 Bad Request

Chức năng: Lấy chi tiết một thẻ mượn
Method: GET
URL: /loans/{id}
Query params: Không
Status thành công: 200 OK
Status lỗi: 404 Not Found

Chức năng: Trả sách (cập nhật ngày trả)
Method: PATCH
URL: /loans/{id}
Query params: Không
Status thành công: 200 OK
Status lỗi: 404 Not Found

Chức năng: Xóa thẻ mượn
Method: DELETE
URL: /loans/{id}
Query params: Không
Status thành công: 204 No Content
Status lỗi: 404 Not Found


===================================================

Ví dụ request

Lấy tất cả sách của tác giả Nguyễn Nhật Ánh

GET /books?author=Nguyễn Nhật Ánh

Thêm sách mới
POST /books
Content-Type: application/json
{
    "title": "Mắt Biếc",
    "author": "Nguyễn Nhật Ánh",
    "year": 1990,
    "quantity": 5
}
Tạo thẻ mượn
POST /loans
Content-Type: application/json

{
    "bookId": 1,
    "borrowerName": "Nguyễn Văn A",
    "borrowDate": "2026-05-20"
}

PATCH /loans/1
Content-Type: application/json

{
    "returnDate": "2026-05-25"
}
