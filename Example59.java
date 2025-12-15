import java.util.Scanner;
public class Example59 {
    public static void main(String[] args) {
        Scanner adad=new Scanner(System.in);
        System.out.print("adad ra vared konid= ");
        int x =adad.nextInt();
        int y = x;
        int z = 2;
        int i;
        System.out.print(y+"=");
        while (x>1){
            i = 0;
            while (x%z == 0){
                x = x/z;
                i = i+1;
            }
            if (i>0) {
                System.out.print(z+"^"+i);
            }
            if (x>1){
                System.out.print("+");
            }
            z=z+1;
        }
    }
}
