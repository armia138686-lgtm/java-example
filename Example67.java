import java.util.Scanner;
public class Example67 {
    public static void main(String[] args) {
        Scanner adad= new Scanner(System.in);
        int countre =0;
        for (int i=1;i<100;i=i+1){
            int x;
            while (true){
                System.out.print("adad ra vared konid= ");
                x =adad.nextInt();
                if (x>9 && x<100){
                    break;
                }
                else{
                    System.out.println("adad bayed do raghami bashad va mosbat bashad");
                }
            }
            int y = x,z = 0;
            while (x != 0){
                int j = x % 10;
                z= z * 10 + j;
                x=x/10;
            }
            if (z==y){
                System.out.println(z+" ba maghlobash brabar ast");
                countre=countre+1;
            }
        }
        System.out.println(countre);
    }
}