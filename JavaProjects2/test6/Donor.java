import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Donor {

    private String name;
    private String phoneNumber;
    private String aids;
    private Integer quantity;
    private String status;

    public Donor() {
    }

    public Donor(String name, String phoneNumber, String aids, Integer quantity, String status) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.aids = aids;
        this.quantity = quantity;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAids() {
        return aids;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getStatus() {
        return status;
    }

    public String toCSVString() {
        return name + "," + phoneNumber + "," + aids + "," + Integer.toString(quantity) + "," + status;
    }

    public String toString() {
        return name + "     " + phoneNumber + "      " + aids + "     " + quantity + "     " + status;
    }

    public static void donorViewsOnly(ArrayList<Donor> donorViews) throws IOException {
        System.out.println(
            "Donor      Phone          Aids         Quantity Status");
        System.out.println(
            "---------- -------------- ------------ -------- ----------");
            for (int iAids = 0; iAids < donorViews.size(); iAids++) {
                
                    System.out.printf("%-10s %-14s %-10s %10d %-10s %n",
                            donorViews.get(iAids).getName(),
                            donorViews.get(iAids).getPhoneNumber(),
                            donorViews.get(iAids).getAids(),
                            donorViews.get(iAids).getQuantity(),
                            donorViews.get(iAids).getStatus());
                
            }
    }

    public static void donorViews(NewAccount currentID, ArrayList<Match> allMatch, ArrayList<Donor> donorViews)
            throws IOException {
        System.out.println("donor view aids"); // test
        System.out.println();
        System.out.println(
                "Donor      Phone          Aids         Quantity NGO          Manpower  Status");
        System.out.println(
                "---------- -------------- ------------ -------- ------------ --------- ----------");
        for (int iMatch = 0; iMatch < allMatch.size(); iMatch++) {
            if (currentID.getName().equals(allMatch.get(iMatch).getDonor())) {
                System.out.printf("%-10s %-14s %-10s %10d %-10s %10d %-10s %n",
                        allMatch.get(iMatch).getDonor(), allMatch.get(iMatch).getPhone(),
                        allMatch.get(iMatch).getAids(),
                        allMatch.get(iMatch).getQuantity(), allMatch.get(iMatch).getNGO(),
                        allMatch.get(iMatch).getManpower(),
                        allMatch.get(iMatch).getStatus());
            }
        }
        for (int iAids = 0; iAids < donorViews.size();) {
            if (currentID.getName().equals(donorViews.get(iAids).getName())) {
                System.out.printf("%-10s %-14s %-10s %10d %-10s %10s %-10s %n",
                        donorViews.get(iAids).getName(),
                        donorViews.get(iAids).getPhoneNumber(),
                        donorViews.get(iAids).getAids(),
                        donorViews.get(iAids).getQuantity(), "--", "--",
                        donorViews.get(iAids).getStatus());
            }
            iAids++;
        }
    }

    public static void donorDonateAids(NewAccount currentID, ArrayList<Donor> donorViews) throws IOException {
        Scanner input = new Scanner(System.in);
        System.out.println("donor donate aids"); // test
        System.out.println();
        System.out.println("Enter aids to donate ");
        String aidName = input.next();
        System.out.println("Quantity: ");
        String quantity = input.next();
        System.out.println();
        int aidQuantity = Integer.parseInt(quantity);

        donorViews.add(new Donor(currentID.getName(), currentID.getAccountInfo(),
                aidName.toUpperCase(), aidQuantity, "Available"));
        FileAccess.saveDonorAidToFile(donorViews);
        System.out.println("Donation is successful");
    }

    public static void donorRegister(ArrayList<NewAccount> accounts) throws IOException {
        System.out.println("Register - donor"); // test

        System.out.println();
        Scanner input3 = new Scanner(System.in);
        System.out.print("Enter new username: ");
        String username = input3.nextLine();
        System.out.print("Enter new password: ");
        String password = input3.nextLine();
        System.out.print("Enter new donor name: ");
        String name = input3.nextLine();
        System.out.print("Enter donor telephone number (eg: 011-12345): ");
        String telephone = input3.nextLine();
        System.out.println();

        int count = 0;
        for (int i = 0; i < accounts.size(); i++) {
            if (username.equals(accounts.get(i).getUsername())) {
                count = 1;
            }
        }
        if (count == 1) {
            System.out.println("Username already exist. Please change username");
            System.out.println("Return to main menu");
        } else {
            accounts.add(new NewAccount(username, password, name, "Donor", telephone));
            System.out.println("Account successfully registered!");
            FileAccess.saveNewAccountToFile(accounts);
        }
    }

}
