import java.util.*;

public class test {
    public static void main(String args[]) {
        ArrayList<Priority> al = new ArrayList<Priority>();
        al.add(new Priority("aaa", 23, "fff"));
        al.add(new Priority("bbb", 27, "eee"));
        al.add(new Priority("ccc", 21, "ddd"));
        al.add(new Priority("ddd", 29, "ccc"));
        al.add(new Priority("eee", 28, "bbb"));
        al.add(new Priority("fff", 20, "aaa"));

        Collections.sort(al);
        for (Priority st : al) {
            System.out.println(st.NGO + " " + st.manpower + " " + st.status);
        }
        System.out.println("----------------");
    }
}