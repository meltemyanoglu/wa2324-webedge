package webapp.resource;
import java.util.Date;
/**
 *
 * @author Meltem Yanoglu
 */

public class Award {
    private int AwardId;
    private String Category;;
    private Date Year;
    private String genre;
 
    public Award(int awardId, String category, Date year, String genre) {
        AwardId = awardId;
        Category = category;
        Year = year;
        this.genre = genre;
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
   
    public String getGenre() {
        return genre;
    }


    public void setGenre(String genre) {
        this.genre = genre;
    }



}
   
