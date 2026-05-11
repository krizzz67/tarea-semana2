public class pruebaeje2 {
    public static void main(String[] args) {
    private String n;
    private double n1, n2, n3;
    private double np;

    public pruebaeje2(String n, double n1, double n2, double n3, double np) {
        this.n = n;
        setn1(n1);
        setn2(n2);
        setn3(n3);
        setnp(np);
    }

    public String getn() { return n; }
    public double getn1() { return n1; }
    public double getn2() { return n2; }
    public double getn3() { return n3; }
    public double getnp() { return np; }

    public void setn(String n) {
        this.n = n;
    }

    public void setn1(double n1) {
        if (n1 < 0 || n1 > 100) {
            this.n1 = 0;
        } else {
            this.n1 = n1;
        }
    }

    public void setn2(double n2) {
        if (n2 < 0 || n2 > 100) {
            this.n2 = 0;
        } else {
            this.n2 = n2;
        }
    }

    public void setn3(double n3) {
        if (n3 < 0 || n3 > 100) {
            this.n3 = 0;
        } else {
            this.n3 = n3;
        }
    }

    public void setnp(double np) {
        if (np < 0 || np > 100) {
            this.np = 0;
        } else {
            this.np = np;
        }
    }

    public double calcularnp() {
        double promedio = (n1 + n2 + n3) / 3;
        return (promedio * 0.7) + (np * 0.3);
    }

    public String obtenerestado() {
        double notaFinal = calcularnp();
        if (notaFinal >= 90)
            return "exelente";
        else if (notaFinal >= 70)
            return "Aprobado";
        else if (notaFinal >= 60)
            return "Recuperacion";
        else
            return "Reprobado";
    }

    @Override
    public String toString() {
        return String.format("%-1s| nf: %.2f | %s", n, calcularnp(), obtenerestado());
    }
}
