package comp1110.homework.J14;

import java.util.HashMap;
import java.util.Scanner;

public class People {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String,Integer> hm = new HashMap<>();
        boolean f = true;
        String b = "";
        while(true){
            if(sc.hasNext()){
                if(f){
                    f=false;
                    b=sc.next();
                }else{
                    f=true;
                    hm.put(b,sc.nextInt());
                }
            }else{
                //b = sc.next();
                break;
            }
        }
        System.out.println(hm.get(b)==null? "unknown" : hm.get(b));
        //for(String a : hm.keySet()){
        //    System.out.println(a);
        //    System.out.println(hm.get(a));
        //}
    }
}
