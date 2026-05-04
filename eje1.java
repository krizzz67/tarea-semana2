import java.util.Scanner;

public class eje1 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        System.out.print("ingresa el primer numero: ");
        double n1 = leer.nextDouble();
        
        System.out.print("ingresa el segundo numero: ");
        double n2 = leer.nextDouble();
        
        
        System.out.println("suma = " + (n1 + n2));
        System.out.println("resta = " + (n1 - n2));
        System.out.println("producto = " + (n1 * n2));
        System.out.println("division = " + (n1 / n2));
    }
}
