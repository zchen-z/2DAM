package PSP;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Ejercicio13 {
    public static void main(String[] args) {
        try {
            contarDistintas();
            System.out.println();
            masFrecuentes();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida");
        }
    }

    // tr -cs 'A-Za-z' '\n' < datos/texto.txt | sort -u | wc -l
    public static void contarDistintas() throws IOException, InterruptedException {
        // "\n" en Java ya es un salto de línea de verdad: no hace falta escaparlo para la shell.
        ProcessBuilder tr = new ProcessBuilder("tr", "-cs", "A-Za-z", "\n");
        tr.redirectInput(new File("datos/texto.txt"));   // el "<" solo va en el primero

        List<ProcessBuilder> tuberia = new ArrayList<>();
        tuberia.add(tr);
        tuberia.add(new ProcessBuilder("sort", "-u"));
        tuberia.add(new ProcessBuilder("wc", "-l"));

        // startPipeline conecta la salida de cada proceso con la entrada del siguiente (el "|").
        List<Process> procesos = ProcessBuilder.startPipeline(tuberia);

        // Solo leemos del último: la salida de los demás ya va al siguiente.
        Process ultimo = procesos.get(procesos.size() - 1);
        String resultado;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(ultimo.getInputStream()))) {
            resultado = br.readLine().trim();
        }
        esperarTodos(procesos);

        System.out.println("Palabras distintas: " + resultado);
    }

    // Ampliación:
    // tr -cs 'A-Za-z' '\n' < datos/texto.txt | tr 'A-Z' 'a-z' | sort | uniq -c | sort -rn | head -5
    public static void masFrecuentes() throws IOException, InterruptedException {
        ProcessBuilder tr = new ProcessBuilder("tr", "-cs", "A-Za-z", "\n");
        tr.redirectInput(new File("datos/texto.txt"));

        List<ProcessBuilder> tuberia = new ArrayList<>();
        tuberia.add(tr);
        tuberia.add(new ProcessBuilder("tr", "A-Z", "a-z"));
        tuberia.add(new ProcessBuilder("sort"));
        tuberia.add(new ProcessBuilder("uniq", "-c"));
        tuberia.add(new ProcessBuilder("sort", "-rn"));
        tuberia.add(new ProcessBuilder("head", "-5"));

        List<Process> procesos = ProcessBuilder.startPipeline(tuberia);
        Process ultimo = procesos.get(procesos.size() - 1);

        System.out.println("Las 5 palabras más frecuentes:");
        try (BufferedReader br = new BufferedReader(new InputStreamReader(ultimo.getInputStream()))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                // uniq -c deja "   3 gato": separamos el número de la palabra.
                String[] partes = linea.trim().split(" +");
                System.out.println("  " + partes[1] + ": " + partes[0]);
            }
        }
        esperarTodos(procesos);
    }

    public static void esperarTodos(List<Process> procesos) throws InterruptedException {
        for (int i = 0; i < procesos.size(); i++) {
            procesos.get(i).waitFor();
        }
    }
}
