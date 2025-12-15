public class Example75 {
    public static void main(String[] args) {
        int counter =0;
        for(int i = 1; i <=7; i=i+1) {
            for (int j = 1; j <= 7; j = j + 1) {
                counter = i * j;
                int x = 0;
                int y = 1;
                while (counter > 0) {
                    int d = counter % 8;
                    x = (d * y) + x;
                    y = y * 10;
                    counter = counter / 8;
                }
                System.out.println(x);
            }
        }
    }
}