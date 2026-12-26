
public class NGO {
    private String name;
    private Integer manpower;
    private String aids;
    private Integer quantity;
    private String status;



    public NGO() {}
    public NGO (String name, Integer manpower, String aids, Integer quantity, String status) {
        this.name = name;
        this.manpower = manpower;
        this.aids = aids;
        this.quantity = quantity;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public Integer getManpower() {
        return manpower;
    }

    public String getAids() {
        return aids;
    }

    public Integer getQuantity() {
        return quantity;
    }
    
    public String getStatus() {
        return status;
    }

    public String toCSVString(){
        return name + "," + Integer.toString(manpower) + ","+ aids + "," + Integer.toString(quantity) + "," + status;
    }

    public String toString(){
        return name + "     " + manpower + "      "+ aids + "     " + quantity + "     " + status;
    }

}
