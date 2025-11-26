import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class pur_file {
    public void readFile(String filename)  {
        try {
             FileReader fr=new FileReader(filename);
            BufferedReader br=new BufferedReader(fr);
            br.close();
        } catch (IOException e){
            System.out.println("Error:"+e.getMessage());
        }
        finally {
            System.out.println("This will be printed either exception handled or not.");}
    }
    public static void main(String[] args) throws IOException {
        pur_file obj=new pur_file();
        obj.readFile("file.txt");
        throw new IOException("Error:");}
}