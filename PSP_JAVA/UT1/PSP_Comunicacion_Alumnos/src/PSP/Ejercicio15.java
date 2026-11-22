package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Ejercicio15 {
    public static void main(String[] args) {
        // Si se pasa un número por args, se lo damos al hijo como secreto (para pruebas).
        String classpath = System.getProperty("java.class.path");
        List<String> comando = new ArrayList<>();
        comando.add("java");
        comando.add("-cp");
        comando.add(classpath);
        comando.add("PSP.HijoAdivina");
        if (args.length > 0) {
            comando.add(args[0]);
        }

        try {
            Process hijo = new ProcessBuilder(comando).start();
            PrintWriter pw = new PrintWriter(hijo.getOutputStream(), true);   // autoflush
            BufferedReader br = new BufferedReader(new InputStreamReader(hijo.getInputStream()));

            int minimo = 1;
            int maximo = 100;
            int intentos = 0;
            boolean acertado = false;

            while (!acertado) {
                // Búsqueda binaria: probar siempre el punto medio del intervalo posible.
                int intento = (minimo + maximo) / 2;
                pw.println(intento);
                intentos++;

                String respuesta = br.readLine();
                System.out.println("Intento " + intentos + ": " + intento + " -> " + respuesta);

                if (respuesta == null) {
                    System.out.println("El hijo ha terminado sin responder");
                    acertado = true;
                } else if (respuesta.equals("mayor")) {
                    minimo = intento + 1;   // el secreto está por encima
                } else if (respuesta.equals("menor")) {
                    maximo = intento - 1;   // el secreto está por debajo
                } else {
                    acertado = true;
                }
            }

            pw.close();
            br.close();
            hijo.waitFor();
            System.out.println("Adivinado en " + intentos + " intentos");

        } catch (IOException e) {
            System.out.println("No se pudo lanzar el hijo: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }
    }
}
