package PSP;

public class HijoPrimos {
    public static void main(String[] args) {
        int desde = Integer.parseInt(args[0]);
        int hasta = Integer.parseInt(args[1]);

        int contador = 0;
        for (int n = desde; n <= hasta; n++) {
            if (esPrimo(n)) {
                contador++;
            }
        }

        // Solo el resultado: el padre lo leerá con readLine() y lo convertirá con parseInt().
        System.out.println(contador);
    }

    public static boolean esPrimo(int n) {
        boolean primo = n >= 2;
        int d = 2;
        while (primo && d * d <= n) {
            if (n % d == 0) {
                primo = false;
            }
            d++;
        }
        return primo;
    }
}
