import java.io.*;

public class Capitalize {
    public static void capitalize(String[] args) throws IOException {
        File outFile = new File(args[1]);
        outFile.createNewFile();
        try (BufferedReader reader = new BufferedReader(new FileReader(args[0])); BufferedWriter writer = new BufferedWriter(new FileWriter(outFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(cap(line));
                writer.newLine();
            }
        }
    }

    static String cap(String s) {
        StringBuilder result = new StringBuilder();
        String[] words = s.split("\\s+");
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)));
                if (word.length() > 1) {
                    result.append(word.substring(1));
                }
                if (i < words.length - 1) {
                    result.append(" ");
                }
            }
        }
        return result.toString();
    }

}
