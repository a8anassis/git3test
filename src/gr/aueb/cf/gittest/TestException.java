package gr.aueb.cf.gittest;

import java.util.Scanner;

public class TestException {

    public static void main(String[] args) {
        int num = 0;
        Scanner sc = new Scanner(System.in);

        try {
            num = sc.nextInt();
        } catch (Exception e) {
            System.out.println("num: " + num + "Error: " + e.getMessage());
        } finally {
            System.out.println(num);
        }
    }
}
