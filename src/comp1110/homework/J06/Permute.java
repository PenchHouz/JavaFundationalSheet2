package comp1110.homework.J06;

import java.util.Scanner;

public class Permute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();
        char[] d = b.toCharArray();
        char[] f = a.toCharArray();
        if(f.length!=d.length){
            System.out.println("No");
        }else{
            for(int i =0;i<d.length;i++){
                boolean find = false;
                for(int j = 0;j<f.length;j++){
                    if(d[i]==f[j]){
                        find = true;
                        d[i]= ' ';
                        f[j]= ' ';
                        break;
                    }
                }
                if(!find){
                    System.out.println("No");
                    break;
                }else if (i==d.length-1) {
                    System.out.println("Yes");
                }
            }
        }

    }
}
