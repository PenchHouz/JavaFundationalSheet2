package comp1110.homework.J06;

import java.util.Scanner;

public class Prime {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a>=0){
            for(int j = 2 ; j<a+1;j++){
                boolean pr = true;
                for(int i = j; i>1;i--){
                    if(j%i==0 && i!=1 && i!=j){
                        pr=false;
                        break;
                    }
                }
                if(pr){
                    System.out.println(j);
                }
            }
        }

    }
}
