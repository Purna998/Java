import java.io.IOException;
public class array {
    void accessArrayElement(int[]arr,int index){
        try {
            System.out.println(arr[index]);
        }
        catch (Exception e){
            System.out.println(e.getMessage());}
    }
    public static void main(String[] args) {
        int[]arr={1,8,3};
        array obj=new array();
        obj.accessArrayElement(arr,9);
    }
}