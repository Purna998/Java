public class BuiltEx {
    void array(){
        try {
            int a=12,b=0;
            int c=a/b;}
        catch (ArithmeticException e){
            System.out.println("Error:"+e.getMessage());}}
    void Nullpointer(){
        try {
            String a=null;
            System.out.println(a.length());}
        catch (NullPointerException e){
            System.out.println(e.getMessage());}}
    void Numberformat(){
        try {
            String s="ABC";
            int i=Integer.parseInt(s);}
        catch (NumberFormatException e){
            System.out.println(e.getMessage());}}
    public static void main(String[] args) {
        BuiltEx obj=new BuiltEx();
        obj.array();
        obj.Nullpointer();
        obj.Numberformat();}}
