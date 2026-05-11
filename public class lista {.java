public class lista {
    static perros[] listaperros = new perros[3];

    public static void main(string[] args) {
listaperros[0] = new perros(raza:"labrador", nombre:"max", edad: 5);
listaperros[1] = new perros(raza:"bulldog", nombre:"bella", edad: 3);
listaperros[2] = new perros(raza:"poodle", nombre:"charlie", edad: 2);

system.out.println(x: "usando for tradicional");
for (int i = 0; i < listaperros.length; i++) {
    system.out.println(listaperros[i]);
}
system.out.println(x: "usando for mejorado");
