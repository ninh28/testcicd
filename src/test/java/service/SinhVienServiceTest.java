package service;

import org.example.entity.SinhVien;
import org.example.service.SinhVienService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SinhVienServiceTest {
    SinhVienService service = new SinhVienService();
    @Test
    void testUpdateThanhCong() {
        SinhVien sv = new SinhVien("SV01", "An", 20, 8.0f, 3, "PTPM");
        service.updateSV(sv, "Bình", 21, 9.0f, 4, "UDPM");

        assertEquals("Bình", sv.getTenSV());
        assertEquals(21, sv.getTuoi());
        assertEquals("UDPM", sv.getChuyenNganh());
    }

    @Test
    void testUpdateTenTrong() {
        SinhVien sv = new SinhVien("SV01", "An", 20, 8.0f, 3, "PTPM");
        // Kiểm tra ném ra ngoại lệ khi để trống tên
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateSV(sv, "", 21, 9.0f, 4, "UDPM");
        });
    }

    @Test
    void testUpdateNganhTrong() {
        SinhVien sv = new SinhVien("SV01", "An", 20, 8.0f, 3, "PTPM");
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateSV(sv, "Bình", 21, 9.0f, 4, "");
        });
    }

    @Test
    void testUpdateDiemBienDuoi() {
        // Giá trị biên: điểm bằng 0
        SinhVien sv = new SinhVien("SV01", "An", 20, 8.0f, 3, "PTPM");
        service.updateSV(sv, "Bình", 21, 0f, 4, "UDPM");
        assertEquals(0f, sv.getDiemTB());
    }

    @Test
    void testUpdateDiemBienTren() {
        // Giá trị biên: điểm bằng 10
        SinhVien sv = new SinhVien("SV01", "An", 20, 8.0f, 3, "PTPM");
        service.updateSV(sv, "Bình", 21, 10f, 4, "UDPM");
        assertEquals(10f, sv.getDiemTB());
    }
}
