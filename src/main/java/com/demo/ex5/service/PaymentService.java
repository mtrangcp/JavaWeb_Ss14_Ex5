package com.demo.ex5.service;

import com.demo.ex5.model.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class PaymentService {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void deposit(Long userId, double amount) {

        if (amount <= 0) {
            throw new RuntimeException("Số tiền không hợp lệ");
        }

        TypedQuery<Wallet> query = entityManager.createQuery(
                "FROM Wallet w WHERE w.userId = :uid", Wallet.class
        );
        query.setParameter("uid", userId);

        List<Wallet> list = query.getResultList();

        Wallet wallet;

        if (list.isEmpty()) {
            wallet = new Wallet();
            wallet.setUserId(userId);
            wallet.setBalance(amount);
            entityManager.persist(wallet);
        } else {
            wallet = list.get(0);
            wallet.setBalance(wallet.getBalance() + amount);
        }
    }

    public void showProducts() {

        List<Product> products = entityManager
                .createQuery("FROM Product", Product.class)
                .getResultList();

        for (Product p : products) {
            System.out.println(
                    p.getId() + ". " + p.getName() +
                            " | Stock: " + p.getStock() +
                            " | Vendor: " + p.getVendor().getName()
            );
        }
    }

    @Transactional
    public void checkout(Long userId, Long[] productIds, int[] quantities) {

        if (productIds.length != quantities.length) {
            throw new RuntimeException("Dữ liệu không hợp lệ");
        }

        // lấy ví
        Wallet wallet = entityManager
                .createQuery("FROM Wallet w WHERE w.userId = :uid", Wallet.class)
                .setParameter("uid", userId)
                .getSingleResult();

        Order order = new Order();
        order.setUserId(userId);
        order.setStatus(OrderStatus.PENDING);
        entityManager.persist(order);

        double total = 0;

        List<OrderDetail> details = new ArrayList<>();

        // kiểm tra + tạo order detail
        for (int i = 0; i < productIds.length; i++) {

            Product p = entityManager.find(Product.class, productIds[i]);

            if (p == null) {
                throw new RuntimeException("Sản phẩm không tồn tại");
            }

            if (p.getStock() < quantities[i]) {
                throw new RuntimeException("Không đủ hàng: " + p.getName());
            }

            OrderDetail d = new OrderDetail();
            d.setOrder(order);
            d.setProduct(p);
            d.setQuantity(quantities[i]);
            d.setPrice(p.getPrice());

            total += p.getPrice() * quantities[i];

            details.add(d);
        }

        if (wallet.getBalance() < total) {
            throw new RuntimeException("Không đủ tiền");
        }

        // -tien
        wallet.setBalance(wallet.getBalance() - total);

        // -kho
        for (OrderDetail d : details) {
            Product p = d.getProduct();
            p.setStock(p.getStock() - d.getQuantity());
            entityManager.persist(d);
        }

        order.setTotalAmount(total);
        order.setStatus(OrderStatus.SUCCESS);
    }

    // thong ke
    public void statistics() {

        Double revenue = entityManager
                .createQuery("SELECT SUM(o.totalAmount) FROM Order o WHERE o.status = :st", Double.class)
                .setParameter("st", OrderStatus.SUCCESS)
                .getSingleResult();

        Long count = entityManager
                .createQuery("SELECT COUNT(o) FROM Order o WHERE o.status = :st", Long.class)
                .setParameter("st", OrderStatus.SUCCESS)
                .getSingleResult();

        System.out.println("Tổng đơn thành công: " + (count == null ? 0 : count));
        System.out.println("Doanh thu: " + (revenue == null ? 0 : revenue));
    }
}