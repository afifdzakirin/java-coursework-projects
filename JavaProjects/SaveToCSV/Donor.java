public class Donor {
    private String name;
    private String telephone;
    private String aid;
    private int quantity;
    
    public Donor() {}
    public Donor(String name, String telephone, String aid, int quantity){
        this.name = name;
        this.telephone = telephone;
        this.aid = aid;
        this.quantity = quantity;
    }
    public String toString(){
        return name + "     " + telephone + "      "+ aid + "     " + quantity;
    }
    public String toCSVString(){
        return name + ",    " + telephone + ",     "+ aid + ",    " + quantity;

    }
    
}

