package utils;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class FileOperations {
    public static void deleteFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        Files.delete(path);
        if (Files.exists(path)) {
            throw new IOException("Failed to delete file: " + filePath);
        } else {
            System.out.println("File Deleted: " + filePath);
        }
//        System.out.println("yy Deleted:" + Files.deleteIfExists(path));
    }

    public static void writeFile(Path filePath, byte[] byteContent) throws IOException {
        Files.write(filePath, byteContent);
    }

    public static String readFileFromResources(String filePath) throws IOException, URISyntaxException {
        return Files.readString(Paths.get(Objects.requireNonNull(FileOperations.class.getClassLoader().getResource(filePath)).toURI()));
    }

    public static String readFileAsString(String filePath) throws IOException {
        return Files.readString(Path.of(filePath));
    }

    public void copyFile(String sourcePath, String destPath) throws IOException {
        Path source = Paths.get(sourcePath);
        Path destination = Paths.get(destPath);
        Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
    }

    public void copyTestDataFromResource(String sourcePath, String destPath) throws IOException, URISyntaxException {
        Path source = Paths.get(this.getClass().getClassLoader().getResource(sourcePath).toURI());
        Path destination = Paths.get(destPath);
        Files.copy(source, destination.resolve(source.getFileName()), StandardCopyOption.REPLACE_EXISTING);
    }

    public boolean waitForFile(String directoryPath, String fileName, int timeout, TimeUnit unit) throws InterruptedException {
        File dir = new File(directoryPath);
        File file = new File(dir, fileName);
        long endTime = System.currentTimeMillis() + unit.toMillis(timeout);

        while (System.currentTimeMillis() < endTime) {
            if (file.exists() && !file.isDirectory()) {
                return true;
            }
            Thread.sleep(300); // Check every 100ms
        }

        return false;
    }
}
