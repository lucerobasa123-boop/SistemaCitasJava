import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ArchivoUtil {

    public static void crearCarpetaDB() {

        File carpeta = new File("db");

        if (!carpeta.exists()) {
            carpeta.mkdir();
        }
    }

    public static void crearArchivoSiNoExiste(String ruta) {

        try {

            File archivo = new File(ruta);

            if (!archivo.exists()) {
                archivo.createNewFile();
            }

        } catch (IOException e) {
            System.out.println("Error al crear archivo: " + e.getMessage());
        }
    }

    public static void guardarLinea(String ruta, String linea) {

        try (FileWriter writer = new FileWriter(ruta, true)) {

            writer.write(linea + "\n");

        } catch (IOException e) {

            System.out.println("Error al guardar información: "
                    + e.getMessage());
        }
    }
}