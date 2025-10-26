// 1. Элементы целочисленного массива записать в очередь. Написать функцию извлечения
// элементов из очереди до тех пор, пока первый элемент очереди не станет четным.

import java.util.ArrayList;

public class tsk21 {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(1);
        a.add(-2);
        a.add(-3);
        a.add(4);
        System.out.println("Список: " + a);
        chetni(a);
        System.out.println("Список после удаления: " + a);
    }

    public static void chetni(ArrayList<Integer> a) {
        while (!a.isEmpty() && a.get(0) % 2 != 0) {
            a.remove(0);
        }
    }
}
