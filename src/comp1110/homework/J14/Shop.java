package comp1110.homework.J14;

import java.util.HashMap;

public class Shop {
    public Item[] items = new Item[10];
    public int index=0;
    public static class Item{
        public String name;
        public int left;
        public int price;
        public int rate;
        public int reorderdays;
        public Item(String name,int left,int price){
            this.left=left;
            this.name=name;
            this.price=price;
        }
        public Item(String name,int left,int price,int rate,int reorderdays){
            this.left=left;
            this.name=name;
            this.price=price;
            this.rate=rate;
            this.reorderdays=reorderdays;
        }
    }
    public void addItem(String name, int stock, int price){
        if(index== items.length){
            Item[] items = new Item[index*2];
            for(int i = 0; i<this.items.length;i++){
                items[i]=this.items[i];
            }
            this.items=items;
        }
        this.items[index]=new Item(name,stock,price);
        index++;
    }
    public int totalStockValue(){
        int j = 0;
        for (Item i : items){
            if(i!=null){
                j+=i.left*i.price;
            }
        }
        return j;
    }
    public void addItem(String name, int stock, int price, int rate, int reorderdays){
        if(index== items.length){
            Item[] items = new Item[index*2];
            for(int i = 0; i<this.items.length;i++){
                items[i]=this.items[i];
            }
            this.items=items;
        }
        this.items[index]=new Item(name,stock,price,rate,reorderdays);
        index++;
    }
    public HashMap reorder(){
        HashMap<String,Integer> hm = new HashMap<String, Integer>();
        for (Item i : items){
            if(i!=null){
                if(i.left-i.rate*i.reorderdays<1){
                    hm.put(i.name,7*i.rate-i.left);
                }
            }
        }
        return hm;
    }
}
