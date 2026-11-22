package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Ejercicio 3. Saludo según la hora
 * Consulta el enunciado en el documento de la batería de ejercicios.
 */
public class Ejercicio03 {

    public static void main(String[] args) throws IOException, InterruptedException {
        int hora = -1;
        ProcessBuilder pb = new ProcessBuilder("date", "+%H");

        if (args.length > 0) {
            hora = Integer.parseInt(args[0]);
        } else {
            try {
                Process p = pb.start();

                try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                    hora = Integer.parseInt(br.readLine());
                }
                p.waitFor();

            } catch (IOException e) {
                System.out.println("No se pudo lanzar date: " + e.getMessage());
            } catch (InterruptedException e) {
                System.out.println("La espera fue interrumpida");
            }
        }

        if (hora >= 6 && hora <= 13) {
            System.out.println("Son las " + hora + ": Buenos días");
        } else if (hora >= 14 && hora <= 20) {
            System.out.println("Son las " + hora + ": Buenas tardes");
        } else if (hora >= 0 && hora <= 23) {
            System.out.println("Son las " + hora + ": Buenas noches");
        }

    }
}
