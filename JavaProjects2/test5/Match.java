import java.io.IOException;
import java.util.ArrayList;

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

    //////////////////////////////////////////////////////////////////////////////////////////////////
    public static void match1To1(ArrayList<Donor> donorViews, ArrayList<NGO> NGOViews) throws IOException {
        System.out.println("Match 1 to 1"); // test
        ArrayList<Match> allMatch = FileAccess.readMatchFile();

        System.out.println();
        for (int i = 0; i < donorViews.size(); i++) {
            for (int j = 0; j < NGOViews.size(); j++) {
                if (donorViews.get(i).getAids().equals(NGOViews.get(j).getAids()) &&
                        donorViews.get(i).getQuantity() == NGOViews.get(j).getQuantity()) {
                    allMatch.add(new Match(donorViews.get(i).getName(), donorViews.get(i).getPhoneNumber(),
                            donorViews.get(i).getAids(), donorViews.get(i).getQuantity(),
                            NGOViews.get(j).getName(), NGOViews.get(j).getManpower(), "Reserved"));
                            System.out.println(allMatch.get(allMatch.size()-1));
                    
                }
            }
        }

        FileAccess.saveMatchedAidsToFile(allMatch);


    }

    public static void match1ToMany(ArrayList<Donor> donorViews, ArrayList<NGO> NGOViews) throws IOException {
        System.out.println("Match 1 to many"); // test
    }

    public static void matchManyTo1(ArrayList<Donor> donorViews, ArrayList<NGO> NGOViews) throws IOException {
        System.out.println("Match many to 1"); // test
    }

    public static void matchManyToMany(ArrayList<Donor> donorViews, ArrayList<NGO> NGOViews) throws IOException {
        System.out.println("Match many to many"); // test
    }

    ///////////////////////////////////////////////////////////////////////////////////////////////////////////////

}
