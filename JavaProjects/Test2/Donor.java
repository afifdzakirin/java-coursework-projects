public class Donor extends Account {
    private String phoneNumber;
    private String aidDonated;
    private int quantity;

    public Donor (String username, String password, String name, String accountType, String phoneNumber) {
        super(username, password, name, accountType);
        this.phoneNumber = phoneNumber;
    }

    public Donor (String name, String phoneNumber, String aidDonated, int quantity) {
        super(name);
        this.phoneNumber = phoneNumber;
        this.aidDonated = aidDonated;
        this.quantity = quantity;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String toCSVString(){
        return username + "," + password + ","+ name + "," + accountType + "," + phoneNumber;
    }

    public String toString(){
        return username + "     " + password + "      "+ name + "     " + accountType + "     " + phoneNumber;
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

        // let's convert the object to a Book-object
        Donor comparedDonor = (Donor) comparedObject;

        // if the instance variables of the objects are the same, so are the objects
        if (this.username.equals(comparedDonor.username) &&
            this.password.equals(comparedDonor.password) &&
            //this.name.equals(comparedDonor.name) &&
            this.accountType.equals(comparedDonor.accountType)) {//&&
            //this.phoneNumber.equals(comparedDonor.phoneNumber)) {
            return true;
        }

        // otherwise, the objects aren't the same
        return false;
    }
}

