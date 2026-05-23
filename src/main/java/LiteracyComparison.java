
    import java.io.IOException;
    import java.nio.file.Files;
    import java.nio.file.Paths;
    import java.util.ArrayList;
    import java.util.List;
    import java.util.Collections;

    public class LiteracyComparison {

        public static void main(String[] args) {

            List<String> archivo = new ArrayList<>();

            try {           
                archivo = Files.readAllLines(Paths.get("literacy.csv"));            
            } catch (IOException e) {
                System.out.println(e);
            }

            Collections.sort(archivo, (p1, p2) -> {
                double porcentaje1 = Double.parseDouble(p1.split(",")[5].trim());
                double porcentaje2 = Double.parseDouble(p2.split(",")[5].trim());

                return Double.compare(porcentaje1, porcentaje2);
            });

            
            for (String linea:archivo) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                
                String[] parts = linea.split(",");
                
                String genero = parts[2].trim().contains("female") ? "female" : "male";
                String pais = parts[3].trim();
                int año = Integer.parseInt(parts[4].trim());
                double porcentaje = Double.parseDouble(parts[5].trim());
                
                System.out.println(pais + " (" + año +")" + ", " + genero + ", " + porcentaje);
            }
        }
    }
