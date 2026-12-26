public class View {
    private String name1;
    private String name1Info;
    private String aidName;
    private int quantity;
    private String name2;
    private String name2Info;

    public View() {}
    public View (String name1, String name1Info, String aidName, int quantity, String name2, String name2Info) {
        this.name1 = name1;
        this.name1Info = name1Info;
        this.aidName = aidName;
        this.quantity = quantity;
        this.name2 = name2;
        this.name2Info = name2Info;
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

    public String getName2() {
        return name2;
    }

    public String getName2Info() {
        return name2Info;
    }

    public String toString() {
        return name1 + "         " + name1Info + "           " + aidName + "             "+ quantity + "             " + name2 + "           " + name2Info;
    }

    public String toCSVString() {
        return name1 + "," + name1Info + "," + aidName + ","+ quantity + "," + name2 + "," + name2Info;
    }
}
