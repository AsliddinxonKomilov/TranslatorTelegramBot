package service;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

public class FileService {
    public void saveSearch(String key,String value) {
        synchronized (this) {
            try (FileWriter fileWriter = new FileWriter("translatedWords.txt",true)) {
                fileWriter.write("Tarjima qilinadigan so'z : " + key  +
                        "| Tarjima qilingan so'z : " + value +
                        " | Vaqt : " + LocalDate.now() + "\n");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public String readHistory() throws IOException {
        String readString = Files.readString(Path.of("translatedWords.txt"));
        return readString;
    }

}
