package PSP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Ejercicio 7. Calculadora con bc
 * Consulta el enunciado en el documento de la batería de ejercicios.
 */
public class Ejercicio07 {

    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Expresión: ");
        String expresion = sc.nextLine();

        ProcessBuilder pb = new ProcessBuilder("bc", "-l");

        try {
            Process p = pb.start();
            try(PrintWriter pw = new PrintWriter(p.getOutputStream())){
                pw.println(expresion);
            }

            String resultado = "";
            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    resultado = resultado + linea;
                }
            }

            String errores = "";
            try (BufferedReader brErr = new BufferedReader(new InputStreamReader(p.getErrorStream()))) {
                String linea;
                while ((linea = brErr.readLine()) != null) {
                    errores = errores + linea;
                }
            }

            int codigo = p.waitFor();

            if (errores.isEmpty()) {
                System.out.println("Resultado: " + resultado);
            } else {
                System.out.println("Error de bc: " + errores);
                System.out.println("Código de salida: " + codigo);
            }
            
        } catch (IOException e) {
            System.out.println("No se pudo lanzar bc: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }

    }
}
