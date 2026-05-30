import java.util.*;
public class current_bill {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if( n<=250){
            System.out.print("No need to pay bill");
        }
        else {
            int rem_units=n-250;
            int bill=(rem_units/50)*50;
            System.out.print("pay bill of rupees:"+bill);
        }
    }
}
