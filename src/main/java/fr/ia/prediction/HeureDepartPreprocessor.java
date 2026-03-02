package fr.ia.prediction;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class HeureDepartPreprocessor {

    public static void convertPreprocessor(Path input, Path output) {
        try (BufferedReader reader = Files.newBufferedReader(input);
             BufferedWriter writer = Files.newBufferedWriter(output)) {

            String header = reader.readLine();
            if (header != null) {
                // Remplacer heure_depart par heure_decimal (si besoin on en ajoute un, ici on le remplace juste en 1er lieu)
                String newHeader = header.replaceFirst("heure_depart", "heure_decimal");
                writer.write(newHeader);
                writer.newLine();

                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] parts = line.split(",");
                    if (parts.length > 0) {
                        String timeStr = parts[0];
                        double decimalTime = parseTime(timeStr);
                        parts[0] = String.valueOf(decimalTime);
                        writer.write(String.join(",", parts));
                        writer.newLine();
                    }
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Error during preprocessing", e);
        }
    }

    private static double parseTime(String timeStr) {
        try {
            String[] split = timeStr.split(":");
            if (split.length >= 2) {
                int hours = Integer.parseInt(split[0]);
                int minutes = Integer.parseInt(split[1]);
                return hours + (minutes / 60.0);
            }
        } catch (NumberFormatException e) {
            System.err.println("Could not parse time: " + timeStr);
        }
        return 0.0;
    }
}
