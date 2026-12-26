import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileAccess {
    protected static ArrayList<NewAccount> readAllAccount() throws IOException {
        ArrayList<NewAccount> accounts = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("account.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            accounts.add(new NewAccount(items[0], items[1], items[2], items[3], items[4]));
        }
        return accounts;
    }

    protected static ArrayList<Donor> readDonorAids() throws IOException {
        ArrayList<Donor> donorViews = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("donorAids.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            int quantity = Integer.parseInt(items[3]); // convert String to int

            donorViews.add(new Donor(items[0], items[1], items[2], quantity, items[4]));
        }
        return donorViews;
    }

    protected static ArrayList<NGO> readNGOAids() throws IOException {
        ArrayList<NGO> NGOViews = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("NGOAids.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            int manpower = Integer.parseInt(items[1]);
            int quantity = Integer.parseInt(items[3]); // convert String to int

            NGOViews.add(new NGO(items[0], manpower, items[2], quantity, items[4]));
        }
        return NGOViews;
    }

    protected static ArrayList<Match> readMatchFile() throws IOException {
        ArrayList<Match> allMatch = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("matchedAids.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            int quantity = Integer.parseInt(items[3]); // convert String to int
            int manpower = Integer.parseInt(items[5]);
            allMatch.add(new Match(items[0], items[1], items[2], quantity, items[4], manpower, items[6]));
        }
        return allMatch;
    }

    protected static void saveNewAccountToFile(ArrayList<NewAccount> accounts) throws IOException {
        // read donor.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < accounts.size(); i++)
            sb.append(accounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("account.csv"), sb.toString().getBytes());
    }

    protected static void saveDonorAidToFile(ArrayList<Donor> accounts) throws IOException {
        // read donor.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < accounts.size(); i++)
            sb.append(accounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("donorAids.csv"), sb.toString().getBytes());
    }

    protected static void saveNGOAidToFile(ArrayList<NGO> accounts) throws IOException {
        // read NGO.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < accounts.size(); i++)
            sb.append(accounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("NGOAids.csv"), sb.toString().getBytes());
    }

    protected static void saveMatchedAidsToFile(ArrayList<Match> aids) throws IOException {
        // read NGO.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < aids.size(); i++)
            sb.append(aids.get(i).toCSVString() + "\n");
        Files.write(Paths.get("matchedAids.csv"), sb.toString().getBytes());
    }


}
