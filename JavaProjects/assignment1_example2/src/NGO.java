import java.util.ArrayList;
import java.util.HashMap;

/**
 * NGO represents the details of an NGO account.
 * The username, password, accountType, manpower and matched are String
 * aidList is an ArrayList of the Aid class
 * Uses superclass Account
 */
public class NGO extends Account {
    private String manpower;
    private String matched;
    ArrayList<Aid> aidList = new ArrayList<>();
    HashMap<String, Integer> aidNeeded = new HashMap<>();

    /**
     *
     * @param username the username of the account
     * @param password the password of the account
     * @param accountType the account type of the account
     * @param manpower the manpower of the account
     * @param matched the matched status of the account
     */
    public NGO() {}
    public NGO (String username, String password, String accountType, String manpower,String matched) {
        super(username, password, accountType);
        this.manpower = manpower;
        this.matched = matched;
    }

    public String getManpower() {
        return manpower;
    }

    public void addAid(Aid aid){
        aidList.add(aid);
    }

    public Aid getAid(int i){
        return aidList.get(i);
    }

    public void setMatched (String matched){
        this.matched = matched;
    }
    public String getMatched() {
        return matched;
    }

    public void addAidNeeded (String aid,int aidQuantity){
        aidNeeded.put(aid,aidQuantity);
    }

    public String toCSVString() {
        return username + "," + password + "," + accountType + "," + manpower+ "," + matched;
    }

    public String toString() {
        return username + "     " + password + "     " + accountType + "     " + manpower;
    }

    public String getNGOLogin() {
        return username + "," + password + ","+ accountType;
    }


    @Override
    public boolean equals(Object comparedObject) {
        if (this == comparedObject) {
            return true;
        }
        if (!(comparedObject instanceof NGO)) {
            return false;
        }

        NGO comparedNGO = (NGO) comparedObject;

        // if the instance variables of the objects are the same, so are the objects
        if (this.username.equals(comparedNGO.username) &&
                this.password.equals(comparedNGO.password) &&
                //this.name.equals(comparedNGO.name) &&
                this.accountType.equals(comparedNGO.accountType)) {//&&
            //this.manpower.equals(comparedNGO.manpower)) {
            return true;
        }

        // otherwise, the objects aren't the same
        return false;
    }
}
