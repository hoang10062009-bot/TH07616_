package util;

public class TinhTong {

    public static final int MIN = 1;
    public static final int MAX = 1000;

    /**
     * Tính tổng các phần tử có giá trị trong khoảng [1, 1000] của mảng.
     * Phần tử ngoài khoảng bị bỏ qua. Mảng null -> ném IllegalArgumentException.
     */
    public static long tinhTong(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }
        long tong = 0;
        for (int x : arr) {
            if (x >= MIN && x <= MAX) {
                tong += x;
            }
        }
        return tong;
    }
}
