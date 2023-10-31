package comp1110.homework.J09;

import java.util.ArrayList;
import java.util.function.IntPredicate;

public class TeenCount {
    public static int[] teenLess(int[] array){
        ArrayList<Integer> a = new ArrayList<>();

        for(int i : array){
            if(!applyPredicate(i,x-> (12<x && x<20))){
                a.add(i);

            }
        }
        int[] array1 = new int[a.size()];
        int index = 0;
        for (int i : a){
            array1[index] = i;
            index++;
        }
        return array1;
    }
    public static boolean applyPredicate(int i , IntPredicate intPredicate){
        return intPredicate.test(i);
    }
}
