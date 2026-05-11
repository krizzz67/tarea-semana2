import java.util.Scanner;

public class mayormenor {
    static int numero1, numero2 = 0;

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("digite el primer numero: ");
        numero1 = entrada.nextInt();
        System.out.println("digite el segundo numero: ");
        numero2 = entrada.nextInt();
        string resultado = (numero1 > numero2) ? "el numero mayor es " + numero1 : "El numero mayor es " + numero2;
        if (numero1 > numero2) {
            System.out.println("el numero mayor es " + numero1);
        } else {
            System.out.println("El numero mayor es " + numero2);
        }
        entrada.close();
    }
}

