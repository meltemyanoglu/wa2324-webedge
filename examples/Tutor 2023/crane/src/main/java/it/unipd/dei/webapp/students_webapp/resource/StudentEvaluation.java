package it.unipd.dei.webapp.students_webapp.resource;

import org.json.JSONObject;

public class StudentEvaluation {
    private long srcid;
    private long tgtid;
    private int score;
    private String comment;



    public StudentEvaluation(Long srcid,Long tgtid, int score, String comment){
        this.srcid = srcid;
        this.tgtid = tgtid;
        this.score = score;
        this.comment = comment;

    }
    public Long getSourceId() {
        return srcid;
    }

    public Long getTargetId() {
        return tgtid;
    }

    public int getScore() {
        return score;
    }

    public String getComment() {
        return comment;
    }

    public JSONObject toJSON() {
        JSONObject uJson = new JSONObject();
        uJson.put("srcid", srcid);
        uJson.put("tgtid", tgtid);
        uJson.put("score", score);
        uJson.put("comment", comment);


        return uJson;
    }
}
