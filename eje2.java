import java.util.Scanner;

public class eje2 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        System.out.print("primer numero: ");
        int a = leer.nextInt();
        
        System.out.print("segundo numero: ");
        int b = leer.nextInt();
        
        if (a > b)
            System.out.println(a + " es mas grande");
        else if (b > a)
            System.out.println(b + " es mas grande");
        else
            System.out.println("son iguales");
    }
}