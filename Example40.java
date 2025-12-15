public class Example40 {
    public static void main(String[] args){
        int NA =0;
        int x=1;
        while(NA<50){
            int n=0;
            for (int i=1; i<=x; i=i+1){
                if (x % i == 0){
                    n=n+1;
                }
            }
            if (n==2) {
                NA=NA+1;
            }
            x=x+1;
        }
        System.out.print(x-1);
    }
}