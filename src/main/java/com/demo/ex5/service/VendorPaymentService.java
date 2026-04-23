package com.demo.ex5.service;

import com.demo.ex5.model.OrderDetail;
import com.demo.ex5.model.Product;
import com.demo.ex5.model.Vendor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
//import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VendorPaymentService {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void processVendor(Vendor vendor, List<OrderDetail> items) {

        for (OrderDetail d : items) {

            Product p = entityManager.find(Product.class, d.getProduct().getId());

            if (p == null || p.getStock() < d.getQuantity()) {
                throw new RuntimeException("Lỗi kho vendor " + vendor.getName());
            }

            p.setStock(p.getStock() - d.getQuantity());
        }
    }
}