package comp1110.homework.J14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Names {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> it = new ArrayList<>();
        while (true) {
            if (sc.hasNext()) {
                it.add(sc.nextLine());
            } else {
                break;
            }
        }
        //Arrays.sort(new ArrayList[]{it});
        //Collections.sort(it);
        //Collections.reverse(it);
        for(int i = it.size()-1;i>=0;i--){
            System.out.println(it.get(i));
        }
    }
}
