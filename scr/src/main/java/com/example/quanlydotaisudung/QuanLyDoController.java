package com.example.quanlydotaisudung;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;


@Controller
public class QuanLyDoController {

    @Autowired
    private VatPhamRepository vatPhamRepository;

    // 1. Giao diện hiển thị danh sách vật phẩm
    @GetMapping("/danh-sach")
    public String hienThiDanhSach(Model model) {
        List<VatPham> danhSach = vatPhamRepository.findAll();
        model.addAttribute("danhSachDo", danhSach);
        return "danh-sach-do";
    }

    // 2. Giao diện hiển thị Form để nhập thêm đồ mới
    @GetMapping("/them-moi")
    public String hienThiFormThemMoi(Model model) {
        model.addAttribute("vatPhamMoi", new VatPham());
        return "them-do-moi";
    }

    // 3. Xử lý lưu vật phẩm vào database khi nhấn nút submit từ Form
    @PostMapping("/luu-vat-pham")
    public String luuVatPham(@ModelAttribute("vatPhamMoi") VatPham vatPham) {
        vatPhamRepository.save(vatPham);
        return "redirect:/danh-sach";
    }
    // 4. API Xử lý xóa vật phẩm theo ID
    @GetMapping("/xoa/{id}")
    public String xoaVatPham(@PathVariable("id") Long id) {
        vatPhamRepository.deleteById(id);
        return "redirect:/danh-sach"; // Xóa xong tự động tải lại trang danh sách
    }
    // 5. Giao diện hiển thị Form sửa vật phẩm theo ID
    @GetMapping("/sua/{id}")
    public String hienThiFormSua(@PathVariable("id") Long id, Model model) {
        VatPham vatPham = vatPhamRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy vật phẩm với ID: " + id));
        model.addAttribute("vatPhamMoi", vatPham); // Dùng lại key vatPhamMoi để tận dụng form nhập
        return "sua-do"; // Trả về file sua-do.html
    }

    // 6. Xử lý cập nhật vật phẩm sau khi sửa xong
    @PostMapping("/cap-nhat/{id}")
    public String capNhatVatPham(@PathVariable("id") Long id, @ModelAttribute("vatPhamMoi") VatPham vatPham) {
        vatPham.setId(id); // Giữ nguyên ID cũ để đè dữ liệu mới lên
        vatPhamRepository.save(vatPham);
        return "redirect:/danh-sach";
    }


}

