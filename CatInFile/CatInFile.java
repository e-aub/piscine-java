import java.io.*;

public class CatInFile {
    public static void cat(String[] args) throws IOException {
        byte[] buffer = new byte[1024];
        
        FileOutputStream writer = new FileOutputStream(new File(args[0]));
        int len = System.in.read(buffer);

        while (len != -1){
            writer.write(buffer, 0, len);
            len = System.in.read(buffer);
        }

        writer.close();
    }
}