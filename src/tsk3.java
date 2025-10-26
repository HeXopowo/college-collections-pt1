// 3. Написать программу, которая по списку L строит два новых списка: L1 – из
// положительных элементов и L2 – из отрицательных элементов списка L.

import java.util.ArrayList;

public class tsk3 {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<Integer>();
        ArrayList<Integer> b = new ArrayList<>();
        ArrayList<Integer> c = new ArrayList<>();
        a.add(1);
        a.add(-2);
        a.add(-3);
        a.add(4);
        for (int number : a) {
            if (number > 0) {
                b.add(number);
            } else {
                c.add(number);
            }
        }
            System.out.println("Positive: " + b);
            System.out.println("Negative: " + c);
    }
}