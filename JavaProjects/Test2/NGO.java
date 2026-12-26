public class NGO extends Account {
    private String manpower;
    private String aidReceived;
    private int quantity;

    public NGO (String username, String password, String name, String accountType, String manpower) {
        super(username, password, name, accountType);
        this.manpower = manpower;
    }

    public NGO (String name, String manpower, String aidReceived, int quantity) {
        super(name);
        this.manpower = manpower;
        this.aidReceived = aidReceived;
        this.quantity = quantity;
    }

    public String getManpower() {
        return manpower;
    }
    public String toCSVString() {
        return username + "," + password + ","+ name + "," + accountType + "," + manpower;
    }

    public String toString() {
        return username + "     " + password + "      "+ name + "     " + accountType + "     " + manpower;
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

        // let's convert the object to a Book-object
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
