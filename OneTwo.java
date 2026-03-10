import java.util.Scanner;

public class OneTwo {
    static int[] a;

    static void solve(int n, int max, int idx){
        if (n == 0) {
            System.out.print("(");
            for (int i = 0; i < idx; i++) {
                System.out.print(a[i]);
                if (i != idx - 1) {
                    System.out.print(" ");
                }
            }
            System.out.print(") ");
            return;
        }
        for (int i = Math.min(n, max); i >= 1; i--) {
            a[idx] = i;
            solve(n - i, i, idx + 1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n>=1 && n<=10){
            a = new int[n];
            solve(n, n, 0);
        }
        sc.close();
    }
}

// Đánh giá độ phức tạp thời gian:
// Thuật toán sử dụng đệ quy quay lui với độ phức tạp tổng quát
// là O(N*p(N)) trong đó:
// - p(N) là số cách phân tích số N
// - O(N) là chi phí để in mỗi cấu hình
// Với 1 <= N <= 10, số cách phân tích lớn nhất là p(10)=42
// Số vòng lặp in tối đa là N*p(N)=10*42=420

