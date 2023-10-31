package comp1110.homework.J12;

public class Exchange {
    public static <T> T[] swap(T[] a, int i, int j){
        if(i<0 || i >= a.length || j<0|| j>=a.length){
            return a;
        }if(i==j){
            return a;
        }
        T[] an = a.clone();
        an[j]=a[i];
        an[i]=a[j];
        return an;
    }
}
