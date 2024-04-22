package webapp.resource;
import java.util.Date;
/**
 *
 * @author Meltem Yanoglu
 */

public class Award {
    private int AwardId;
    private String Category;
    private Date Year;
    private String winnername;
 
    public Award(int awardId, String category, Date year, String genre, String winnername) {
        AwardId = awardId;
        Category = category;
        Year = year;
        this.winnername = winnername;
    }


    //get-set
    public int getAwardId() {
    	return AwardId;
    }

    public void setAwardId(int awardId) {
    	AwardId = awardId;
    }
    
    public String getCategory() {
        return Category;
    }

    public void setCategory(String category) {
        Category = category;
    }

    public Date getYear() {
        return Year;
        
    }
    public void setYear(Date year) {
        Year = year;
    }

	public String getWinnername() {
		return winnername;
	}

	public void setWinnername(String winnername) {
		this.winnername = winnername;
	}



}
   
