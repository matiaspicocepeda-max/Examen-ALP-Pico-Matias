import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestorArchivos {
    private static final String CARPETA = "datos";
    private static final String RUTA_ARCHIVO = CARPETA + File.separator + "estudiantes.txt";

    public void guardarRegistros(ArrayList<Estudiante> estudiantes) {
        File dir = new File(CARPETA);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_ARCHIVO, false))) {
            for (Estudiante e : estudiantes) {
                bw.write(e.aFormatoArchivo());
                bw.newLine();
            }
            System.out.println("Registros guardados correctamente en " + RUTA_ARCHIVO);
        } catch (IOException ex) {
            System.out.println("Error al guardar el archivo: " + ex.getMessage());
        }
    }

    public ArrayList<Estudiante> cargarRegistros() {
        ArrayList<Estudiante> lista = new ArrayList<>();
        File archivo = new File(RUTA_ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("Aviso: No se encontro archivo previo (" + RUTA_ARCHIVO + "). Se iniciara con lista vacia.");
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split(";");
                if (partes.length == 5) {
                    try {
                        String codigo = partes[0].trim();
                        String nombre = partes[1].trim();
                        int n1 = Integer.parseInt(partes[2].trim());
                        int n2 = Integer.parseInt(partes[3].trim());
                        int n3 = Integer.parseInt(partes[4].trim());

                        int[] notas = {n1, n2, n3};
                        lista.add(new Estudiante(codigo, nombre, notas));
                    } catch (NumberFormatException nfe) {
                        System.out.println("Registro corrupto omitido: " + linea);
                    }
                }
            }
            System.out.println("Se recuperaron " + lista.size() + " registros desde " + RUTA_ARCHIVO);
        } catch (IOException ex) {
            System.out.println("Error al leer el archivo: " + ex.getMessage());
        }

        return lista;
    }
}
