import java.io.IOException;
import java.util.ArrayList;


public class Priority implements Comparable<Priority>{
    String NGO;  
    String manpower;  
    String status;  

    public Priority() {};
    Priority(String NGO,String manpower,String status){  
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

    public static String getPriorityList(ArrayList<Priority> currentList , String current) throws IOException{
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

    public int compareTo(Priority st){  
        if(manpower==st.manpower)  
        return 0;  
        else if(Integer.parseInt(manpower)<Integer.parseInt(st.manpower))  
        return 1;  
        else  
        return -1;  
    }

}