package org.example.service;
import org.example.entity.SinhVien;
import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    List<SinhVien> listSV = new ArrayList<>();

    public void updateSV(SinhVien sv, String tenMoi, int tuoiMoi, float diemMoi, int kyMoi, String nganhMoi) {
        // Yêu cầu: Các trường không được để trống
        if (tenMoi.trim().isEmpty() || nganhMoi.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên và chuyên ngành không được để trống");
        }

        // Cập nhật thông tin
        sv.setTenSV(tenMoi);
        sv.setTuoi(tuoiMoi);
        sv.setDiemTB(diemMoi);
        sv.setHocKy(kyMoi);
        sv.setChuyenNganh(nganhMoi);
    }
}
