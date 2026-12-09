package util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongTest {

    @Test
    @DisplayName("Mảng null -> ném exception")
    void mangNull() {
        assertThrows(IllegalArgumentException.class, () -> TinhTong.tinhTong(null));
    }

    @Test
    @DisplayName("Mảng rỗng -> 0")
    void mangRong() {
        assertEquals(0, TinhTong.tinhTong(new int[]{}));
    }

    // Giá trị biên của 1 phần tử: (giá trị, tổng mong đợi)
    @ParameterizedTest(name = "Một phần tử {0} -> tổng {1}")
    @CsvSource({
            "-1000, 0",
            "-1, 0",
            "0, 0",
            "1, 1",
            "2, 2",
            "500, 500",
            "999, 999",
            "1000, 1000",
            "1001, 0",
            "5000, 0"
    })
    void motPhanTu(int x, long expected) {
        assertEquals(expected, TinhTong.tinhTong(new int[]{x}));
    }

    @Test
    @DisplayName("Mảng toàn phần tử hợp lệ")
    void mangHopLe() {
        assertEquals(6, TinhTong.tinhTong(new int[]{1, 2, 3}));
        assertEquals(2001, TinhTong.tinhTong(new int[]{1, 1000, 1000}));
    }

    @Test
    @DisplayName("Mảng toàn phần tử ngoài khoảng -> 0")
    void mangToanKhongHopLe() {
        assertEquals(0, TinhTong.tinhTong(new int[]{-5, 0, 1001, 2000}));
    }

    @Test
    @DisplayName("Mảng lẫn lộn: chỉ cộng phần tử trong 1..1000")
    void mangLanLon() {
        assertEquals(1501, TinhTong.tinhTong(new int[]{0, 1, 500, 1000, 1001, -3}));
    }

    @Test
    @DisplayName("Số lượng lớn phần tử 1..1000 -> 500500")
    void tongTu1Den1000() {
        int[] arr = new int[1000];
        for (int i = 0; i < 1000; i++) arr[i] = i + 1;
        assertEquals(500500, TinhTong.tinhTong(arr));
    }
}
