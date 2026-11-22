package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

public class HijoAdivina {
    public static void main(String[] args) {
        int secreto;
        if (args.length > 0) {
            secreto = Integer.parseInt(args[0]);   // para pruebas
        } else {
            secreto = 1 + new Random().nextInt(100);
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            boolean acertado = false;
            String linea;
            while (!acertado && (linea = br.readLine()) != null) {
                int intento = Integer.parseInt(linea.trim());

                if (intento < secreto) {
                    System.out.println("mayor");
                } else if (intento > secreto) {
                    System.out.println("menor");
                } else {
                    System.out.println("acertado");
                    acertado = true;
                }
                System.out.flush();
            }
        } catch (IOException e) {
            System.err.println("Error leyendo la entrada: " + e.getMessage());
        }
    }
}
