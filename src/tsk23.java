// 3. Даны две непустые очереди. Элементы каждой из очередей упорядочены по возрастанию.
// Объединить очереди в одну с сохранением упорядоченности элементов.

import java.util.ArrayList;

public class tsk23 {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        ArrayList<Integer> b = new ArrayList<>();
        ArrayList<Integer> ab = new ArrayList<>();
        a.add(1); b.add(2);
        a.add(3); b.add(4);
        a.add(5); b.add(6);
        int i = 0, j = 0;
        while (i < a.size() && j < b.size()) {
            if (a.get(i) <= b.get(j)) {
                ab.add(a.get(i));
                i++;
            } else {
                ab.add(b.get(j));
                j++;
            }
        }
        while (i < a.size()) {
            ab.add(a.get(i));
            i++;
        }
        while (j < b.size()) {
            ab.add(b.get(j));
            j++;
        }
        System.out.println("Объединённая очередь: " + ab);
    }
}

