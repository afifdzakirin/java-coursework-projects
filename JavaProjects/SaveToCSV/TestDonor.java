import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestDonor {
    public static void main(String[] args) throws IOException{
        System.out.println("Load donor data from file...");
        System.out.println("Donor  Phone          Aids        Quantity");
        ArrayList<Donor> donor = readDonorFromFile();
        for (int i = 0; i < donor.size(); i++)
            System.out.println (donor.get(i));
        System.out.println();

        // insert a new Donor 
        Scanner input = new Scanner(System.in);
        System.out.print ("Enter new donor name: ");
        String name = input.nextLine();
        System.out.print ("Enter new donor telephone number (eg: 011-12345): ");      
        String telephone = input.nextLine();
        System.out.print ("Enter the name of aid to be donated (eg: Tissues/Clothes): ");   
        String aid = input.nextLine();
        System.out.print ("Enter the quantity of aid to be donated (eg: 31): ");   
        int quantity = input.nextInt();
        input.nextLine();
        donor.add (new Donor(name, telephone, aid, quantity));

        System.out.println("Donor  Phone          Aids        Quantity");
        for (int i = 0; i < donor.size(); i++)
            System.out.println (donor.get(i));
        System.out.println ();

        System.out.println ("Save donor to file...");
        saveDonorToFile (donor);
    }

    private static ArrayList<Donor> readDonorFromFile() throws IOException {
        ArrayList <Donor> donor = new ArrayList<>();

        // read donor.csv into a list of lines
        List<String> lines = Files.readAllLines(Paths.get("donor.csv"));
        for (int i = 0; i < lines.size(); i++){
            //split a line by comma
            String[] items = lines.get(i).split(",");
            int quantity = Integer.parseInt(items[3]); //convert String to int
            donor.add (new Donor(items[0], items[1], items[2], quantity));
        }
        return donor;
    }
    private static void saveDonorToFile(ArrayList<Donor>donor)
        throws IOException
    {
        // read donor.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < donor.size(); i++)
            sb.append (donor.get(i).toCSVString() + "\n");
        Files.write(Paths.get("donor.csv"), sb.toString().getBytes());
    }
    
}
