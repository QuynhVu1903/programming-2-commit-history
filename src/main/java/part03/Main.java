package part03;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import common.Commit;

public class Main {

    public static void main(String[] args) {
        try {
            String log = Files.readString(Path.of("pizza-commits.txt"));

            Map<String, Commit> byParent = new HashMap<>();
            for (Commit commit : Commit.parseAll(log)) {
                byParent.put(commit.parentId(), commit);
            }

            Commit current = byParent.get("None");
            while (current != null) {
                System.out.println(current.text());
                System.out.println();
                current = byParent.get(current.id());
            }
        } catch (IOException e) {
            System.err.println("Cannot read the file: " + e.getMessage());
        }
    }
}