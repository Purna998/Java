import java.io.*;
public class DivErr {
    int method(int a, int b){
        int c=a/b;
        return c;
    }

    public static void main(String[] args) {
        DivErr obj=new DivErr();
        try {
            System.out.println(obj.method(5,0));
        }
        catch (Exception e){
            System.out.println("The error is "+e.getMessage());
        }
    }
}
