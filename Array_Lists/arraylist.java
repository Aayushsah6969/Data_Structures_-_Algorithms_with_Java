import java.util.ArrayList;

public class arraylist {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(6);
        list.add(78);
        list.add(34);

        list.get(0);

        list.set(0, 23);

        System.out.println(list.size());

        list.remove(2);

        System.out.println(list.isEmpty());
        System.out.println(list.size());

    }
}