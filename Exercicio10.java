package lista03;

public class Exercicio10 {
    public static void main(String[] args) {
        System.out.println(parOuImpar(7));
    }

    static String parOuImpar(int numero) {
        if (numero % 2 == 0) {
            return "PAR";
        }
        return "IMPAR";
    }
}
