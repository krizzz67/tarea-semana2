public class prueba_eje1 {
 run|debug
    public static void main (String[] args) {
       private string nombre;
       private string double s1, s2, s3;
       private string double proyecto;
       private double notafinal;
       public estudiantes (string nom, double s1, double s2, double s3, double proyecto) {
        nombre = nom;
           s1 = s1;
           s2 = s2;
           s3 = s3;
           proyecto = proyecto;
           calcularNotaFinal();
       }
         private void calcularNotaFinal() {
              double promedio = (s1 + s2 + s3) / 3;
              notafinal = (promedio * 0.7) + (proyecto * 0.30);

         }
         public string getnombre() {return nombre;}
         public double gets1() {return s1;}
         public double gets2() {return s2;}
         public double gets3() {return s3;}
         public double getproyecto() {return proyecto;}
         
         public double getnotafinal() {return notafinal;}
         public string getestado() {
             if (notafinal >= 60) {
                 return "Aprobado";
             } else {
                 return "Reprobado";
             }
         }
         public string tostring() {
            return string.format("Nombre: %s\nS1: %.2f\nS2: %.2f\nS3: %.2f\nProyecto: %.2f\nNota Final: %.2f\nEstado: %s",
                    nombre, s1, s2, s3, proyecto, notafinal, getestado());
         }
    }
}
