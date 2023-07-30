package comp1110.homework.J04;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class ShiftCipher {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String or = sc.nextLine();
        int ti = sc.nextInt();
        char[] valuess = or.toCharArray();
        while(ti>25){
         ti-=25;
        }
        while(ti<0){
              ti+=25;
        }
        String answer ="";
        for (char v : valuess){
            if (Character.isAlphabetic(v)){
                int a = (int) v;
                int aa = a+ti;
                if (aa>122){
                    aa = 97+(aa-122-1);
                    answer+= (char) aa;
                }else if(aa>90 && a<91){
                    aa = 65+ (aa-90-1);
                    answer += (char) aa;
                }else{
                    answer += (char) aa;
                }
            }else{
                answer += v;
            }
        }
        System.out.println(answer);
    }


}
