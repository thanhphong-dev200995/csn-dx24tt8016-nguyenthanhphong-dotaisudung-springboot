package com.example.quanlydotaisudung;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class VatPham {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String ten;
    private String danhMuc;
    private String tinhTrang;
    private String nguoiQuyenGop;
    private String maSoSinhVien; // Cột mới thêm vào đây

    public VatPham() {}

    public VatPham(String ten, String danhMuc, String tinhTrang, String nguoiQuyenGop, String maSoSinhVien) {
        this.ten = ten;
        this.danhMuc = danhMuc;
        this.tinhTrang = tinhTrang;
        this.nguoiQuyenGop = nguoiQuyenGop;
        this.maSoSinhVien = maSoSinhVien;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTen() { return ten; }
    public void setTen(String ten) { this.ten = ten; }
    public String getDanhMuc() { return danhMuc; }
    public void setDanhMuc(String danhMuc) { this.danhMuc = danhMuc; }
    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) { this.tinhTrang = tinhTrang; }
    public String getNguoiQuyenGop() { return nguoiQuyenGop; }
    public void setNguoiQuyenGop(String nguoiQuyenGop) { this.nguoiQuyenGop = nguoiQuyenGop; }
    public String getMaSoSinhVien() { return maSoSinhVien; }
    public void setMaSoSinhVien(String maSoSinhVien) { this.maSoSinhVien = maSoSinhVien; }
}
