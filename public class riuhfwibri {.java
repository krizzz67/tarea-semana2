public class riuhfwibri {
    public static void main(String[] args) {
        scanner sc = new scanner (system.in);
        int numero;

        do {
            system.out.println("digite um numero");
            numero = sc.nextint();
            
            if (numero <= 0) {
                system.out.println("numero invalido, tente novamente");
            }

        } while (numero <= 0);
        System.out.println("o numero digitado foi: " + numero);
    }
}
