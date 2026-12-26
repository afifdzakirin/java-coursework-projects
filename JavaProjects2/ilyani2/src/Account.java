/**
 * Account represents the details needed to register and login to an account.
 * The username, password, name and accountType are String
 * Superclass
 */

public class Account {
    protected String username;
    protected String password;
    protected String accountType;


    /**
     * Constructs the account with the specified username, password and account type ; Donor/NGO
     *
     * @param username    the username of an account
     * @param password    the password of an account
     * @param accountType the account type (Donor/NGO) of an account
     */
    public Account() {
    }

    public Account(String username, String password, String accountType) {
        this.username = username;
        this.password = password;
        this.accountType = accountType;
    }

    /**
     * @return username, password, name, accountType as String to display in console
     */
    public String toString() {
        return username + "     " + password + "     " + accountType;
    }

    /**
     * @return username, password, name, accountType to be formatted into the csv file
     */
    public String toCSVString() {
        return username + "," + password + "," + accountType;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getAccountType() {
        return accountType;
    }
}