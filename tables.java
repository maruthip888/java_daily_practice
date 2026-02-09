import java.util.Scanner;

class HelloDemo{
    
    public static void main(String[] args) {
        System.out.println("Tables");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
    }
}
}