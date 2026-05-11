public class fkbk {
public static void main(String[] args) {
java.util.Scanner sc = new java.util.Scanner(System.in);
System.out.println("Ingrese un numero entero positivo: ");
int numero = sc.nextInt();

int contador = 0;
int copia = numero;

while (copia > 0) {
    copia /= 10; // Eliminar el último dígito
    contador++;
}
System.out.println("El número " + numero + " tiene " + contador + " dígitos.");
sc.close();
}
}
