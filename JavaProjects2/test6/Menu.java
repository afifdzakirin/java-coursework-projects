import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    public static void loginMenu() throws IOException {
        System.out.println("Login account"); // test
        Scanner input3 = new Scanner(System.in);
        String choice3;
        int page3 = 1;

        while (page3 != 0) {
            ArrayList<NewAccount> accounts = FileAccess.readAllAccount();
            NewAccount currentID = new NewAccount();
            System.out.println();
            System.out.println("Choose the account type(Donor/NGO): ");
            System.out.print("> ");

            choice3 = input3.next();

            // login donor
            if (choice3.toLowerCase().equals("donor")) {
                System.out.println("Register - donor"); // test

                System.out.println();
                Scanner input5 = new Scanner(System.in);
                System.out.println("Enter username:");
                String userName = input5.nextLine();
                System.out.println("Enter password:");
                String passWord = input5.nextLine();
                System.out.println();

                String loginID = (userName + "," + passWord + "," + "Donor");

                for (int i = 0; i < accounts.size(); i++) {
                    if (loginID.equals(accounts.get(i).getLoginID())) {
                        currentID = accounts.get(i);
                        System.out.println("Login Successful Donor");

                        // donor page
                        Scanner input4 = new Scanner(System.in);
                        int choice4;
                        do {
                            ArrayList<Donor> donorViews = FileAccess.readDonorAids();
                            ArrayList<Match> allMatch = FileAccess.readMatchFile();

                            System.out.println();
                            System.out.println("Donor page");
                            System.out.println("Donor name: " + currentID.getName());
                            System.out.println("Phone number: " + currentID.getAccountInfo());
                            System.out.println();
                            System.out.println("Enter your choice:");
                            System.out.println("1: Enter aids to donate");
                            System.out.println("2: View the list of aids");
                            System.out.println("0: Quit to main menu");
                            System.out.print("> ");

                            choice4 = input4.nextInt();
                            switch (choice4) {

                                // donor donate aids
                                case 1:
                                    Donor.donorDonateAids(currentID, donorViews);
                                    break;

                                // donor view aids
                                case 2:
                                    Donor.donorViews(currentID, allMatch, donorViews);
                                    break;

                                case 0:
                                    System.out.println("Quit"); // test
                                    break;

                                default:
                                    System.out.println("Please enter the right choice");
                                    break;
                            }
                        } while (choice4 != 0);

                    }
                }
                if (currentID.getLoginID().equals(loginID)) {
                    page3 = 0;
                } else {
                    System.out.println("Invalid username or password");
                    System.out.println("Please try again. Return to main menu");
                    page3 = 0;
                }
            }

            // login NGO
            else if (choice3.toLowerCase().equals("ngo")) {
                System.out.println("Register - NGO"); // test

                System.out.println();
                Scanner input5 = new Scanner(System.in);
                System.out.println("Enter username:");
                String userName = input5.nextLine();
                System.out.println("Enter password:");
                String passWord = input5.nextLine();
                System.out.println();

                String loginID = (userName + "," + passWord + "," + "NGO");

                for (int i = 0; i < accounts.size(); i++) {
                    if (loginID.equals(accounts.get(i).getLoginID())) {
                        currentID = accounts.get(i);
                        System.out.println("Login Successful NGO");

                        // NGO page
                        Scanner input4 = new Scanner(System.in);
                        int choice4;
                        do {
                            ArrayList<NGO> NGOViews = FileAccess.readNGOAids();
                            ArrayList<Match> allMatch = FileAccess.readMatchFile();

                            System.out.println();
                            System.out.println("NGO page");
                            System.out.println("NGO name: " + currentID.getName());
                            System.out.println("Manpower: " + currentID.getAccountInfo());
                            System.out.println();
                            System.out.println("Enter your choice:");
                            System.out.println("1: Enter aids to request");
                            System.out.println("2: View the list of aids");
                            System.out.println("0: Quit to main menu");
                            System.out.print("> ");

                            choice4 = input4.nextInt();
                            switch (choice4) {

                                // NGO request aids
                                case 1:
                                    NGO.NGORequestAids(currentID, NGOViews);
                                    break;

                                // NGO view aids
                                case 2:
                                    NGO.NGOViews(currentID, allMatch, NGOViews);
                                    break;

                                case 0:
                                    System.out.println("Quit"); // test
                                    break;

                                default:
                                    System.out.println("Please enter the right choice");
                                    break;
                            }

                        } while (choice4 != 0);
                        page3 = 0;
                    }
                }
                if (currentID.getLoginID().equals(loginID)) {
                    page3 = 0;
                } else {
                    System.out.println("Invalid username or password");
                    System.out.println("Please try again. Return to main menu");
                    page3 = 0;
                }
            }

            else {
                System.out.println();
                System.out.println("Please enter the right type");
                System.out.println("1: Login again");
                System.out.println("0: Go to main menu");
                System.out.print("> ");

                int exit = input3.nextInt();
                if (exit == 0) {
                    page3 = 0;
                }
            }
        }
    }

    public static void registerMenu() throws IOException {
        System.out.println("Register"); // test
        Scanner input2 = new Scanner(System.in);
        String choice2;
        int page2 = 1;

        while (page2 != 0) {
            ArrayList<NewAccount> accounts = FileAccess.readAllAccount();
            System.out.println();
            System.out.println("Choose the account type(Donor/NGO): ");
            System.out.print("> ");

            choice2 = input2.next();

            // register donor
            if (choice2.toLowerCase().equals("donor")) {
                Donor.donorRegister(accounts);
                page2 = 0;
            }

            // register NGO
            else if (choice2.toLowerCase().equals("ngo")) {
                NGO.NGORegister(accounts);
                page2 = 0;
            }

            else {
                System.out.println();
                System.out.println("Please enter the right type");
                System.out.println("1: Register again");
                System.out.println("0: Go to main menu");
                System.out.print("> ");

                int exit = input2.nextInt();
                if (exit == 0) {
                    page2 = 0;
                }
            }
        }
    }

    public static void DCMenu() throws IOException {
        System.out.println("Distribution center"); // test
        Scanner input5 = new Scanner(System.in);
        int choice5;
        int page4 = 1;

        while (page4 != 0) {
            System.out.println();
            System.out.println("Distribution center page");
            System.out.println();
            System.out.println("Enter your choice:");
            System.out.println("1: Vies all aids");
            System.out.println("2: Match aids");
            System.out.println("3: Collection center");
            System.out.println("0: Quit to main menu");
            System.out.print("> ");

            choice5 = input5.nextInt();

            // DC view aids
            if (choice5 == 1) {
                DC.DCView();
            }

            // DC match aids
            else if (choice5 == 2) {
                System.out.println("DC - match aids"); // test

                //////////////////////////////////////////////////////////////////////////
                ArrayList<Donor> donorViews = FileAccess.readDonorAids();
                ArrayList<NGO> NGOViews = FileAccess.readNGOAids();
                System.out.println();
                System.out.println("Match page");
                System.out.println();

                Donor.donorViewsOnly(donorViews);
                System.out.println();
                NGO.NGOViewsOnly(NGOViews);

                System.out.println();
                System.out.println("Enter your choice:");
                System.out.println("1: Match 1 to 1");
                System.out.println("2: Match 1 to many");
                System.out.println("3: Match many to 1");
                System.out.println("4: Match many to many");

                int choice7 = input5.nextInt();

                if (choice7 == 1) {
                    Match.match1To1(donorViews, NGOViews);
                }
                else if (choice7 == 2) {
                    Match.match1ToMany(donorViews, NGOViews);
                }

                else if (choice7 == 3) {
                    Match.matchManyTo1(donorViews, NGOViews);
                }

                else {
                    Match.matchManyToMany(donorViews, NGOViews);
                }




                //////////////////////////////////////////////////////////////////////////

            }

            // DC collection center
            else if (choice5 == 3) {
                System.out.println("DC - collection center"); // test
                Scanner input6 = new Scanner(System.in);
                String choice6;
                int page6 = 1;
                while (page6 != 0) {
                    System.out.println();
                    System.out.println("Choose the collection type(FIFO/Priority): ");
                    System.out.println("*Note: FIFO = First In First Out");
                    System.out.print("> ");

                    choice6 = input6.next();

                    // DC FIFO
                    if (choice6.toLowerCase().equals("fifo")) {
                        DC.DCFIFO();
                        page6 = 0;
                    }

                    // DC Priority
                    else if (choice6.toLowerCase().equals("priority")) {
                        DC.DCPriority();
                        page6 = 0;
                    }

                    else {
                        System.out.println();
                        System.out.println("Please enter the rigth type");
                        System.out.println("1: Choose again");
                        System.out.println("0: Go to Distribution center page");
                        System.out.print("> ");

                        int exit = input6.nextInt();
                        if (exit == 0) {
                            page6 = 0;
                        }
                    }

                }
            }

            else if (choice5 == 0) {
                System.out.println("Quit"); // test
                page4 = 0;
            }

            else {
                System.out.println("Please enter the right choice");
            }
        }
    }

    
}
