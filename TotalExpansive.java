
import java.util.Scanner;

public class TotalExpansive {
    public static void main(String[] args) {
        Scanner ip = new Scanner(System.in);
        System.out.println("Enter the amount");
        int pg =ip.nextInt();
        int food =ip.nextInt();
        int travel=ip.nextInt();
        int others=ip.nextInt();
        int total =pg+food+travel+others;
        System.out.println("The total expensive to stay in the Banglore is:" + total);
    }
}
