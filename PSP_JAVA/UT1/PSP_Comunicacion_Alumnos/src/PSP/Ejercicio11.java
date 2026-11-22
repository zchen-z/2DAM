package PSP;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Ejercicio11 {
    public static void main(String[] args) {
        File entrada = new File("datos/notas.csv");
        File salida = new File("datos/notas_ordenadas.csv");

        ProcessBuilder pb = new ProcessBuilder("sort", "-t,", "-k2", "-rn");
        // El hijo lee y escribe directamente en los ficheros: Java no toca los datos.
        pb.redirectInput(entrada);
        pb.redirectOutput(salida);

        try {
            // 1. Ordenar
            int codigo = pb.start().waitFor();
            if (codigo != 0) {
                System.out.println("sort ha fallado con código " + codigo);
            } else {
                // 2. Leer el fichero ya ordenado y mostrar el podio
                String[] medallas = {"Oro", "Plata", "Bronce"};
                try (BufferedReader br = Files.newBufferedReader(Path.of("datos/notas_ordenadas.csv"))) {
                    int puesto = 0;
                    String linea;
                    while (puesto < 3 && (linea = br.readLine()) != null) {
                        String[] partes = linea.split(",");
                        System.out.println(medallas[puesto] + ": " + partes[0] + " (" + partes[1] + ")");
                        puesto++;
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }
    }
}
