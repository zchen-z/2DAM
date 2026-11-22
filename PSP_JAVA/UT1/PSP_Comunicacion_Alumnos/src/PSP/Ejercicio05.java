package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Path;

public class Ejercicio05 {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Uso: java -cp bin PSP.Ejercicio05 <palabra> <fichero>");
        } else {
            buscar(args[0], args[1]);
        }
    }

    public static void buscar(String palabra, String fichero) {
        ProcessBuilder pb = new ProcessBuilder("grep", "-n", palabra, fichero);

        try {
            Process p = pb.start();
            int coincidencias = 0;

            // Salida normal: cada línea es "numero:texto".
            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    // Separamos solo por el primer ":", por si el texto también tiene ":".
                    String[] partes = linea.split(":", 2);
                    System.out.println("Línea " + partes[0] + ": " + partes[1]);
                    coincidencias++;
                }
            }

            // Salida de errores: aquí escribe grep si, por ejemplo, el fichero no existe.
            String errores = "";
            try (BufferedReader brErr = new BufferedReader(new InputStreamReader(p.getErrorStream()))) {
                String linea;
                while ((linea = brErr.readLine()) != null) {
                    errores = errores + linea;
                }
            }

            int codigo = p.waitFor();
            String nombreFichero = Path.of(fichero).getFileName().toString();

            switch (codigo) {
                case 0:
                    System.out.println("\"" + palabra + "\" aparece en " + coincidencias + " líneas");
                    break;
                case 1:
                    System.out.println("\"" + palabra + "\" no aparece en " + nombreFichero);
                    break;
                default:
                    System.out.println(errores);
            }

        } catch (IOException e) {
            System.out.println("No se pudo lanzar grep: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }
    }
}
