package service;

import model.SinhVien;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {

    private SinhVienService service;

    @BeforeEach
    void setUp() {
        service = new SinhVienService();
        service.them(new SinhVien("PH001", "Nguyen Van A", 20, 5.0f, 3, "Ung dung phan mem"));
    }

    private SinhVien svMoi(float diem) {
        return new SinhVien("PH001", "Nguyen Van B", 21, diem, 4, "Lap trinh Java");
    }
    @ParameterizedTest(name = "Sửa điểm {0} -> hợp lệ")
    @CsvSource({"0", "0.1", "5", "9.9", "10"})
    @DisplayName("Điểm hợp lệ -> sửa thành công")
    void suaDiemHopLe(float diem) {
        assertTrue(service.sua("PH001", svMoi(diem)));
        SinhVien sv = service.timTheoMa("PH001");
        assertEquals(diem, sv.getDiemTrungBinh());
        assertEquals("Nguyen Van B", sv.getTen());
        assertEquals(21, sv.getTuoi());
        assertEquals(4, sv.getKyHoc());
    }

    @ParameterizedTest(name = "Sửa điểm {0} -> không hợp lệ")
    @CsvSource({"-100", "-1", "-0.1", "10.1", "11", "100"})
    @DisplayName("Điểm không hợp lệ -> ném exception, dữ liệu không đổi")
    void suaDiemKhongHopLe(float diem) {
        assertThrows(IllegalArgumentException.class, () -> service.sua("PH001", svMoi(diem)));
        assertEquals(5.0f, service.timTheoMa("PH001").getDiemTrungBinh());
    }

    @Test
    @DisplayName("Sửa sinh viên không tồn tại -> exception")
    void suaKhongTonTai() {
        assertThrows(IllegalArgumentException.class, () -> service.sua("PH999", svMoi(8)));
    }

    @Test
    @DisplayName("Sửa với đối tượng null -> exception")
    void suaNull() {
        assertThrows(IllegalArgumentException.class, () -> service.sua("PH001", null));
    }
    @ParameterizedTest(name = "Mã SV rỗng [{0}]")
    @ValueSource(strings = {"", "   "})
    void maSvTrong(String ma) {
        SinhVien sv = new SinhVien(ma, "A", 20, 5, 1, "IT");
        assertThrows(IllegalArgumentException.class, () -> service.validate(sv));
    }

    @Test
    void maSvNull() {
        SinhVien sv = new SinhVien(null, "A", 20, 5, 1, "IT");
        assertThrows(IllegalArgumentException.class, () -> service.validate(sv));
    }

    @ParameterizedTest(name = "Tên rỗng [{0}]")
    @ValueSource(strings = {"", "   "})
    void tenTrong(String ten) {
        SinhVien sv = new SinhVien("PH001", ten, 20, 5, 1, "IT");
        assertThrows(IllegalArgumentException.class, () -> service.validate(sv));
    }

    @Test
    void tenNull() {
        SinhVien sv = new SinhVien("PH001", null, 20, 5, 1, "IT");
        assertThrows(IllegalArgumentException.class, () -> service.validate(sv));
    }

    @ParameterizedTest(name = "Chuyên ngành rỗng [{0}]")
    @ValueSource(strings = {"", "   "})
    void chuyenNganhTrong(String cn) {
        SinhVien sv = new SinhVien("PH001", "A", 20, 5, 1, cn);
        assertThrows(IllegalArgumentException.class, () -> service.validate(sv));
    }

    @Test
    void chuyenNganhNull() {
        SinhVien sv = new SinhVien("PH001", "A", 20, 5, 1, null);
        assertThrows(IllegalArgumentException.class, () -> service.validate(sv));
    }

    @Test
    @DisplayName("Dữ liệu đầy đủ -> validate không ném exception")
    void duLieuHopLe() {
        SinhVien sv = new SinhVien("PH001", "A", 20, 5, 1, "IT");
        assertDoesNotThrow(() -> service.validate(sv));
    }
}
