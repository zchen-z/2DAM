package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejercicio04 {
    public static void main(String[] args) {
        String carpeta = "/usr/bin";
        if (args.length > 0) {
            carpeta = args[0];
        }

        ProcessBuilder pb = new ProcessBuilder("ls", "-S", carpeta);

        try {
            Process p = pb.start();
            System.out.println("Los 5 ficheros más grandes de " + carpeta + ":");

            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                int contador = 0;
                String linea;

                while(contador < 5 && (linea = br.readLine()) != null){
                    contador ++;
                    System.out.println(contador + "." + linea);
                }
            }
            // Ya no vamos a leer más: si sigue vivo, lo terminamos.
            if (p.isAlive()) {
                System.out.println("El hijo sigue vivo, lo terminamos con destroy()");
                p.destroy();
            }

            int codigo = p.waitFor();
            System.out.println("Código de salida: " + codigo);

        } catch (IOException e) {
            System.out.println("No se pudo lanzar ls: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }
    }
}
