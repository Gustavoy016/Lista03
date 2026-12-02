package lista03;

public class Exercicio08 {
    public static void main(String[] args) {
        System.out.println(maiorDeDois(8, 4));
    }

    static int maiorDeDois(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }
}
