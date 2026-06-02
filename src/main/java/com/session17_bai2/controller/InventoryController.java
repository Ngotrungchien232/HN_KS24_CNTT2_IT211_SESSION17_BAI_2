package com.session17_bai2.controller;

import com.session17_bai2.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private List<Product> danhSach = new ArrayList<>();
    private long idTiepTheo = 1;

    @GetMapping
    public ResponseEntity<List<Product>> layTatCa() {
        return ResponseEntity.ok(danhSach);
    }

    @PostMapping
    public ResponseEntity<String> themSanPham(@RequestBody Product product) {
        product.setId(idTiepTheo++);
        danhSach.add(product);
        return ResponseEntity.ok("Them san pham thanh cong");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> capNhatSoLuong(@PathVariable Long id,
                                                   @RequestParam int soLuong) {
        for (Product p : danhSach) {
            if (p.getId().equals(id)) {
                p.setSoLuong(soLuong);
                return ResponseEntity.ok("Cap nhat so luong thanh cong");
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> xoaSanPham(@PathVariable Long id) {
        boolean removed = danhSach.removeIf(p -> p.getId().equals(id));
        if (removed) return ResponseEntity.ok("Xoa san pham thanh cong");
        return ResponseEntity.notFound().build();
    }
}
