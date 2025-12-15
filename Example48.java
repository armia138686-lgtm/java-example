import java.util.Scanner;
public class Example48{
    public  static void main(String args[]){
        Scanner adad=new Scanner(System.in);
        System.out.print("adad ra vared konid= ");
        int x=adad.nextInt();
        int z=1;
        while (x>0){
            int r=x%10;
            z=z*r;
            x=x/10;
        }
        System.out.println(z);
    }
}
