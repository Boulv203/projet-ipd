public class exo2 {
    public static void main(String[] args) {

        int sommePairs = 0;

        // 1 & 2 : Nombres de 1 à 20 + Pair/Impair
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " : Pair");
                sommePairs += i; // addition des nombres pairs
            } else {
                System.out.println(i + " : Impair");
            }
        }

        // 3 : Somme des nombres pairs
        System.out.println("Somme des nombres pairs entre 1 et 20 : " + sommePairs);

        // 4 : Multiples de 3 entre 1 et 30
        System.out.println("Multiples de 3 entre 1 et 30 :");
        for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }
    }
}