// 4. Написать программу, которая, получив в качестве параметра некоторое
// число x, добавляет новый элемент со значением y после (до) элемента x.

import java.util.ArrayList;

public class tsk4 {
    public static void main(String[] args) {
        ArrayList<Integer> ar = new ArrayList<Integer>();
        ar.add(1);
        ar.add(-2);
        ar.add(-3);
        ar.add(4);
        int x = 1;
        int y = 8;
        add(ar, x, y);
        System.out.println(ar);
    }
    public static void add(ArrayList<Integer> list, int x, int y) {
        int index = list.indexOf(x);
        if(index != -1) {
            list.add(index + 1, y);
        }
    }
}