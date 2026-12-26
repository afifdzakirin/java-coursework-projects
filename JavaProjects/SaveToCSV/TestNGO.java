import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestNGO {
    public static void main(String[] args) throws IOException{
        System.out.println("Load NGO data from file...");
        System.out.println("NGO  Manpower     Aids    Quantity");
        ArrayList<NGO> ngos = readNGOFromFile();
        for (int i = 0; i < ngos.size(); i++)
            System.out.println (ngos.get(i));
        System.out.println();

        // insert a new NGO 
        Scanner input = new Scanner(System.in);
        System.out.print ("Enter new NGO name: ");
        String name = input.nextLine();
        System.out.print ("Enter NGO manpower (eg: 15): ");      
        int manpower = input.nextInt();
        System.out.print ("Enter the name of aid to be donated (eg: Tissues/Clothes): ");   
        String aid = input.nextLine();
        System.out.print ("Enter the quantity of aid to be donated (eg: 31): ");   
        int quantity = input.nextInt();
        input.nextLine();
        ngos.add (new NGO(name, manpower, aid, quantity));

        System.out.println("NGO  Manpower     Aids    Quantity");
        
        for (int i = 0; i < ngos.size(); i++)
            System.out.println (ngos.get(i));
        System.out.println ();

        System.out.println ("Save NGO to file...");
        saveNGOToFile (ngos);
    }

    private static ArrayList<NGO> readNGOFromFile() throws IOException {
        ArrayList <NGO> ngos = new ArrayList<>();

        // read NGO.csv into a list of lines
        List<String> lines = Files.readAllLines(Paths.get("NGO.csv"));
        for (int i = 0; i < lines.size(); i++){
            //split a line by comma
            String[] items = lines.get(i).split(",");
            int manpower = Integer.parseInt(items[1]);
            int quantity = Integer.parseInt(items[3]); //convert String to int
            ngos.add (new NGO(items[0], manpower, items[2], quantity));
        }
        return ngos;
    }
    private static void saveNGOToFile(ArrayList<NGO>ngos)
        throws IOException
    {
        // read NGO.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < ngos.size(); i++)
            sb.append (ngos.get(i).toCSVString() + "\n");
        Files.write(Paths.get("NGO.csv"), sb.toString().getBytes());
    }
    
}
