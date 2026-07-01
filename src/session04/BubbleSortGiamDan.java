package session04;

import java.util.Scanner;

public class BubbleSortGiamDan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 1. Khởi tạo mảng
        System.out.print("Nhập số lượng phần tử của mảng: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];

        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phần tử thứ " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }

        // 2. Thuật toán Bubble Sort giảm dần
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Nếu phần tử trước nhỏ hơn phần tử sau, đổi chỗ để giảm dần
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // 3. Hiển thị kết quả
        System.out.println("Mảng sau khi sắp xếp giảm dần:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        scanner.close();
    }
}
