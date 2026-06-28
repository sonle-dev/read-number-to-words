package practice;

import java.util.Scanner;

public class ReadNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập vào một số có 3 chữ số (100-999): ");
        int n = scanner.nextInt();
        
        if (n < 100 || n > 999) {
            System.out.println("Số nhập vào không hợp lệ.");
        } else {

            String[] tenSo = {"không", "một", "hai", "ba", "bốn", "năm", "sáu", "bảy", "tám", "chín"};


            int hundreds = n / 100;
            int tens = (n % 100) / 10;
            int units = n % 10;

            String ketQua = "";

            String chuDau = tenSo[hundreds];
            ketQua += chuDau.substring(0, 1).toUpperCase() + chuDau.substring(1) + " trăm";


            if (tens == 0) {
                if (units != 0) {
                    ketQua += " lẻ";
                }
            } else if (tens == 1) {
                ketQua += " mười";
            } else {
                ketQua += " " + tenSo[tens] + " mươi";
            }


            if (units != 0) {
                if (units == 5 && tens > 0) {
                    ketQua += " lăm";
                } else {
                    ketQua += " " + tenSo[units];
                }
            }
            System.out.println(ketQua);
        }

        scanner.close();
    }
}