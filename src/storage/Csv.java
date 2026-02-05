package storage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Csv {

    public static List<String[]> readRows(Path path, boolean hasHeader) {
        List<String[]> rows = new ArrayList<>();

        if(!Files.exists(path)) {
            return rows;
        }

        try(BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            boolean firstLine = true;

            while((line = reader.readLine()) != null) {
                line = line.trim();

                if(line.isEmpty()) continue;

                if(firstLine && hasHeader) {
                    firstLine = false;
                    continue;
                }

                firstLine = false;

                String[] columns = line.split(";", -1);

                rows.add(columns);
            }
        }catch(IOException e) {
            System.err.println("Erreur lecture CSV : " + e.getMessage());
        }

        return rows;
    }

    public static void writeRows(Path path, String[] header, List<String[]> rows) {
        try{
            Files.createDirectories(path.getParent());

            try(BufferedWriter writer = Files.newBufferedWriter(path)) {
                if(header != null) {
                    writer.write(String.join(";", header));
                    writer.newLine();
                }

                for(String[] row : rows) {
                    writer.write(String.join(";", row));
                    writer.newLine();
                }
            }
        }catch(IOException e) {
            System.err.println("Erreur écriture CSV : " + e.getMessage());
        }
    }
}
