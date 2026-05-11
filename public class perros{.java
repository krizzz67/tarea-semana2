public class perros{
    private String raza;
    private String nombre;
    private int edaed;
    public perros(String raza, String nombre, int edaed) {
        this.raza = raza;
        this.nombre = nombre;
        this.edaed = edaed;
    }

    public String perros() {
        return "perros{" +
                "raza='" + raza + '\'' +
                ", nombre='" + nombre + '\'' +
                ", edaed=" + edaed +
                '}';

    }
}
