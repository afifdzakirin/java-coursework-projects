public class NewAccount {
    private String accountInfo;
    private String username;
    private String password;
    private String name;
    private String accountType;

    public NewAccount() {
    }

    public NewAccount(String username, String password, String name, String accountType, String accountInfo) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.accountType = accountType;
        this.accountInfo = accountInfo;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public String getAccountInfo() {
        return accountInfo;
    }

    public Integer getAccountInfo2() {
        return Integer.parseInt(accountInfo);
    }

    public String getAccountType() {
        return accountType;
    }

    public String getLoginID() {
        return username + "," + password + "," + accountType;
    }

    public String toCSVString() {
        return username + "," + password + "," + name + "," + accountType + "," + accountInfo;
    }

    public String toString() {
        return username + "     " + password + "      " + name + "     " + accountType + "     " + accountInfo;
    }

}
