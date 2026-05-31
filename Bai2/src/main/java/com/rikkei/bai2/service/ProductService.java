package com.rikkei.bai2.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public void addProduct(String productName, double price) {
        System.out.println("SERVICE THỰC THI: Đã thêm sản phẩm " + productName + " với giá " + price);
    }

    public void viewProduct(String productName) {
        System.out.println("SERVICE THUC THI: Dang xem chi tiet san pham " + productName);
    }
}
