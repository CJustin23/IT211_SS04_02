Bảng so sánh
Tiêu chí	            POST                                                                    	PUT
Mục đích	    Tạo mới một tài nguyên phụ thuộc dưới một tập hợp (Collection).	    Tạo mới hoặc thay thế hoàn toàn tài nguyên tại một URI xác định.
Idempotent	    Không. Gửi 2 request trùng nhau sẽ tạo ra 2 tài nguyên khác nhau.	Có. Gửi cùng một request nhiều lần luôn cho ra một kết quả duy nhất.
Khi nào dùng	Khi Client chưa biết ID/URI của tài nguyên (Server tự sinh ID).	    Khi Client đã biết chính xác URI/ID của tài nguyên cần ghi đè.

Đồng nghiệp B đúng.
Lý do: Hệ thống tự sinh orderId nên Client không thể biết trước URI cụ thể khi tạo mới đơn hàng. Endpoint dạng /api/v1/orders (không kèm ID) bắt buộc phải dùng POST.