import java.util.Scanner;

public class eje4 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        System.out.print("numero 1: ");
        int n1 = leer.nextInt();
        System.out.print("numero 2: ");
        int n2 = leer.nextInt();
        System.out.print("numero 3: ");
        int n3 = leer.nextInt();
        System.out.print("numero 4: ");
        int n4 = leer.nextInt();
        System.out.print("numero 5: ");
        int n5 = leer.nextInt();
        
        int min = n1;
        int max = n1;
        
        if (n2 < min) min = n2;
        if (n3 < min) min = n3;
        if (n4 < min) min = n4;
        if (n5 < min) min = n5;
        
        if (n2 > max) max = n2;
        if (n3 > max) max = n3;
        if (n4 > max) max = n4;
        if (n5 > max) max = n5;
        
        System.out.println("el menor es: " + min);
        System.out.println("el mayor es: " + max);
    }
}