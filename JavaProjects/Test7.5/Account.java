public class Account {
    protected String username;
    protected String password;
    protected String name;
    protected String accountType;

    public Account() {}
    public Account (String username, String password, String name, String accountType) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.accountType = accountType;
    }


    public String toString() {
        return username + "     " + password + "      "+ name + "     " + accountType;
    }

    public String toCSVString() {
        return username + "," + password + ","+ name + "," + accountType ;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword(){
        return password;
    }
    
    public String getName() {
        return name;
    }

    public String getAccountType() {
        return accountType;
    }

    @Override
    public boolean equals(Object comparedObject) {
        if (this == comparedObject) {
            return true;
        }
        if (!(comparedObject instanceof Account)) {
            return false;
        }

        // let's convert the object to a Book-object
        Account comparedAccount = (Account) comparedObject;

        // if the instance variables of the objects are the same, so are the objects
        if (this.username.equals(comparedAccount.username) &&
            this.password.equals(comparedAccount.password) &&
            this.name.equals(comparedAccount.name) &&
            this.accountType.equals(comparedAccount.accountType)) {
            return true;
        }

        // otherwise, the objects aren't the same
        return false;
    }
}