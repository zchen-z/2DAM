package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Ejercicio10 {
    public static void main(String[] args) {
        String[] operaciones = {"3 + 4", "10 / 4", "6 * 7", "8 / 0", "hola + 2", "5 ^ 2", "20 - 25"};

        // Mismo classpath que el padre, así el hijo se encuentra desde IntelliJ, VS Code o la terminal.
        String classpath = System.getProperty("java.class.path");
        ProcessBuilder pb = new ProcessBuilder("java", "-cp", classpath, "PSP.HijoCalculadora");

        try {
            Process hijo = pb.start();
            PrintWriter pw = new PrintWriter(hijo.getOutputStream());
            BufferedReader br = new BufferedReader(new InputStreamReader(hijo.getInputStream()));

            int errores = 0;
            for (int i = 0; i < operaciones.length; i++) {
                // Enviar una operación y esperar su respuesta antes de mandar la siguiente.
                pw.println(operaciones[i]);
                pw.flush();
                String respuesta = br.readLine();

                System.out.println(operaciones[i] + " = " + respuesta);
                if (respuesta.equals("ERROR")) {
                    errores++;
                }
            }

            // Regla del protocolo para terminar.
            pw.println("fin");
            pw.flush();
            pw.close();
            br.close();

            int codigo = hijo.waitFor();
            System.out.println("\nOperaciones no válidas: " + errores);
            System.out.println("El hijo ha terminado con código " + codigo);

        } catch (IOException e) {
            System.out.println("No se pudo lanzar el hijo: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }
    }
}
