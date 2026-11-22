package PSP;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Ejercicio12 {
    public static void main(String[] args) {
        File diario = new File("diario.log");

        try {
            // 1. Cabecera con la fecha. Sin comillas: el formato va entero en un solo argumento.
            ProcessBuilder fecha = new ProcessBuilder("date", "+=== %d/%m/%Y %H:%M:%S ===");
            fecha.redirectOutput(ProcessBuilder.Redirect.appendTo(diario));
            fecha.start().waitFor();

            // 2. La salida de ls -l, también al final del fichero.
            ProcessBuilder ls = new ProcessBuilder("ls", "-l");
            ls.redirectOutput(ProcessBuilder.Redirect.appendTo(diario));
            ls.start().waitFor();

            // 3. Leer el diario y buscar las cabeceras.
            int entradas = 0;
            String ultima = "";
            try (BufferedReader br = Files.newBufferedReader(Path.of("diario.log"))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    if (linea.startsWith("===")) {
                        entradas++;
                        ultima = linea;
                    }
                }
            }

            System.out.println("Entradas en diario.log: " + entradas);
            System.out.println("Última fecha añadida: " + ultima);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }
    }
}
