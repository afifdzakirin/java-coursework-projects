import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class DC {
    public static void DCView() throws IOException {
        ArrayList<Match> allMatch = FileAccess.readMatchFile();
        System.out.println("DC - view aids"); // test
        System.out.println();
        System.out.println(
                "Donor      Phone          Aids         Quantity NGO          Manpower  Status");
        System.out.println(
                "---------- -------------- ------------ -------- ------------ --------- ----------");
        for (int iMatch = 0; iMatch < allMatch.size(); iMatch++) {
            System.out.printf("%-10s %-14s %-10s %10d %-10s %10d %-10s %n",
                    allMatch.get(iMatch).getDonor(), allMatch.get(iMatch).getPhone(),
                    allMatch.get(iMatch).getAids(),
                    allMatch.get(iMatch).getQuantity(), allMatch.get(iMatch).getNGO(),
                    allMatch.get(iMatch).getManpower(),
                    allMatch.get(iMatch).getStatus());
        }
    }

    public static void DCFIFO() throws IOException {
        System.out.println("DC - FIFO"); // test
        Queue<String> list = new Queue<>();
        List<String> listQueue = new ArrayList<String>();
        listQueue.add("test");
        Scanner input4 = new Scanner(System.in);
        int choice;
        do {
            ArrayList<Priority> listNGO = new ArrayList<Priority>(); // test
            ArrayList<Donor> donorViews = FileAccess.readDonorAids();
            ArrayList<Match> allMatch = FileAccess.readMatchFile();
            ArrayList<Match> NewAllMatch = new ArrayList<Match>();

            System.out.println();
            System.out.println("DC RECORDS");
            System.out.println(
                    "Donor      Phone          Aids         Quantity NGO          Manpower  Status");
            System.out.println(
                    "---------- -------------- ------------ -------- ------------ --------- ----------");
            for (int iMatch = 0; iMatch < allMatch.size(); iMatch++) {
                System.out.printf("%-10s %-14s %-10s %10d %-10s %10d %-10s %n",
                        allMatch.get(iMatch).getDonor(), allMatch.get(iMatch).getPhone(),
                        allMatch.get(iMatch).getAids(),
                        allMatch.get(iMatch).getQuantity(), allMatch.get(iMatch).getNGO(),
                        allMatch.get(iMatch).getManpower(),
                        allMatch.get(iMatch).getStatus());
                if (allMatch.get(iMatch).getStatus().equals("Reserved")) {
                    listNGO.add(new Priority(allMatch.get(iMatch).getNGO(),
                            allMatch.get(iMatch).getManpower(),
                            allMatch.get(iMatch).getStatus()));
                }
            }

            for (int iAids = 0; iAids < donorViews.size(); iAids++) {
                System.out.printf("%-10s %-14s %-10s %10d %-10s %10s %-10s %n",
                        donorViews.get(iAids).getName(), donorViews.get(iAids).getPhoneNumber(),
                        donorViews.get(iAids).getAids(),
                        donorViews.get(iAids).getQuantity(), "--", "--",
                        donorViews.get(iAids).getStatus());
            }

            System.out.println();
            System.out.println("FIFO queue: " + list);
            System.out.println("Option");
            System.out.println("1 - Enqueue an NGO");
            System.out.println("2 - Dequeue an NGO");
            System.out.println("0 - Exit");
            System.out.print("Command > ");

            choice = input4.nextInt();

            switch (choice) {
                case 1:
                    int check = 0;
                    int check2 = 0;
                    System.out.println();
                    System.out.println("Enqueue an NGO"); // test

                    String queeuNGO = input4.nextLine();

                    if (queeuNGO.equals("")){
                        System.out.println("Please enter NGO name");
                        break;
                    }
                    else {
                        queeuNGO = queeuNGO.substring(1);
                    }

                    for (int i = 0; i < listNGO.size(); i++) {
                        if (queeuNGO.toUpperCase().equals(listNGO.get(i).getNGO().toUpperCase())) {
                            for (int j = 0; j < listQueue.size(); j++) {
                                if (queeuNGO.toUpperCase().equals(listQueue.get(j))) {
                                    System.out.println(queeuNGO.toUpperCase() + "  --  " + listQueue.get(j)); // test
                                    System.out.println(); // test
                                    check2 = 1;
                                }
                            }
                            check = 1;
                        }
                    }

                    if (check2 == 0) {
                        if (check == 1) {
                            list.addLast(queeuNGO);
                            listQueue.add(queeuNGO.toUpperCase());
                        }
                    }
                    else {
                        System.out.println(queeuNGO + " is a duplicate");
                        System.out.println("Please insert the other NGO name");
                    }
                    
                    if (check == 0) {
                        System.out.println(queeuNGO + " in not the system to collect aids");
                        System.out.println("Please insert the correct NGO name");
                        System.out.println();
                    }
                    break;

                case 2:
                    System.out.println("Dequeue an NGO"); // test
                    for (int iMatch = 0; iMatch < allMatch.size(); iMatch++) {
                        System.out.println(allMatch.get(iMatch).getNGO().toLowerCase() + "   ----   " + list.getFirst().toLowerCase()); // test
                        System.out.println(); // test
                        if (allMatch.get(iMatch).getNGO().toLowerCase().equals(list.getFirst().toLowerCase())) {
                            NewAllMatch.add(new Match(allMatch.get(iMatch).getDonor(),allMatch.get(iMatch).getPhone(),allMatch.get(iMatch).getAids(),
                            allMatch.get(iMatch).getQuantity(),allMatch.get(iMatch).getNGO(),allMatch.get(iMatch).getManpower(),"Collected"));
                        }
                        else {
                            NewAllMatch.add(new Match(allMatch.get(iMatch).getDonor(),allMatch.get(iMatch).getPhone(),allMatch.get(iMatch).getAids(),
                            allMatch.get(iMatch).getQuantity(),allMatch.get(iMatch).getNGO(),allMatch.get(iMatch).getManpower(),allMatch.get(iMatch).getStatus()));
                        }

                    }
                    FileAccess.saveMatchedAidsToFile(NewAllMatch);
                    list.removeFirst();
                    System.out.println();
                    break;

                case 0:
                    System.out.println("Quit"); // test
                    break;

                default:
                    System.out.println("Please enter the right choice");
                    break;
            }

        } while (choice != 0);
    }

    public static void DCPriority() throws IOException {
        Priority.priority();
    }




}
