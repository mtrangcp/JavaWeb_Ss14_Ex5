PHẦN 1 — KIẾN TRÚC
1. Entity cần có: Product,Vendor, Wallet, Order, OrderDetail
2. DATA FLOW
      Menu → Controller → Service → EntityManager → DB
3. Luồng thanh toán
   - User chọn sản phẩm
   - Tạo Order (PENDING)
   - Gọi PaymentService (transaction tổng)
     + Với từng Vendor:
         gọi sub-transaction
   - Nếu tất cả OK → SUCCESS
   - Nếu 1 fail → rollback toàn bộ

PHẦN 2 — TRANSACTION
Ý tưởng 
Transaction tổng: @Transactional(REQUIRED)
Mỗi vendor: REQUIRES_NEW