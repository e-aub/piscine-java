import java.io.*;

public class Capitalize {

    public static void capitalize(String[] args) throws IOException {
        FileInputStream input = new FileInputStream(new File(args[0]));
        byte[] buff = new byte[1024];
        byte[] acc = new byte[2048];
        int currentPos = 0;
        int len;

        while ((len = input.read(buff)) != -1) {
            if (currentPos + len > acc.length) {
                byte[] temp = new byte[(acc.length + len) * 2];
                System.arraycopy(acc, 0, temp, 0, currentPos);
                acc = temp;
            }
            System.arraycopy(buff, 0, acc, currentPos, len);
            currentPos += len;
        }
        input.close();

        String capitalized = cap(new String(acc, 0, currentPos));

        FileOutputStream output = new FileOutputStream(new File(args[1]));
        output.write(capitalized.getBytes());
        output.close();
    }

    static String cap(String s) {
        StringBuilder result = new StringBuilder();
        String[] words = s.trim().split("\\s+");
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)));
                if (word.length() > 1) {
                    result.append(word.substring(1).toLowerCase());
                }
                if (i < words.length - 1) {
                    result.append(" ");
                }
            }
        }
        return result.toString();
    }

}
