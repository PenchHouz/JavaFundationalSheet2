package comp1110.homework.J06;

import java.util.Scanner;

public class Ones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int d=0;
        if(a>=0){
            String b =Integer.toBinaryString(a);
            for(int i =0;i<b.length();i++){
                if(b.charAt(i)=='1'){
                    d+=1;
                }
            }
            System.out.println(d);
        }
    }
}
