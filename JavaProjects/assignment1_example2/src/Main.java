import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
        ArrayList<NGO> NGOAccounts = new ArrayList<>();
        ArrayList<Donor> DonorAccounts = new ArrayList<>();
        ArrayList<Aid> aidList = readAidFile();
        readAccountFile(NGOAccounts, DonorAccounts);
        setAidIntoAccounts(NGOAccounts, DonorAccounts,aidList);

        Scanner input = new Scanner(System.in);
        int choiceMain,choiceSignIn,choiceMenu;

        do {
            System.out.println();
            System.out.println("--------------------------------------");
            System.out.println("Welcome to Aid Distribution System");
            System.out.println("Enter your choice:");
            System.out.println("1: Donor");
            System.out.println("2: NGO");
            System.out.println("3: Distribution center");
            System.out.println("0: Quit");
            System.out.print("> ");
            choiceMain = input.nextInt();

            if (choiceMain != 0&&choiceMain != 1&&choiceMain != 2&&choiceMain != 3){
                System.out.println("Invalid Input!");
                pressAnyKeyToContinue();
            }
        }while(choiceMain != 0&&choiceMain != 1&&choiceMain != 2&&choiceMain != 3);

        int currentUser = -1;
        switch (choiceMain){
            case 1:
                do{
                    System.out.println();
                    System.out.println("--------------------------------------");
                    System.out.println("Enter your choice:");
                    System.out.println("1: Login");
                    System.out.println("2: Register");
                    System.out.print("> ");
                    choiceSignIn = input.nextInt();

                    if (choiceSignIn == 1) {
                        currentUser = login(NGOAccounts, DonorAccounts, "Donor");
                    }
                    else if (choiceSignIn == 2){
                        register(NGOAccounts, DonorAccounts, "Donor");
                    }
                    else{
                        System.out.println("Invalid Input.");
                        pressAnyKeyToContinue();
                    }
                    if (currentUser >= 0){
                        choiceSignIn = 0;
                    }
                }while (choiceSignIn != 0);

                do{
                    System.out.println();
                    System.out.println("--------------------------------------");
                    System.out.println("Main Menu:");
                    System.out.println("1: Add an aid donation");
                    System.out.println("2: View aids donated");
                    System.out.println("0: Save and Quit");
                    System.out.print("> ");
                    choiceMenu = input.nextInt();

                    if (choiceMenu == 1){
                        System.out.println("--------------------------------------");
                        System.out.println("Donating aid...");
                        System.out.println("Enter aid donation:");
                        String aidName = input.nextLine();
                        System.out.println("Enter quantity of donation:");
                        int aidQuantity = input.nextInt();
                        System.out.println();

                        aidName = capitalizeFirstLetter(aidName);
                        DonorAccounts.get(currentUser).aidList.add(new Aid(aidName,aidQuantity,DonorAccounts.get(currentUser).getUsername(),"-","Available"));
                        System.out.println();
                        System.out.println("Aid added successfully.");
                        pressAnyKeyToContinue();
                    }

                    else if (choiceMenu == 2){
                        System.out.println("--------------------------------------");
                        System.out.println("Displaying aids donated...");
                        System.out.printf("%-15s%-11s%-14s%n","Aid Name","Quantity","Assigned NGO");

                        for (int i = 0;i < DonorAccounts.get(currentUser).aidList.size();i++){
                            System.out.printf("%-15s%-11d%-14s%n",DonorAccounts.get(currentUser).aidList.get(i).getAid(),DonorAccounts.get(currentUser).aidList.get(i).getAidQuantity(),DonorAccounts.get(currentUser).aidList.get(i).getAidRecipient());
                        }
                        pressAnyKeyToContinue();
                    }
                    else if (choiceMenu == 0){
                        saveAccountsToFile(NGOAccounts,DonorAccounts);
                    }
                }while (choiceMenu != 0);
                break;
            case 2:
                do{
                    System.out.println();
                    System.out.println("--------------------------------------");
                    System.out.println("Enter your choice:");
                    System.out.println("1: Login");
                    System.out.println("2: Register");
                    System.out.print("> ");
                    choiceSignIn = input.nextInt();

                    if (choiceSignIn == 1) {
                        currentUser = login(NGOAccounts, DonorAccounts, "NGO");
                    }
                    else if (choiceSignIn == 2){
                        register(NGOAccounts, DonorAccounts, "NGO");
                    }
                    if (currentUser >= 0){
                        choiceSignIn = 0;
                    }
                }while (choiceSignIn != 0);

                do{
                    System.out.println();
                    System.out.println("--------------------------------------");
                    System.out.println("Main Menu:");
                    System.out.println("1: Request an aid");
                    System.out.println("2: View aids received");
                    System.out.println("0: Save and Quit");
                    System.out.print("> ");
                    choiceMenu = input.nextInt();

                    if (choiceMenu == 1){
                        System.out.println("--------------------------------------");
                        System.out.println("Donating aid...");
                        System.out.println("Enter aid donation:");
                        String aidName = input.nextLine();
                        System.out.println("Enter quantity of donation:");
                        int aidQuantity = input.nextInt();
                        System.out.println();

                        aidName = capitalizeFirstLetter(aidName);
//                        NGOAccounts.get(currentUser).aidList.add(new Aid(aidName,aidQuantity,NGOAccounts.get(currentUser).getUsername(),"none","Available"));
                        NGOAccounts.get(currentUser).addAidNeeded(aidName,aidQuantity);
                        System.out.println();
                        System.out.println("Aid has been requested.");
                        pressAnyKeyToContinue();
                    }

                    else if (choiceMenu == 2){
                        System.out.println("--------------------------------------");
                        System.out.println("Displaying aids received...");
                        System.out.printf("%-15s%-11s%-10s%n","Aid Name","Quantity","Donor");

                        for (int i = 0;i < DonorAccounts.get(currentUser).aidList.size();i++){
                            System.out.printf("%-15s%-11d%-10s%n",NGOAccounts.get(currentUser).aidList.get(i).getAid(),NGOAccounts.get(currentUser).aidList.get(i).getAidQuantity(),NGOAccounts.get(currentUser).aidList.get(i).getAidDonor());
                        }
                        pressAnyKeyToContinue();
                    }
                    else if (choiceMenu == 0){
                        saveAccountsToFile(NGOAccounts,DonorAccounts);
                    }
                }while (choiceMenu != 0);
                break;
        }
    }

    private static ArrayList<Aid> readAidFile() throws IOException {
        ArrayList<Aid> aidList = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("aid.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            aidList.add(new Aid(items[0], Integer.parseInt(items[1]), items[2], items[3], items[4]));
        }
        return aidList;
    }

    private static void readAccountFile(ArrayList<NGO> NGOAccounts, ArrayList<Donor> DonorAccounts) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get("accounts.csv"));
        for (int i = 0; i < lines.size(); i++) {
            String[] items = lines.get(i).split(",");
            if (Objects.equals(items[2], "NGO")){
                NGOAccounts.add(new NGO(items[0], items[1], items[2], items[3], items[4]));
            }
            else if (Objects.equals(items[2], "Donor")){
                DonorAccounts.add(new Donor(items[0], items[1], items[2], items[3], items[4]));
            }

        }
    }

    private static void saveAccountsToFile(ArrayList<NGO> NGOAccounts, ArrayList<Donor> DonorAccounts) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < DonorAccounts.size(); i++)
            sb.append(DonorAccounts.get(i).toCSVString() + "\n");
        for (int i = 0; i < NGOAccounts.size(); i++)
            sb.append(NGOAccounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("accounts.csv"), sb.toString().getBytes());
    }

    private static void saveAidToFile(ArrayList<Aid> aidList) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < aidList.size(); i++)
            sb.append(aidList.get(i).toCSVString() + "\n");
        Files.write(Paths.get("aid.csv"), sb.toString().getBytes());
    }

    private static void setAidIntoAccounts(ArrayList<NGO> NGOAccounts, ArrayList<Donor> DonorAccounts,ArrayList<Aid> aidList){
        for (int i = 0; i < DonorAccounts.size();i++) {
            for (int j = 0; j < aidList.size(); j++) {
                if (Objects.equals(aidList.get(j).getAidDonor(), DonorAccounts.get(i).getUsername())) {
                    DonorAccounts.get(i).addAid(aidList.get(j));
                }
            }
        }
        for (int i = 0; i < NGOAccounts.size();i++) {
            for (int j = 0; j < aidList.size(); j++) {
                if (Objects.equals(aidList.get(j).getAidRecipient(), NGOAccounts.get(i).getUsername())) {
                    NGOAccounts.get(i).addAid(aidList.get(j));
                }
            }
        }
    }

    private static int login(ArrayList<NGO> NGOAccounts, ArrayList<Donor> DonorAccounts, String type){
        int currentUser = -1;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter username:");
        String userName = input.nextLine();
        System.out.println("Enter password:");
        String passWord = input.nextLine();
        System.out.println();
        String loginID = (userName + "," + passWord + "," + type);
        if (Objects.equals(type, "Donor")){
            for (int i = 0; i < DonorAccounts.size(); i++) {
                if (loginID.equals(DonorAccounts.get(i).getDonorLogin())) {
                    currentUser = i;
                    System.out.println("Login Successful");
                    break;
                }
            }
        }
        else if (Objects.equals(type, "NGO")){
            for (int i = 0; i < NGOAccounts.size(); i++) {
                if (loginID.equals(NGOAccounts.get(i).getNGOLogin())) {
                    currentUser = i;
                    System.out.println("Login Successful");
                    break;
                }
            }
        }
        if (currentUser == -1){
            System.out.println("Incorrect credentials. Please try again.");
        }
        return currentUser;
    }

    private static void register(ArrayList<NGO> NGOAccounts, ArrayList<Donor> DonorAccounts, String type){
        boolean exist = false;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter username:");
        String userName = input.nextLine();
        System.out.println("Enter password:");
        String passWord = input.nextLine();
        System.out.println();
        String loginID = (userName + "," + passWord + "," + type);
        if (Objects.equals(type, "Donor")){
            System.out.println("Enter phone number:");
            String phoneNo = input.nextLine();
            for (int i = 0; i < DonorAccounts.size(); i++) {
                if (loginID.equals(DonorAccounts.get(i).getDonorLogin())) {
                    exist = true;
                    break;
                }
            }
            if (!exist){
                DonorAccounts.add(new Donor(userName,passWord,type,phoneNo,"false"));
                System.out.println("Account successfully registered! Please proceed to log in.");
            }
        }
        else if (Objects.equals(type, "NGO")){
            System.out.println("Enter manpower:");
            String manpower = input.nextLine();
            for (int i = 0; i < NGOAccounts.size(); i++) {
                if (loginID.equals(NGOAccounts.get(i).getNGOLogin())) {
                    exist = true;
                    break;
                }
            }
            if (!exist){
                NGOAccounts.add(new NGO(userName,passWord,type,manpower,"false"));
                System.out.println("Account successfully registered! Please proceed to log in.");
            }
        }
        if (exist){
            System.out.println("User already exists. Please try again.");
        }
    }

    public static String capitalizeFirstLetter(String str) {
        str = str.toLowerCase();
        if(str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    public static void pressAnyKeyToContinue()
    {
        System.out.println("Press Enter key to continue...");
        try
        {
            System.in.read();
        }
        catch(Exception e)
        {}
    }
}
