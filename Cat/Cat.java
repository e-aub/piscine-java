import java.io.*;

public class Cat{
    public static void cat(String[] args) throws IOException{
        for (String arg : args){
            FileInputStream inputStream = new FileInputStream(arg);
            byte[] buffer = new byte[1024];

            int len = inputStream.read(buffer);

            while (len != -1){
                System.out.write(buffer, 0, len);
                len = inputStream.read(buffer);
            }
            
            inputStream.close();
        }  
    } 

}