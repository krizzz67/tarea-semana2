import java.util.Scanner;

public class tareasemana3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombresEjemplo = {"leon", "dante", "james"};
        System.out.println("   bienvenido al programa de evaluacion   ");
        System.out.println("vamos a ingresar los datos de 3 personas");
        System.out.println();
        int i = 1;
        while (i <= 3) {
            System.out.println("persona numero " + i + " (ejemplo: " + nombresEjemplo[i - 1] + ")");
            System.out.print("como se llama esta persona?: ");
            String nombre = sc.nextLine();

            System.out.print("cuantos años tiene " + nombre + "?: "); //gmnkklmmjnjnjanos
            int edad = sc.nextInt();

            System.out.print("su calificacion (tiene que ser entre 0 y 100): ");
            double nota = sc.nextDouble();
            sc.nextLine();

            while (nota < 0 || nota > 100) {
                System.out.println("no leyo? es de 0 a 100, intentalo de nuevo: ");
                nota = sc.nextDouble();
                sc.nextLine();
            }

            String estadoEdad;

            if (edad >= 18) {
                estadoEdad = "usted es mayor de edad";
            } else {
                estadoEdad = "usted menor de edad";
            }

            String resultado;
            if (nota >= 90) {
                resultado = "wow omg excelente!!! " + nombre;
            } else if (nota >= 80) {
                resultado = "increible";
            } else if (nota >= 70) {
                resultado = "normal, estudie mas";
            } else if (nota >= 60) {
                resultado = "nefasto";
            } else {
                resultado = "desastroso, nocivo, pesimo, infausto, adverso, fatidico, lamentable, catatrofico, desagradable, deplorable, siniestro, funebre, desolador -reprobo";
            }

            System.out.println();
            System.out.println("** resumen de " + nombre + " **");
            System.out.println("nombre: " + nombre);
            System.out.println("edad: " + edad + " anos -> " + estadoEdad);
            System.out.println("calificacion: " + nota + " -> " + resultado);
            System.out.println();

            
            i++;//?????
        }
        System.out.println("byeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee");


        sc.close();




    }
}

