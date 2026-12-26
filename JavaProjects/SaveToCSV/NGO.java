public class NGO {
    private String name;
    private int manpower;
    private String aid;
    private int quantity;
    
    public NGO() {}
    public NGO(String name, int manpower, String aid, int quantity){
        this.name = name;
        this.manpower = manpower;
        this.aid = aid;
        this.quantity = quantity;
    }
    public String toString(){
        return name + "     " + manpower + "      "+ aid + "     " + quantity;
    }
    public String toCSVString(){
        return name + ",    " + manpower + ",     "+ aid + ",    " + quantity;

    }
    
}
    
