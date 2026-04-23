package com.demo.ex5;

import com.demo.ex5.service.PaymentService;

import java.util.Scanner;

public class MenuConsole {

    private final PaymentService paymentService = new PaymentService(); // FIX
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n===== RIKKEI FLASH PAYMENT =====");
            System.out.println("1. Nạp tiền ví");
            System.out.println("2. Xem sản phẩm");
            System.out.println("3. Thanh toán");
            System.out.println("4. Thống kê");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> napTien();
                case 2 -> xemSanPham();
                case 3 -> thanhToan();
                case 4 -> thongKe();
                case 5 -> {
                    System.out.println("Thoát...");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.print("Nhập số hợp lệ: ");
            }
        }
    }

    private void napTien() {
        try {
            System.out.print("Nhập userId: ");
            Long userId = Long.parseLong(scanner.nextLine());

            System.out.print("Nhập số tiền: ");
            double amount = Double.parseDouble(scanner.nextLine());

            if (amount <= 0) {
                System.out.println("Số tiền không hợp lệ!");
                return;
            }

            paymentService.deposit(userId, amount);

            System.out.println("Nạp tiền thành công!");

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // ================== XEM SẢN PHẨM ==================
    private void xemSanPham() {
        System.out.println("=== DANH SÁCH SẢN PHẨM ===");

        paymentService.showProducts();
    }

    private void thanhToan() {
        try {
            System.out.print("Nhập userId: ");
            Long userId = Long.parseLong(scanner.nextLine());

            System.out.print("Nhập số lượng sản phẩm: ");
            int n = Integer.parseInt(scanner.nextLine());

            if (n <= 0) {
                System.out.println("Số lượng không hợp lệ!");
                return;
            }

            System.out.println("Nhập danh sách sản phẩm:");

            // bạn có thể thay bằng List<OrderDetail> nếu đã build entity
            Long[] productIds = new Long[n];
            int[] quantities = new int[n];

            for (int i = 0; i < n; i++) {
                System.out.print("ProductId " + (i + 1) + ": ");
                productIds[i] = Long.parseLong(scanner.nextLine());

                System.out.print("Quantity " + (i + 1) + ": ");
                quantities[i] = Integer.parseInt(scanner.nextLine());

                if (quantities[i] <= 0) {
                    System.out.println("Số lượng không hợp lệ!");
                    return;
                }
            }

            System.out.println("Đang xử lý thanh toán...");

            paymentService.checkout(userId, productIds, quantities);

            System.out.println("Thanh toán thành công!");

        } catch (Exception e) {
            System.out.println("Thanh toán thất bại: " + e.getMessage());
        }
    }

    private void thongKe() {
        System.out.println("=== THỐNG KÊ ===");

        paymentService.statistics(); // FIX
    }
}