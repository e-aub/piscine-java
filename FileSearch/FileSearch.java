import java.io.*;

public class FileSearch {

    public static String searchFile(String fileName) {
        File root = new File("documents");
        return search(root, fileName);
    }

    private static String search(File dir, String fileName) {
        if (!dir.isDirectory())
            return null;

        for (File file : dir.listFiles()) {
            if (file.getName().equals(fileName)) {
                return file.getPath();
            }
            if (file.isDirectory()) {
                String found = search(file, fileName);
                if (found != null)
                    return found;
            }
        }
        return null;
    }

}