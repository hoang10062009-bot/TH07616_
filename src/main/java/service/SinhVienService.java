package service;

import model.SinhVien;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {

    private final List<SinhVien> danhSach = new ArrayList<>();

    public void them(SinhVien sv) {
        validate(sv);
        danhSach.add(sv);
    }

    public SinhVien timTheoMa(String maSV) {
        for (SinhVien sv : danhSach) {
            if (sv.getMaSV().equals(maSV)) {
                return sv;
            }
        }
        return null;
    }

    /** Validate: các trường không được để trống, điểm 0-10. */
    public void validate(SinhVien sv) {
        if (sv == null) {
            throw new IllegalArgumentException("Sinh viên không được null");
        }
        if (isBlank(sv.getMaSV())) {
            throw new IllegalArgumentException("Mã SV không được để trống");
        }
        if (isBlank(sv.getTen())) {
            throw new IllegalArgumentException("Tên không được để trống");
        }
        if (isBlank(sv.getChuyenNganh())) {
            throw new IllegalArgumentException("Chuyên ngành không được để trống");
        }
        if (sv.getTuoi() <= 0) {
            throw new IllegalArgumentException("Tuổi phải lớn hơn 0");
        }
        if (sv.getKyHoc() <= 0) {
            throw new IllegalArgumentException("Kỳ học phải lớn hơn 0");
        }
        if (sv.getDiemTrungBinh() < 0 || sv.getDiemTrungBinh() > 10) {
            throw new IllegalArgumentException("Điểm phải từ 0 đến 10");
        }
    }

    /** Sửa 1 đối tượng sinh viên theo mã SV. Trả về true nếu sửa thành công. */
    public boolean sua(String maSV, SinhVien svMoi) {
        validate(svMoi);
        SinhVien cu = timTheoMa(maSV);
        if (cu == null) {
            throw new IllegalArgumentException("Không tìm thấy sinh viên có mã: " + maSV);
        }
        cu.setTen(svMoi.getTen());
        cu.setTuoi(svMoi.getTuoi());
        cu.setDiemTrungBinh(svMoi.getDiemTrungBinh());
        cu.setKyHoc(svMoi.getKyHoc());
        cu.setChuyenNganh(svMoi.getChuyenNganh());
        return true;
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
