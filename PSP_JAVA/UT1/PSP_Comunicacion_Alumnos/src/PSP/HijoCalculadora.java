package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class HijoCalculadora {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            boolean seguir = true;
            String linea;
            while (seguir && (linea = br.readLine()) != null) {
                if (linea.trim().equals("fin")) {
                    seguir = false;
                } else {
                    System.out.println(calcular(linea));
                    // Sin flush la respuesta se queda en el búfer y el padre espera para siempre.
                    System.out.flush();
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo la entrada: " + e.getMessage());
        }
    }

    // Devuelve el resultado como texto o "ERROR" si la operación no es válida.
    public static String calcular(String linea) {
        String respuesta = "ERROR";
        String[] partes = linea.trim().split(" +");

        if (partes.length == 3) {
            try {
                double a = Double.parseDouble(partes[0]);
                double b = Double.parseDouble(partes[2]);

                switch (partes[1]) {
                    case "+":
                        respuesta = String.valueOf(a + b);
                        break;
                    case "-":
                        respuesta = String.valueOf(a - b);
                        break;
                    case "*":
                        respuesta = String.valueOf(a * b);
                        break;
                    case "/":
                        if (b != 0) {
                            respuesta = String.valueOf(a / b);
                        }
                        break;
                    default:
                        respuesta = "ERROR";
                }
            } catch (NumberFormatException e) {
                respuesta = "ERROR";
            }
        }

        return respuesta;
    }
}
