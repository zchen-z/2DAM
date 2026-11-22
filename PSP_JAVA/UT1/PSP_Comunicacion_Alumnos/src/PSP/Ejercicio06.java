package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejercicio06 {
    public static void main(String[] args) {
        String[][] comandos = {
            {"date"},
            {"ls", "carpetaQueNoExiste"},
            {"comandoInventado"},
            {"cat", "ficheroQueNoExiste.txt"},
            {"whoami"}
        };

        int correctos = 0;
        for (int i = 0; i < comandos.length; i++) {
            boolean ok = revisar(comandos[i]);
            if (ok) {
                correctos++;
            }
        }

        System.out.println("\nHan ido bien " + correctos + " de " + comandos.length + " comandos");
    }

    // Ejecuta un comando, muestra su línea de informe y devuelve true si terminó con código 0.
    public static boolean revisar(String[] comando) {
        boolean ok = false;
        String nombre = String.join(" ", comando);
        ProcessBuilder pb = new ProcessBuilder(comando);

        // La salida de error se mezcla con la normal: todo llega por getInputStream().
        pb.redirectErrorStream(true);

        try {
            Process p = pb.start();

            // Leemos TODA la salida (para no bloquear al hijo) y guardamos la primera línea.
            String primeraLinea = "";
            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    if (primeraLinea.isEmpty()) {
                        primeraLinea = linea;
                    }
                }
            }

            int codigo = p.waitFor();
            if (codigo == 0) {
                System.out.println("[OK] " + nombre);
                ok = true;
            } else {
                System.out.println("[FALLO " + codigo + "] " + nombre + " -> " + primeraLinea);
            }

        } catch (IOException e) {
            // El proceso ni siquiera llegó a crearse.
            System.out.println("[NO EXISTE] " + nombre);
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }

        return ok;
    }
}
