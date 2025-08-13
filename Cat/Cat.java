import java.io.*;

public class Cat{
    public static void cat(String[] args) throws IOException{
        for (String arg : args){
            BufferedReader reader = new BufferedReader(new FileReader(arg));
            String line = reader.readLine();

            while (line != null){
                System.out.println(line);
                line = reader.readLine();
            }  
            reader.close();
        }  
    } 

}