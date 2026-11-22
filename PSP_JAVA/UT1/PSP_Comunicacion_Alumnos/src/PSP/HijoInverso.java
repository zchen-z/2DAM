package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class HijoInverso {
    public static void main(String[] args) {
        // System.in es la entrada del hijo: está conectada al getOutputStream() del padre.
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String linea;
            // readLine() devuelve null cuando el padre cierra la entrada: entonces terminamos.
            while ((linea = br.readLine()) != null) {
                String alReves = new StringBuilder(linea).reverse().toString();
                System.out.println(alReves);
                // Sin flush la respuesta podría quedarse en el búfer y el padre esperaría para siempre.
                System.out.flush();
            }
        } catch (IOException e) {
            System.err.println("Error leyendo la entrada: " + e.getMessage());
        }
    }
}
