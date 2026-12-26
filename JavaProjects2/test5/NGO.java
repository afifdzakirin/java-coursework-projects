import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class NGO {
    private String name;
    private Integer manpower;
    private String aids;
    private Integer quantity;
    private String status;

    public NGO() {
    }

    public NGO(String name, Integer manpower, String aids, Integer quantity, String status) {
        this.name = name;
        this.manpower = manpower;
        this.aids = aids;
        this.quantity = quantity;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public Integer getManpower() {
        return manpower;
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
        return name + "," + Integer.toString(manpower) + "," + aids + "," + Integer.toString(quantity) + "," + status;
    }

    public String toString() {
        return name + "     " + manpower + "      " + aids + "     " + quantity + "     " + status;
    }

    public static void NGOViewsOnly(ArrayList<NGO> NGOViews) throws IOException {
        System.out.println(
                "NGO          Manpower Aids         Quantity Status");
        System.out.println(
                "--------------------- ----------- --------- ----------");
        for (int iAids = 0; iAids < NGOViews.size(); iAids++) {
                System.out.printf("%-10s %10d %-10s %10d %-10s %n",
                        NGOViews.get(iAids).getName(), NGOViews.get(iAids).getManpower(),
                        NGOViews.get(iAids).getAids(),
                        NGOViews.get(iAids).getQuantity(),
                        NGOViews.get(iAids).getStatus());
        }
    }

    public static void NGOViews(NewAccount currentID, ArrayList<Match> allMatch, ArrayList<NGO> NGOViews)
            throws IOException {
        System.out.println("NGO view aids"); // test
        System.out.println();
        System.out.println(
                "NGO          Manpower Aids         Quantity Donor          Phone       Status");
        System.out.println(
                "--------------------- ----------- --------- ---------- -------------- ----------");
        for (int iMatch = 0; iMatch < allMatch.size(); iMatch++) {
            if (currentID.getName().equals(allMatch.get(iMatch).getNGO())) {
                System.out.printf("%-10s %10d %-10s %10d %-10s %-14s %-10s %n",
                        allMatch.get(iMatch).getNGO(), allMatch.get(iMatch).getManpower(),
                        allMatch.get(iMatch).getAids(),
                        allMatch.get(iMatch).getQuantity(), allMatch.get(iMatch).getDonor(),
                        allMatch.get(iMatch).getPhone(),
                        allMatch.get(iMatch).getStatus());
            }
        }
        for (int iAids = 0; iAids < NGOViews.size();) {
            if (currentID.getName().equals(NGOViews.get(iAids).getName())) {
                System.out.printf("%-10s %10d %-10s %10d %-10s %-14s %-10s %n",
                        NGOViews.get(iAids).getName(), NGOViews.get(iAids).getManpower(),
                        NGOViews.get(iAids).getAids(),
                        NGOViews.get(iAids).getQuantity(), "--", "--",
                        NGOViews.get(iAids).getStatus());
            }
            iAids++;
        }
    }

    public static void NGORequestAids(NewAccount currentID, ArrayList<NGO> NGOViews) throws IOException {
        Scanner input = new Scanner(System.in);
        System.out.println("NGO request aids"); // test
        System.out.println();
        System.out.println("Enter aids to request ");
        String aidName = input.next();
        System.out.println("Quantity: ");
        String quantity = input.next();
        System.out.println();
        int aidQuantity = Integer.parseInt(quantity);

        NGOViews.add(new NGO(currentID.getName(), currentID.getAccountInfo2(),
                aidName.toUpperCase(), aidQuantity, "Waiting"));
        FileAccess.saveNGOAidToFile(NGOViews);
        System.out.println("Donation to request is registered");
    }

    public static void NGORegister(ArrayList<NewAccount> accounts) throws IOException {
        System.out.println("Register - NGO"); // test

        System.out.println();
        Scanner input3 = new Scanner(System.in);
        System.out.print("Enter new username: ");
        String username = input3.nextLine();
        System.out.print("Enter new password: ");
        String password = input3.nextLine();
        System.out.print("Enter new NGO name: ");
        String name = input3.nextLine();
        System.out.print("Enter number of manpower: ");
        String manpower = input3.nextLine();
        System.out.println();

        int count = 0;
        for (int i = 0; i < accounts.size(); i++) {
            if (username.equals(accounts.get(i).getUsername())) {
                count = 1;
            }
        }
        if (count == 1) {
            System.out.println("Username already exist. Please change username");
        } else {
            accounts.add(new NewAccount(username, password, name, "NGO", manpower));
            System.out.println("Account successfully registered!");
            FileAccess.saveNewAccountToFile(accounts);
        }
    }

}
