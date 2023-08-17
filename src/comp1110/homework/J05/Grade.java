package comp1110.homework.J05;

import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a<=49 && a>=0){
            System.out.println("N");
        }else if(a<=59 && a>=50){
            System.out.println("P");
        }else if(a<=69 && a>=60){
            System.out.println("C");
        }else if(a<=79 && a>=70){
            System.out.println("D");
        }else if(a<=100 && a>=80){
            System.out.println("HD");
        }else{
            System.out.println("Bad mark");
        }
    }
}
