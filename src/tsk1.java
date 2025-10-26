// 1. Реализовать библиотечный каталог, который позволяет:
// добавлять и удалять информацию о книгах

import java.util.ArrayList;

public class tsk1 {
    public static void main(String[] args) {
        ArrayList<String> library = new ArrayList<String>();
        library.add("Kolobok");
        library.add("Mumu");
        library.remove("Mumu");

        System.out.printf("Library has %d element \n", library.size());
        System.out.println(library);
    }
}