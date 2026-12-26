public class View {
    private String name1;
    private String name1Info;
    private String aidName;
    private int quantity;

    public View() {}
    public View (String name1, String name1Info, String aidName, int quantity) {
        this.name1 = name1;
        this.name1Info = name1Info;
        this.aidName = aidName;
        this.quantity = quantity;
    }

    public String getName1() {
        return name1;
    }

    public String getName1Info() {
        return name1Info;
    }

    public String getAidName() {
        return aidName;
    }

    public int getQuantity() {
        return quantity;
    }


    public String toString() {
        return name1 + "         " + name1Info + "           " + aidName + "             "+ quantity ;
    }

    public String toCSVString() {
        return name1 + "," + name1Info + "," + aidName + ","+ quantity ;
    }
}
