package comp1110.homework.J14;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Mean {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> it = new ArrayList<>();
        while (true){
            if(sc.hasNext()){
                it.add(sc.nextDouble());
            }else {
                break;
            }//if(!sc.hasNext()){
                //break;
            //}
            //try{
            //    it.add(sc.nextDouble());
            //}catch (NoSuchElementException e){
//
            //}
        }
        double i = 0;
        for(double j : it){
            i+=j;
        }
        System.out.println(i/it.size());
    }


}
