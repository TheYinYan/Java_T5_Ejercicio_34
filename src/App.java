public class App {
    public static void main(String[] args) throws Exception {
        int num1 = Integer.parseInt(System.console().readLine("Por favor, introduzca un número: "));
        int num2 = Integer.parseInt(System.console().readLine("Introduzca otro número: "));

        int aux1 = num1;
        int aux2 = num2;
        int numPar = 0;
        int numImpar = 0;
        int volteado1 = 0;
        int volteado2 = 0;

        while (aux1 > 0 || aux2 > 0) {
            int cifra1 = aux1 % 10;
            int cifra2 = aux2 % 10;

            volteado1 = volteado1 * 10 + cifra1;
            aux1 /= 10;

            volteado2 = volteado2 * 10 + cifra2;
            aux2 /= 10;
        }

        while (volteado1 > 0 || volteado2 > 0) {
            int cifra1 = volteado1 % 10;
            int cifra2 = volteado2 % 10;
            // Num1
            if (cifra1 % 2 == 0) {
                numPar = numPar * 10 + cifra1;

            } else {
                numImpar = numImpar * 10 + cifra1;
            }
            volteado1 /= 10;

            // Num2
            if (cifra2 % 2 == 0) {
                numPar = numPar * 10 + cifra2;
            } else {
                numImpar = numImpar * 10 + cifra2;
            }
            volteado2 /= 10;

        }
        System.out.printf("El número formado por los dígitos pares es %d%n", numPar);
        System.out.printf("El número formado por los dígitos impares es %d", numImpar);
    }
}
