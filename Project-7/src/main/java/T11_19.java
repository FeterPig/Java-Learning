import java.util.ArrayList;
import java.util.Scanner;

public class T11_19 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of objects: ");
        int count = input.nextInt();

        System.out.print("Enter the weights of the objects: ");
        int[] weights = new int[count];
        for (int i = 0; i < count; i++) {
            weights[i] = input.nextInt();
        }

        ArrayList<ArrayList<Integer>> containers = new ArrayList<ArrayList<Integer>>();
        ArrayList<Integer> remaining = new ArrayList<Integer>();

        for (int weight : weights) {
            int index = -1;
            for (int i = 0; i < remaining.size(); i++) {
                if (remaining.get(i) >= weight) {
                    index = i;
                    break;
                }
            }
            if (index == -1) {
                containers.add(new ArrayList<Integer>());
                remaining.add(10);
                index = containers.size() - 1;
            }
            containers.get(index).add(weight);
            remaining.set(index, remaining.get(index) - weight);
        }

        for (int i = 0; i < containers.size(); i++) {
            System.out.print("Container " + (i + 1) + " contains objects with weight");
            for (int weight : containers.get(i)) {
                System.out.print(" " + weight);
            }
            System.out.println();
        }
    }
}
