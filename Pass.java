package HW_03_03;

import java.util.Scanner;

public class Pass {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter password: ");
        String password = sc.nextLine();

        while (password.length() < 8) {
            System.out.println("wrong password");
            password = sc.nextLine();
        }

        for (int i = 0; i < password.length(); i++) {

        }

        }
    }


