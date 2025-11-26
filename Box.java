public class Box<T>{
    int get(int age){
        return age;
    }
    String set(String name){
        return name;
    }

    public static void main(String[] args) {
        Box<String> obj=new Box<>();
        Box<Integer> obj1=new Box<>();
        System.out.println("Name:"+obj.set("Purna Acharya"));
        System.out.println("Age:"+obj.get(20));
    }
}
