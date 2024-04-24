package it.unipd.dei.webapp.students_webapp.resource;

import org.json.JSONObject;

public class Group {
    private String id;
    private Long courseID;
    private String name;
    private String description;


    // this is used to return a student after login
    public Group(Long courseID, String name, String description){
        this.courseID = courseID;
        this.name = name;
        this.description = description;
    }









//    public String getId() {
//        return id;
//    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Long getCourseID() {
        return courseID;
    }




    public JSONObject toJSON(){
        JSONObject uJson = new JSONObject();
        uJson.put("name", name);
        uJson.put("description", description);
        uJson.put("courseID", courseID);
        return uJson;
    }
}
