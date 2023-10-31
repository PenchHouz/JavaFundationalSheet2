package comp1110.homework.J14;

import java.lang.reflect.Array;
import java.util.*;

public class Cost {


    public class Item implements Comparable<Item>{
        String name;
        int cost;   // in cents
        public Item(String n, int c) {
            name = n;
            cost = c;
        }
        public String toString() {
            return name + " " + cost;
        }

        @Override
        public int compareTo(Item o) {
            if(cost!=o.cost){
                return Integer.compare(cost,o.cost);
            }else{
                return Character.compare(name.charAt(0),o.name.charAt(0));
            }
        }
    }
    HashMap<String, Item> map = new HashMap<>();
    public void addItem(String name, int cost){
        map.put(name, new Item(name,cost));
    }
    public void printCost(){
        StringBuilder sb= new StringBuilder();
        Item[] it = new Item[map.size()];
        int index = 0 ;
        for (String nam : map.keySet()){
            it[index] = map.get(nam);
            index++;
        }
        Arrays.sort(it);
        boolean start = true;
        for(Item i : it){
            if(!start){
                sb.append("\n");
            }
            start=false;
            sb.append(i.name);
            sb.append(" ");
            sb.append(i.cost);
        }
        System.out.println(sb.toString());
    }
    public int voucherWaste(int value){
        int start = 0;
        int[] it = new int[map.size()];
        int index = 0 ;
        for (String nam : map.keySet()){
            it[index] = map.get(nam).cost;
            index++;
        }
        return value-rec(0, 0, value,it);

    }
    private int rec(int i, int highest, int values, int[] cost){
        //int thisstate = highest;
        for(int j : cost){
            if(i+j<values){
                if(i+j>highest){
                    highest = rec(i+j,i+j,values,cost);
                }else {
                    highest = rec(i+j,highest,values,cost);
                }
            }
        }
        return highest;
    }
}
