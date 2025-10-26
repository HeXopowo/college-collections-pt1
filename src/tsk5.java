// 5. Удалить из списка действительных чисел максимальный элемент.

import java.util.ArrayList;

public class tsk5 {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<Integer>();
        a.add(1);
        a.add(-2);
        a.add(-3);
        a.add(4);
        int max = Integer.MIN_VALUE;
        for (int number : a) {
            if (number > max) {
                max = number;
            }
        }
        a.remove(Integer.valueOf(max));
        System.out.println("Коллекция без максимального элемента: " + a);
    }
}