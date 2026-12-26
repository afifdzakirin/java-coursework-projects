public class Match {
    private String donor;
    private String phone;
    private String aids;
    private int quantity;
    private String NGO;
    private int manpower;
    private String status;

    public Match() {
    }

    public Match(String donor, String phone, String aids, int quantity, String NGO, int manpower, String status) {
        this.donor = donor;
        this.phone = phone;
        this.aids = aids;
        this.quantity = quantity;
        this.NGO = NGO;
        this.manpower = manpower;
        this.status = status;
    }

    public String getDonor() {
        return donor;
    }

    public String getPhone() {
        return phone;
    }

    public String getAids() {
        return aids;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getQuantity2() {
        return Integer.toString(quantity);
    }

    public String getNGO() {
        return NGO;
    }

    public Integer getManpower() {
        return manpower;
    }

    public String getManpower2() {
        return Integer.toString(manpower);
    }

    public String getStatus() {
        return status;
    }

    public String toCSVString() {
        return donor + "," + phone + "," + aids + "," + Integer.toString(quantity) + "," + NGO + ","
                + Integer.toString(manpower) + "," + status;
    }
}
