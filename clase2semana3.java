import java.util.Scanner;

public class clase2semana3 {
    static int numero;
    public static void main(String[] args) {
        //par y par 
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite un numero entero: ");
        numero = scanner.nextInt();
        if(numero%2==0){
            System.out.println("El numero " + numero + " es par");
        }
        else{
            System.out.println("El numero " + numero + " es impar");
        }
        scanner.close();
    }
}

