package comp1110.homework.O01;

public class BMI {
    private String name;
    private double height;
    private double weight;
    BMI(String name, double height, double weight){
        this.height=height;
        this.name=name;
        this.weight=weight;
    }
    public double getBMI(){
        return this.weight/(this.height*this.height);
    }
    public String toString(){
        return this.name+" is "+this.height+"m tall and is "+this.weight+"Kg and has a BMI of "+this.getBMI()+"Kg/m^2";
    }
}
