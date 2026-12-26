
public class Donor {
    private String name;
    private String phoneNumber;
    private String aids;
    private Integer quantity;
    private String status;



    public Donor() {}
    public Donor (String name, String phoneNumber, String aids, Integer quantity, String status) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.aids = aids;
        this.quantity = quantity;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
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
        return name + "," + phoneNumber + ","+ aids + "," + Integer.toString(quantity) + "," + status;
    }

    public String toString(){
        return name + "     " + phoneNumber + "      "+ aids + "     " + quantity + "     " + status;
    }

}

