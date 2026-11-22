package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ejercicio09 {
    public static void main(String[] args) {
        ProcessBuilder pb = new ProcessBuilder("java", "-cp", "bin", "PSP.HijoInverso");
        Scanner sc = new Scanner(System.in);

        try {
            Process hijo = pb.start();

            // Abrimos los dos flujos UNA vez y los usamos durante toda la conversación.
            PrintWriter pw = new PrintWriter(hijo.getOutputStream());
            BufferedReader br = new BufferedReader(new InputStreamReader(hijo.getInputStream()));

            boolean seguir = true;
            while (seguir) {
                System.out.print("Frase (salir para terminar): ");
                String frase = sc.nextLine();

                if (frase.equalsIgnoreCase("salir")) {
                    seguir = false;
                } else {
                    // flush() envía la frase YA, pero deja la entrada del hijo abierta.
                    pw.println(frase);
                    pw.flush();

                    String respuesta = br.readLine();
                    System.out.println("Al revés: " + respuesta);

                    if (esPalindromo(frase)) {
                        System.out.println("Es un palíndromo");
                    } else {
                        System.out.println("No es un palíndromo");
                    }
                }
            }

            // Ahora sí cerramos: el hijo recibe null en readLine() y termina.
            pw.close();
            br.close();
            int codigo = hijo.waitFor();
            System.out.println("El hijo ha terminado con código " + codigo);

        } catch (IOException e) {
            System.out.println("No se pudo lanzar el hijo: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }

        sc.close();
    }

    // Compara la frase con su inversa, sin espacios y sin mayúsculas.
    public static boolean esPalindromo(String frase) {
        String limpia = frase.replace(" ", "").toLowerCase();
        String alReves = new StringBuilder(limpia).reverse().toString();
        return limpia.equals(alReves);
    }
}
