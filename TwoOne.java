import java.util.Scanner;

public class TwoOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();

            if (n >= 1 && n <= 999) { 
                int[] menhGia = {500, 100, 50, 10, 5, 1};
                
                for (int i = 0; i < menhGia.length; i++) {
                    int soLuong = n / menhGia[i];
                    if (soLuong > 0) {
                        System.out.println(soLuong + " " + menhGia[i]);
                        n = n % menhGia[i];
                    }
                }
            }
        }
        sc.close();
    }
}

// (a) Tư tưởng thuật toán Tham lam:
// Luôn ưu tiên chọn đồng tiền có mệnh giá lớn nhất có thể ở hiện tại 
// để trừ dần vào tổng số tiền cần đổi, cho đến khi hết tiền.

// (c) Đánh giá độ phức tạp thời gian:
// Mảng mệnh giá có số lượng phần tử cố định (6 phần tử).
// Vòng lặp for chỉ chạy tối đa 6 lần, các phép chia dư (%, /) tốn O(1).
// Do đó, tổng độ phức tạp thời gian là O(1).
// Thuật toán chạy cực nhanh và không phụ thuộc vào độ lớn của N.

// (d) Không áp dụng được cho dãy mệnh giá bất kỳ vì
// Tham lam chỉ đúng với một số hệ thống tiền tệ chuẩn mực. 
// Ví dụ với bộ {1, 3, 4} và cần đổi 6 nghìn:
// - Tham lam ra 3 tờ (4 + 1 + 1)
// - Tối ưu thực tế chỉ cần 2 tờ (3 + 3)