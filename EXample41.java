public class EXample41 {
    public static void main(String[] args){
        long a=1,b=1,d=0;
        int c=0;
        while (c<48){
            d=a+b;
            c=c+1;
            a=b;
            b=d;
        }
        System.out.print(d);
    }
}
