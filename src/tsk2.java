// 2. Пусть символ # определен в текстовом редакторе как стирающий
// символ Backspace, т.е. строка abc#d##c в действительности является
// строкой ac. Реализовать данный алгоритм с помощью списка.

import java.util.ArrayList;

public class tsk2 {
    public static void main(String[] args) {
        String a = "abc#d##c";
        String b = res(a);
        System.out.println(b);
    }
    public static String res(String a) {
        ArrayList<Character> b = new ArrayList<>();
        for (char ch : a.toCharArray()) {
            if (ch == '#') {
                b.remove(b.size() - 1);
            } else {
                b.add(ch);
            }
        }
        return b.toString();
    }
}