import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.stream.Collectors;

public class FileReader {
    public static String[] readFileByRows(String path) throws IOException {
        return Files.readAllLines(Paths.get(path)).toArray(new String[0]);
    }
    public static String[] readFileAsCSV(String path) throws IOException {
        return Files.readAllLines(Paths.get(path)).stream()
                .flatMap(line -> Arrays.stream(line.split(",")))
                .toArray(String[]::new);
    }
}
