import java.util.ArrayList;

/**
 * Donor represents the details of a Donor account.
 * The username, password, accountType, phoneNo and matched are String
 * aidList is an ArrayList of the Aid class
 * Uses superclass Account
 */
public class Donor extends Account {
    private String phoneNo;
    private String matched;
    ArrayList<Aid> aidList = new ArrayList<>();

    /**
     *
     * @param username the username of the account
     * @param password the password of the account
     * @param accountType the account type of the account
     * @param phoneNo the phone number of the account
     * @param matched the matched status of the account
     */
    public Donor() {}
    public Donor (String username, String password, String accountType, String phoneNo,String matched) {
        super(username, password, accountType);
        this.phoneNo = phoneNo;
        this.matched = matched;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void addAid(Aid aid){
        aidList.add(aid);
    }

    public Aid Aid(int i){
        return aidList.get(i);
    }

    public void setMatched (String matched){
        this.matched = matched;
    }
    public String getMatched() {
        return matched;
    }

    public String toCSVString() {
        return username + "," + password + "," + accountType + "," + phoneNo+ "," + matched;
    }

    public String toString() {
        return username + "     " + password + "     " + accountType + "     " + phoneNo;
    }

    public String getDonorLogin() {
        return username + "," + password + ","+ accountType;
    }


    @Override
    public boolean equals(Object comparedObject) {
        if (this == comparedObject) {
            return true;
        }
        if (!(comparedObject instanceof Donor)) {
            return false;
        }

        Donor comparedDonor = (Donor) comparedObject;

        // if the instance variables of the objects are the same, so are the objects
        if (this.username.equals(comparedDonor.username) &&
                this.password.equals(comparedDonor.password) &&
                //this.name.equals(comparedDonor.name) &&
                this.accountType.equals(comparedDonor.accountType)) {//&&
            //this.manpower.equals(comparedDonor.manpower)) {
            return true;
        }

        // otherwise, the objects aren't the same
        return false;
    }
}
