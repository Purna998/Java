public class multiplication {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {

            for (int j = 1; j <= 50; j++) {
                int product = i * j;
                if (product > 50) {
                    break;
                }
                System.out.println(i + "*" + j + "=" + product);
	

            }
            System.out.println("\t");
        }
    }
}