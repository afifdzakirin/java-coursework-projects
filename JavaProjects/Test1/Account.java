public class Account {
    private String username;
    private String password;
    private String accType;
    
    public Account() {}
    public Account(String username, String password, String accType){
        this.username = username;
        this.password = password;
        this.accType = accType;
    }
    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }
    public String getType(){
        return accType;
    }
    public String toString(){
        return username + "        " + password + "          " + accType;
    }
    public String toCSVString(){
        return username + "," + password + ","+ accType;
    }
}


