package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejercicio01 {
    public static void main(String[] args) {
        ProcessBuilder pb = new ProcessBuilder("echo", "Hola desde el hijo");

        try {
            Process hijo = pb.start();

            // getInputStream() es la salida del hijo. BufferedReader nos deja leerla línea a línea.
            BufferedReader br = new BufferedReader(new InputStreamReader(hijo.getInputStream()));

            // readLine() devuelve null cuando el hijo cierra su salida (ha terminado de escribir).
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println("[HIJO] " + linea);
            }
            br.close();

            // Primero leer, después esperar.
            int codigo = hijo.waitFor();
            System.out.println("Código de salida: " + codigo);

        } catch (IOException e) {
            System.out.println("No se pudo lanzar el proceso: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }
    }
}
