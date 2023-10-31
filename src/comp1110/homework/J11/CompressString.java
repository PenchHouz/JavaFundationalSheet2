package comp1110.homework.J11;

import java.util.ArrayList;
import java.util.Scanner;


public class CompressString {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String insss = sc.nextLine();
        char[] aa = insss.toCharArray();
        StringBuilder sb = new StringBuilder();
        boolean start = true;
        char b = 0 ;
        int counter = 0;
        boolean same = false;
        for(char a : aa){
            if(start){
                start=false;
                sb.append(a);
                b = a;
            }else{
                if(b==a){
                    if(!same){
                        same=true;
                        counter+=2;
                    }else {
                        counter++;
                    }
                }else {
                    if(same){
                        sb.append(counter);
                        sb.append(a);
                        same=false;
                        counter=0;
                    }else{
                        sb.append(a);
                    }
                }
                b=a;
            }
        }
        if(counter!=0){
            sb.append(counter);
        }
        System.out.println(sb.toString());


    }
}
