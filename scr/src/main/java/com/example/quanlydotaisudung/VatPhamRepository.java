package com.example.quanlydotaisudung;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VatPhamRepository extends JpaRepository<VatPham, Long> {
    // Thư viện JpaRepository sẽ tự động cung cấp các hàm save(), findAll(), deleteById() cho bạn
}
