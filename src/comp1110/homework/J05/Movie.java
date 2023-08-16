package comp1110.homework.J05;

import java.util.Scanner;

public class Movie {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int min = sc.nextInt();
        int a = min/60;
        int b = min%60;
        String c = (a>1 ? "hours" : "hour");
        String d = (b>1 ? "minutes" : "minute");
        String e = (a>0 ? c : "");
        String f = (b>0 ? d : "");
        System.out.println(name+" runs for "+(a>0 ? a+" "+e:"")+(a>0 && b>0 ? " and ":"")+ (b>0 ? b+" "+f : ""));
    }
}
