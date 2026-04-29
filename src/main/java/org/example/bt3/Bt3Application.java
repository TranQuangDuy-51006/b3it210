package org.example.bt3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Bt3Application {
// Input (Query Parameters từ URL)
//
//* userId: Long (id người dùng)
//* status: String (PROCESSING / CANCELLED / DELIVERED / ALL)
//* page: int (trang hiện tại, mặc định 0)
//* size: int (số bản ghi mỗi trang, mặc định 10)
//* sortBy: String (createdDate / totalAmount)
//* direction: String (asc / desc)
//
//Output (Model trả về View)
//
//* orders: danh sách đơn hàng (Page<Order>)
//* currentPage: trang hiện tại
//* totalPages: tổng số trang
//* totalItems: tổng số đơn hàng
//* status: trạng thái đang filter
//* sortBy: cột đang sort
//* direction: chiều sort
//
//🛠 Giải pháp sử dụng
//
//* Page → chứa dữ liệu + thông tin phân trang
//* Pageable → phân trang
//* Sort → sắp xếp
//
// Luồng xử lý
//Browser (URL)
//→ Controller (nhận tham số)
//→ Service (xử lý logic + validate bẫy)
//→ Repository (query bằng JPA)
//→ Controller (gắn vào Model)
//→ View (hiển thị)
    public static void main(String[] args) {
        SpringApplication.run(Bt3Application.class, args);
    }

}
