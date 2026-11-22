package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejercicio02 {
    public static void main(String[] args) {
        String usuario = ejecutar("whoami");
        String equipo = ejecutar("hostname");
        System.out.println("Usuario " + usuario + " en el equipo " + equipo);
    }

    // Lanza un comando y devuelve la primera línea de su salida (o null si no hay).
    public static String ejecutar(String comando) {
        String primeraLinea = null;
        ProcessBuilder pb = new ProcessBuilder(comando);

        try {
            Process p = pb.start();

            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                primeraLinea = br.readLine();
            }

            p.waitFor();

        } catch (IOException e) {
            System.out.println("No se pudo lanzar " + comando + ": " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }

        return primeraLinea;
    }
}
