package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejercicio14 {

    static String[][] rangos = {
        {"1", "3000000"},
        {"3000001", "6000000"},
        {"6000001", "9000000"}
    };

    public static void main(String[] args) {
        try {
            long t1 = secuencial();
            long t2 = paralela();
            System.out.printf("%nLa versión paralela es %.2f veces más rápida%n", (double) t1 / t2);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }
    }

    // Secuencial: lanzar un hijo, leer su resultado y lanzar el siguiente.
    public static long secuencial() throws IOException, InterruptedException {
        System.out.println("--- Secuencial ---");
        long inicio = System.currentTimeMillis();
        int total = 0;

        for (int i = 0; i < rangos.length; i++) {
            Process hijo = lanzar(rangos[i]);
            int primos = leerResultado(hijo);
            System.out.println("Hijo " + (i + 1) + " (" + rangos[i][0] + "-" + rangos[i][1] + "): " + primos + " primos");
            total = total + primos;
        }

        long tiempo = System.currentTimeMillis() - inicio;
        System.out.println("Total: " + total + " primos en " + tiempo + " ms");
        return tiempo;
    }

    // Paralela: lanzar los tres y después recoger los resultados.
    public static long paralela() throws IOException, InterruptedException {
        System.out.println("\n--- Paralela ---");
        long inicio = System.currentTimeMillis();

        Process[] hijos = new Process[rangos.length];
        for (int i = 0; i < rangos.length; i++) {
            hijos[i] = lanzar(rangos[i]);
        }

        int total = 0;
        for (int i = 0; i < hijos.length; i++) {
            int primos = leerResultado(hijos[i]);
            System.out.println("Hijo " + (i + 1) + " (" + rangos[i][0] + "-" + rangos[i][1] + "): " + primos + " primos");
            total = total + primos;
        }

        long tiempo = System.currentTimeMillis() - inicio;
        System.out.println("Total: " + total + " primos en " + tiempo + " ms");
        return tiempo;
    }

    public static Process lanzar(String[] rango) throws IOException {
        String classpath = System.getProperty("java.class.path");
        return new ProcessBuilder("java", "-cp", classpath, "PSP.HijoPrimos", rango[0], rango[1]).start();
    }

    // Lee la única línea que escribe el hijo y espera a que termine.
    public static int leerResultado(Process hijo) throws IOException, InterruptedException {
        int primos;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(hijo.getInputStream()))) {
            primos = Integer.parseInt(br.readLine().trim());
        }
        hijo.waitFor();
        return primos;
    }
}
