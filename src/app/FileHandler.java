package app;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileHandler {

    public String createFile(String newPath) {
        Path newFile;

        try {
            newFile = Files.createFile(Path.of(newPath));
        } catch (FileAlreadyExistsException e) {
            return "File already exists!";
        } catch (IOException e) {
            return "Something wrong " + e;
        }
        return "Created " + newFile;
    }

    public String writeToFile(Path filePath, String content) {
        try {
            Files.writeString(filePath, content);
        } catch (IOException e) {
            return e.getMessage();
        }
        return "Recorded in " + filePath;
    }

    public String readFromFile(String filePath) {
        try {
            return Files.readString(Path.of(filePath));
        } catch (IOException e) {
            return "Something wrong " + e.getMessage();
        }
    }
}

