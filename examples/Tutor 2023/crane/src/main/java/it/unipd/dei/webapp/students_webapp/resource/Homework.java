package it.unipd.dei.webapp.students_webapp.resource;

import org.json.JSONObject;

import java.util.Date;

public class Homework {
    private Long id;
    private String type;
    private String groupname;
    private Long courseId;
    private boolean published;
    private float score;
    private String comment;
    private Date evaluationDate;
    private Long profId;


    // this is used to return a student after login
    public Homework(Long id,Long profId, String groupname,Long courseId, boolean published, String type, String comment, float score, Date evaluationDate ){
        this.id = id;
        this.type = type;
        this.groupname = groupname;
        this.courseId = courseId;
        this.published = published;
        this.score = score;
        this.comment = comment;
        this.evaluationDate = evaluationDate;
        this.profId = profId;

    }

    public Long getId() {
        return id;
    }
    public Long getprofId() {
        return profId;
    }
    public String getType() {
        return type;
    }
    public String getComment() {
        return comment;
    }
    public String getGroupName() {
        return groupname;
    }
    public boolean getPublished() {
        return published;
    }
    public float getScore() {
        return score;
    }
    public Long getCourseId() {
        return courseId;
    }
    public Long getProfId() {
        return profId;
    }
    public Date getEvalutationDate() {
        return evaluationDate;
    }









    public JSONObject toJSON(){
        JSONObject uJson = new JSONObject();
        uJson.put("type", type);
        uJson.put("comment", comment);
        uJson.put("groupname", groupname);
        uJson.put("score", score);
        uJson.put("course", courseId);
        return uJson;
    }
}
