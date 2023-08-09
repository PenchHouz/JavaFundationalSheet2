package comp1110.homework.J06;

import java.util.Scanner;

public class Even {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        for(int i = 1; i<a+1;i++){
            if(i%2 == 0){
                System.out.println(i);
            }
        }
    }
}
