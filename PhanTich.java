package com.Ss8.Ex3;

public class PhanTich {
//    Phần 1: Phân tích I/O và Thiết kế giải pháp
//    1. Xác định Input/Output
//    Input: withdrawAmount (Long/Double) từ yêu cầu rút tiền của khách hàng.
//    Output: * Hợp lệ: Chấp nhận Request và đi tiếp vào logic trừ tiền.
//    Không hợp lệ: Trả về lỗi 400 Bad Request kèm thông báo vi phạm cụ thể (Vd: "Số tiền rút phải là bội số của 10.000 VNĐ").
//    2. Thiết kế giải pháp Custom Annotation
//    Thay vì dùng if-else gây "nát" Controller, ta sẽ tạo ra một Annotation tên là @MultipleOfTenThousand.
//    Ưu điểm: Tách biệt logic kiểm tra (Validator) khỏi logic điều hướng (Controller).
//    Tính tái sử dụng: Có thể áp dụng cho tính năng "Nạp tiền", "Chuyển tiền" sau này.
//    3. Sơ đồ logic kiểm tra (Validator Workflow)
//    Bước 1: Nhận giá trị value.
//    Bước 2 (Xử lý bẫy null): Theo Best Practice, Validator không nên chặn null. Ta sẽ để @NotNull xử lý việc đó. Nếu value == null, trả về true (hợp lệ cho validator này) để tránh lỗi NullPointerException.
//    Bước 3: Kiểm tra giá trị âm. Nếu value < 0 -> Trả về false.
//    Bước 4: Kiểm tra bội số. Thực hiện phép toán: value % 10000 == 0.
//    Bước 5: Trả về kết quả cuối cùng.
}
