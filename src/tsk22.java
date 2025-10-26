// 2. Даны две непустые очереди, которые содержат одинаковое количество элементов.
// Объединить очереди в одну, в которой элементы исходных очередей чередуются.

import java.util.ArrayList;

public class tsk22 {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        ArrayList<Integer> b = new ArrayList<>();
        ArrayList<Integer> ab = new ArrayList<>();
        a.add(1); b.add(7);
        a.add(3); b.add(0);
        a.add(5); b.add(6);
        for (int i = 0; i < a.size(); i++) {
            ab.add(a.get(i));
            ab.add(b.get(i));
        }

        System.out.println("Объединённая очередь: " + ab);
    }
}
