import java.util.Scanner;
public class Example25{
    public static void main(String[] args){
        Scanner adad = new Scanner(System.in);
        System.out.print("yek adad vared konid= ");
        int x = adad.nextInt();
        //x=x-1;
        int factoriel = 1;
        for (int i = 1; i <= x; i=i+1){
            factoriel = i * factoriel;
            /*System.out.println(x);
            System.out.println(factoriel);*/
        }
        System.out.println(factoriel);
    }
}
