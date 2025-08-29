package iuh.fit.se;
/**
 * @description: Main.java - TODO
 * @author: think
 * @version: 1.0
 * @created: Aug 29, 2025 9:55:52 PM
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập chiều dài: ");
        double length = sc.nextDouble();
        System.out.print("Nhập chiều rộng: ");
        double width = sc.nextDouble();

        try {
            Rectangle rect = new Rectangle(length, width);
            System.out.println(rect);
            System.out.println("Chu vi: " + rect.getPerimeter());
            System.out.println("Diện tích: " + rect.getArea());
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }

        sc.close();
    }
}
