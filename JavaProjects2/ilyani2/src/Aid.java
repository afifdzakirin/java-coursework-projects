
import java.util.Comparator;

/**
 * Aid represents the details an aid.
 * The aid, aidDonor, aidRecipient and status are String
 * The aidQuantity is an int
 * Superclass
 */

public class Aid {
    protected String aid;
    protected int aidQuantity;
    protected String aidDonor;
    protected String aidRecipient;
    protected String status;


    /**
     * Constructs the aid with the specified aid, aidQuantity, aidDonor, aidRecipient and status
     *
     * @param aid    the name of the aid
     * @param aidQuantity    the quantity of the aid
     * @param aidDonor       the name of the aid donor
     * @param aidRecipient   the recipient of the aid
     * @param status        the status of the aid
     */
    public Aid() {
    }

    public Aid(String aid, int aidQuantity, String aidDonor, String aidRecipient, String status) {
        this.aid = aid;
        this.aidQuantity = aidQuantity;
        this.aidDonor = aidDonor;
        this.aidRecipient = aidRecipient;
        this.status = status;
    }

    /**
     * @return aid, aidQuantity, aidDonor, aidRecipient and status as String to display in console
     */
    public String toString() {
        return aid + "     " + aidQuantity + "      " + aidDonor + "     " + aidRecipient+ "     " + status;
    }

    /**
     * @return aid, aidQuantity, aidDonor, aidRecipient and status to be formatted into the csv file
     */
    public String toCSVString() {
        return aid + "," + aidQuantity + "," + aidDonor + "," + aidRecipient+ "," + status;
    }

    public void setAid (String aid){
        this.aid = aid;
    }
    public String getAid() {
        return aid;
    }

    public void setAidQuantity (int aidQuantity){
        this.aidQuantity = aidQuantity;
    }
    public int getAidQuantity() {
        return aidQuantity;
    }

    public void setAidDonor (String aidDonor){
        this.aidDonor = aidDonor;
    }
    public String getAidDonor() {
        return aidDonor;
    }

    public void setAidRecipient (String aidRecipient){
        this.aidRecipient = aidRecipient;
    }
    public String getAidRecipient() {
        return aidRecipient;
    }

    public void setStatus (String status){
        this.status = status;
    }
    public String getStatus() {
        return status;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Aid) {
            Aid o = (Aid) obj;
            return o.aidDonor == this.aidDonor;
        }
        return false;
    }

    public static Comparator<Aid> COMPARE_BY_QUANTITY_ASCENDING = new Comparator<Aid>() {
        public int compare(Aid one, Aid two) {
            return Integer.compare(one.aidQuantity,two.aidQuantity);
        }
    };

    public static Comparator<Aid> COMPARE_BY_QUANTITY_DESCENDING = new Comparator<Aid>() {
        public int compare(Aid one, Aid two) {
            if (one.aid.compareTo(two.aid) == 0){
                one.setAidQuantity(one.getAidQuantity() + two.getAidQuantity());
            }
            return Integer.compare(two.aidQuantity,one.aidQuantity);
        }
    };

    public static Comparator<Aid> COMPARE_BY_MATCHED = new Comparator<Aid>() {
        public int compare(Aid one, Aid two) {
            return two.aidRecipient.compareTo(one.aidRecipient);
        }
    };
}