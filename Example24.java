import java.util.Scanner;
public class Example24{
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter The Number: ");
        int x = input.nextInt();
        int n = 0;
        for (int i = 1; i <= x; i=i+1) {
            if (x%i==0)
                n=n+1;
        }
        if (n==2)
            System.out.println("Yes");
        else
            System.out.println("No");
    }
}