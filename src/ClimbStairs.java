public class ClimbStairs {
    public static int calcularManeiras(int n) {

        // Casos base: encerram as chamadas recursivas.
        if(n == 1) {
            return 1;
        }

        if (n == 2) {
            return 2;
        }

        // Caso recursivo: soma as soluções dos subproblemas
        return calcularManeiras(n - 1) + calcularManeiras(n - 2);
    }

    public static void main(String[] args) {

        System.out.println("Quantidade de maneiras de subir a escada:");
        System.out.println();

        System.out.println("1 degrau: " + calcularManeiras(1));
        System.out.println("2 degraus: " + calcularManeiras(2));
        System.out.println("3 degraus: " + calcularManeiras(3));
        System.out.println("4 degraus: " + calcularManeiras(4));
        System.out.println("5 degraus: " + calcularManeiras(5));
        System.out.println("6 degraus: " + calcularManeiras(6));
        System.out.println("10 degraus: " + calcularManeiras(10));
    }
}
