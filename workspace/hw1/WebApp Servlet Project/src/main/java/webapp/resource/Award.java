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
    private String Winnername;
    private String Genre;
 
    public Award(int awardId, String category, Date year, String winnername, String genre) {
        AwardId = awardId;
        Category = category;
        Year = year;
        Winnername = winnername;
        Genre = genre;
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
	return Winnername;
    }

    public void setWinnername(String winnername) {
	this.Winnername = winnername;
    }
    
    public String getGenre() {
	return Genre;
    }

    public void setGenre(String genre) {
	this.Genre = genre;
    }
    
    



}
   
