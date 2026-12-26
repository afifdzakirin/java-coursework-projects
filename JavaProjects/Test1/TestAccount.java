import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//Account
//accounts


public class TestAccount {
    public static void main(String[] args) throws IOException{
        System.out.println("Load account data from file...");
        System.out.println("username  Password     Type");
        ArrayList<Account> accounts = readAccountFromFile();
        for (int i = 0; i < accounts.size(); i++)
            System.out.println (accounts.get(i));

        // insert a new account 
        Scanner input = new Scanner(System.in);
        System.out.print ("Enter new username: ");
        String username = input.nextLine();
        System.out.print ("Enter password: ");      
        String password = input.nextLine();;
        System.out.print ("Enter the account type(Donor/NGO): ");   
        String type = input.nextLine();
        accounts.add (new Account(username, password, type));

        System.out.println("username  Password     Type");
        
        for (int i = 0; i < accounts.size(); i++)
            System.out.println (accounts.get(i));
        System.out.println ();

        System.out.println ("Save account to file...");
        saveAccountToFile (accounts);
    }

    private static ArrayList<Account> readAccountFromFile() throws IOException {
        ArrayList <Account> accounts = new ArrayList<>();

        // read account.csv into a list of lines
        List<String> lines = Files.readAllLines(Paths.get("account.csv"));
        for (int i = 0; i < lines.size(); i++){
            //split a line by comma
            String[] items = lines.get(i).split(",");
            accounts.add (new Account(items[0], items[1], items[2]));
        }
        return accounts;
    }
    private static void saveAccountToFile(ArrayList<Account>accounts)  throws IOException
    {
        // read account.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < accounts.size(); i++)
            sb.append (accounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("account.csv"), sb.toString().getBytes());
    }
    
}
