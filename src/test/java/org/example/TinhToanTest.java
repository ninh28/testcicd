package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TinhToanTest {

    TinhToan tinhtoan = new TinhToan();

    @Test
    void testCong() {
        // Phân vùng tương đương: Số dương
        assertEquals(10, tinhtoan.cong(5, 5));
        // Giá trị biên: Cộng với số 0
        assertEquals(5, tinhtoan.cong(5, 0));
        // Số âm
        assertEquals(-2, tinhtoan.cong(-5, 3));
    }

    @Test
    void testTru() {
        assertEquals(5, tinhtoan.tru(10, 5));
        assertEquals(-5, tinhtoan.tru(0, 5));
        assertEquals(0, tinhtoan.tru(5, 5));
    }

    @Test
    void testNhan() {
        assertEquals(25, tinhtoan.nhan(5, 5));
        // Giá trị biên: Nhân với 0
        assertEquals(0, tinhtoan.nhan(5, 0));
        assertEquals(-15, tinhtoan.nhan(5, -3));
    }

    @Test
    void testChia() {
        // Phép chia hết
        assertEquals(2, tinhtoan.chia(10, 5));
        // Phép chia lấy phần nguyên
        assertEquals(2, tinhtoan.chia(5, 2));
    }

    @Test
    void testChiaChoKhong() {
        // Kiểm tra ngoại lệ (Exception) khi chia cho 0 - Đây là kỹ thuật biên quan trọng
        assertThrows(ArithmeticException.class, () -> {
            tinhtoan.chia(10, 0);
        });
    }
}