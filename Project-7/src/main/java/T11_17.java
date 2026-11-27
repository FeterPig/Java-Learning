import java.util.ArrayList;
import java.util.Scanner;

public class T11_17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer m: ");
        int m = input.nextInt();

        ArrayList<Integer> factors = new ArrayList<Integer>();
        int value = m;
        int divisor = 2;
        while (value > 1) {
            while (value % divisor == 0) {
                factors.add(divisor);
                value /= divisor;
            }
            divisor++;
        }

        ArrayList<Integer> checked = new ArrayList<Integer>();
        int n = 1;
        for (int factor : factors) {
            if (!checked.contains(factor)) {
                int count = 0;
                for (int other : factors) {
                    if (other == factor) {
                        count++;
                    }
                }
                if (count % 2 == 1) {
                    n *= factor;
                }
                checked.add(factor);
            }
        }

        System.out.println("The smallest number n for m * n to be a perfect square is " + n);
        System.out.println("m * n is " + (long) m * n);
    }
}
