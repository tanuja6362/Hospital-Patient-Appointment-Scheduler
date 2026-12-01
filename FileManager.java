import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class FileManager {

    private static final Path DATA_FOLDER = Paths.get("data");

    public static void saveData(String fileName, List<String> data) {

        try {
            Files.createDirectories(DATA_FOLDER);

            Path filePath = DATA_FOLDER.resolve(fileName);

            Files.write(filePath, data);

            System.out.println(fileName + " saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public static List<String> loadData(String fileName) {

        try {
            Path filePath = DATA_FOLDER.resolve(fileName);

            if (Files.exists(filePath)) {
                return Files.readAllLines(filePath);
            }

        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }

        return new java.util.ArrayList<>();
    }
}