package comp1110.homework.J01;
import java.util.Scanner;
public class Greet {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        String mes = "Hi ";
        String name = keyboard.nextLine();
        System.out.println(mes + name + "!");
    }
}
