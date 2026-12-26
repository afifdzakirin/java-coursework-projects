import java.util.*;

public class test {
    public static void main(String args[]) {
        ArrayList<DCCollection> al = new ArrayList<DCCollection>();
        al.add(new DCCollection("aaa", 23, "fff"));
        al.add(new DCCollection("bbb", 27, "eee"));
        al.add(new DCCollection("ccc", 21, "ddd"));
        al.add(new DCCollection("ddd", 29, "ccc"));
        al.add(new DCCollection("eee", 28, "bbb"));
        al.add(new DCCollection("fff", 20, "aaa"));

        Collections.sort(al);
        for (DCCollection st : al) {
            System.out.println(st.manpower);
            System.out.println(st.NGO + " " + st.manpower + " " + st.status);
        }
        System.out.println("----------------");
    }
}