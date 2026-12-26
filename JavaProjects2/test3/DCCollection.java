import java.io.IOException;
import java.util.ArrayList;

public class DCCollection implements Comparable<DCCollection>{
    String NGO;  
    int manpower;  
    String status;  

    public DCCollection() {};
    DCCollection(String NGO,int manpower,String status){  
    this.NGO=NGO;  
    this.manpower=manpower;  
    this.status=status;  
    }

    public String getNGO(){
        return NGO;
    }

    public String getManpower(){
        return NGO;
    }

    public String getStatus(){
        return NGO;
    }

    public static String getPriorityList(ArrayList<DCCollection> currentList , String current) throws IOException{
        if (current.equals("")) {
            return "]";
        }
        else {
            return "sss";
        }
    }

    public static String  priorityEnqueue() {
        return "";
    }

    public String toString(){
        return NGO + "     " + manpower + "      " + status;
    }

    public int compareTo(DCCollection st){  
        if(manpower==st.manpower)  
        return 0;  
        else if(manpower<st.manpower)  
        return 1;  
        else  
        return -1;  
        
    }
}
