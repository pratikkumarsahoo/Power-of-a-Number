import java.util.Scanner;

public class power {
    public static void main(String[] args) {
        int n,p,reasult=1;
        Scanner obj = new Scanner(System.in);
        System.out.println("enter any number");
        n=obj.nextInt();
        System.out.println("enter any power");
        p=obj.nextInt();
        for(int i=1;i<=p;i++){
            reasult=n*reasult;
        }
        System.out.println(reasult);
    }
    
}
