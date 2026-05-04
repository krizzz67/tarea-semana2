import java.util.Scanner;

public class eje5 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        System.out.print("escribe un numero con 5 digitos: ");
        int num = leer.nextInt();
        
        int d1 = num / 10000;
        int d2 = (num / 1000) % 10;
        int d3 = (num / 100) % 10;
        int d4 = (num / 10) % 10;
        int d5 = num % 10;
        
        System.out.println(d1 + "   " + d2 + "   " + d3 + "   " + d4 + "   " + d5);
    }
}