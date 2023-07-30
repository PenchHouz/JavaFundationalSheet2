package comp1110.homework.J04;

import java.util.Scanner;

public class Name {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String names = sc.nextLine();
        System.out.println(names.toUpperCase());
        System.out.println(names.length());
    }
}
