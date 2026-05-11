import java.util.Scanner;
public class tarea {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    String[] nombres = {"dante", "leon", "james"};
    System.out.println("bienvenido al programa de evaluacion :D");
    System.out.println("vamos a ingresar los datos de 3 personas");
    System.out.println();
    int i = 1;   
    while (i <= 3) {
       System.out.println("persona numero" + i + " (ejemplo: " + nombres[i-1] + ")"); 
       System.out.print("como se llama esta persona? ");
       String nombre = sc.nextLine();
       System.out.print("cuantos años tiene? " + nombre + "?:");
       int edad = sc.nextInt();
       System.out.print("cual es su calificacion (tiene que ser entre 0 y 100): ");
       double nota = sc.nextDouble();
       sc.nextLine();
       while (nota < 0 || nota > 100) {
        System.out.print("no leyo? la nota tiene que ser entre 0 y 100, intente de nuevo: ");
        nota = sc.nextDouble();
        sc.nextLine();
    }
       i++;
    }
    sc.close();
}
}
