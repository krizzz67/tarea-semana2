import java.util.Scanner;

public class eje3 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        System.out.print("numero 1: ");
        int a = leer.nextInt();
        
        System.out.print("numero 2: ");
        int b = leer.nextInt();
        
        System.out.print("numero 3: ");
        int c = leer.nextInt();
        
        int menor = a;
        if (b < menor) menor = b;
        if (c < menor) menor = c;
        
        int mayor = a;
        if (b > mayor) mayor = b;
        if (c > mayor) mayor = c;
        
        System.out.println("suma = " + (a + b + c));
        System.out.println("promedio = " + (a + b + c) / 3.0);
        System.out.println("producto = " + (a * b * c));
        System.out.println("menor = " + menor);
        System.out.println("mayor = " + mayor);
    }
}