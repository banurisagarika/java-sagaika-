import java.util.*;

class powerrecrusion {
    static double power(double x, int y) {
        double temp;
        if (y == 0)
            return 1;
        temp = power(x, y / 2);

        if (y % 2 == 0)
            return temp * temp;
        else {
            if (y > 0)
                return x * temp * temp;
            else
                return (temp * temp) / x;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter x");
        double x = sc.nextDouble();
        System.out.println("enter n");
        int n = sc.nextInt();
        System.out.println("pow(" + x + ", " + n + ") = " + power(x, n));
    }
}