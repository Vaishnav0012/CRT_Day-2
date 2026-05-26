import java.util.*;
public class takeno{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(" Enter the number " + n);
        int temp=n;
        int digit=0;
        while(temp>0){
            digit++;
            temp/=10;
        }
        if(digit%2==0){
            System.out.println("Even number of digits");
            int divisior=(int)Math.pow(10,digit/2);

            int n1=n/divisior;
            int n2=n%divisior;

            int sum=n1+n2;
            if(sum*sum==n){
                System.out.println("tech number");
            }
            else{
                System.out.println("Not a tech number");
            }

        }
        else{
            System.out.println("Odd number of digits");
        }
    }

    
    
    
}