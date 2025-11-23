import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Files {

    // Leer archivo con números (uno por línea)
    public int[] leerArchivoNumeros(String nombreArchivo) throws IOException {
        List<Integer> lista = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
        String linea;

        while ((linea = br.readLine()) != null) {
            try {
                lista.add(Integer.parseInt(linea.trim()));
            } catch (NumberFormatException e) {
                System.out.println("Línea ignorada (no es número): " + linea);
            }
        }
        br.close();

        // Convertir lista a arreglo
        int[] numeros = new int[lista.size()];
        for (int i = 0; i < lista.size(); i++) {
            numeros[i] = lista.get(i);
        }

        return numeros;
    }

    // Guardar texto en archivo
    public void guardarTexto(String nombreArchivo, String contenido) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo));
        bw.write(contenido);
        bw.close();
    }
}
