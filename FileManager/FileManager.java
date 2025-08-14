import java.io.*;
public class FileManager {
    public static void createFile(String fileName, String content) throws IOException {
        File file = new File(fileName);
        file.createNewFile();
        FileOutputStream writer = new FileOutputStream(file);
        writer.write(content.getBytes());
        writer.close();
    }
    public static String getContentFile(String fileName) throws IOException {
        File file = new File(fileName);
        byte[] buffer = new byte[(int) file.length()];
        FileInputStream reader = new FileInputStream(file);
        reader.read(buffer);
        reader.close();
        return new String(buffer, 0, buffer.length);
    }
    public static void deleteFile(String fileName) {
        File file = new File(fileName);
        file.delete();
    }
}