package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ejercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Texto: ");
        String original = sc.nextLine();

        String cifrado = rot13(original);
        System.out.println("Cifrado:    " + cifrado);

        // Aplicar ROT13 dos veces devuelve el texto original.
        String descifrado = rot13(cifrado);
        System.out.println("Descifrado: " + descifrado);

        if (original.equals(descifrado)) {
            System.out.println("Coincide con el original");
        } else {
            System.out.println("NO coincide con el original");
        }
    }

    // Envía el texto a tr y devuelve lo que responde. Cada llamada lanza un proceso nuevo.
    public static String rot13(String texto) {
        String resultado = "";
        // Sin comillas: ProcessBuilder no usa la shell.
        ProcessBuilder pb = new ProcessBuilder("tr", "A-Za-z", "N-ZA-Mn-za-m");

        try {
            Process p = pb.start();

            // Enviamos el texto y cerramos para que tr sepa que no hay más.
            try (PrintWriter pw = new PrintWriter(p.getOutputStream())) {
                pw.println(texto);
            }

            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    resultado = resultado + linea;
                }
            }

            p.waitFor();

        } catch (IOException e) {
            System.out.println("No se pudo lanzar tr: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }

        return resultado;
    }
}
