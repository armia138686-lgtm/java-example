import java.util.Scanner;

public class Example81 {
    public static void main(String[] args) {
        Scanner adad= new Scanner(System.in);
        System.out.print("adad ra vared konid= ");
        int x = adad.nextInt();
        int y = x , z = 0;
        while(x != 0){
            if (x%10==0){
                x = x/10;
            }
            else{
                z = (z*10) + (x%10);
                x = x/10;
            }
        }
        int z1 = 0;
        while(z != 0){
            z1 = (z1*10) + (z%10);
            z=z/10;
        }
        System.out.println(z1);
    }
}
