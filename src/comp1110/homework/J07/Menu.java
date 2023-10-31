package comp1110.homework.J07;

import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter:\n" +
                "1 to find range of the scores\n" +
                "2 to find the maximum score\n" +
                "3 to find the second highest score");
        int i ;
        try{
            i = sc.nextInt();
            if(i>3 || i<1){
                System.out.println("Invalid Option Selected");
            }else{
                int size = sc.nextInt();
                int[] arrray = new int[size];
                for(int j = 0 ; j < size;j++){
                    arrray[j] = sc.nextInt();
                }
                switch (i){
                    case 1 :
                        System.out.println(findRange(arrray));
                        //findRange(arrray);
                        break;
                    case 2 :
                        System.out.println(getMax(arrray));
                        break;
                    case 3 :
                        int j = getSecondHighest(arrray);
                        if(j<0){
                            System.out.println("Invalid Option Selected");
                        }else {
                            System.out.println(j);
                        }
                }
            }
        } catch (Exception e) {
            System.out.println("Invalid Option Selected");

        }

    }
    public static int findRange(int[] array){
        if(array.length==1){
            return 0;
        }
        int high = array[0];
        int low = array[0];
        for(int i = 1;i<array.length;i++){
            if(array[i]>high){
                high=array[i];
            }if(array[i]<low){
                low=array[i];
            }
        }
        return high-low;
    }
    public static int getMax(int[] array){
        if(array.length==1){
            return array[0];
        }else{
            int high = array[0];
            for(int i = 1 ; i<array.length;i++){
                if(array[i]>high){
                    high=array[i];
                }
            }
            return high;
        }
    }
    public static int getSecondHighest(int[] array){
        if(array.length<2){
            return -1;
        }else{
            int high1,high2;
            if(array[0]<array[1]){
                high1=array[1];
                high2=array[0];
            }else{
                high1=array[0];
                high2=array[1];
            }
            if(array.length>2){
                for (int i = 2; i<array.length;i++){
                    if(high1<array[i]){
                        high2=high1;
                        high1=array[i];
                    }else if(high2<array[i]){
                        high2=array[i];
                    }
                }
            }
            return high2;
        }
    }
}
