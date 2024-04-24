package it.unipd.dei.webapp.students_webapp.resource;

import org.json.JSONObject;

public class Student {

    private long id;
    private Long courseID;
    private String masterID;
    private short cfu;
    private String badge;
    final String email;
    private String password;
    private String name;
    private String surname;
    private String notes;
    private String group;
    private float calibrated_score;
    private float homeworks_score;
    private float exam_score;
    private float final_score;


    public Student(Long id,String email, String password, String name, String surname, String badge, short cfu, String masterID,Long courseID, float calibrated_score, float homeworks_score, float exam_score,float final_score,String notes){
        this.id = id;
        this.email = email;
        this.password = password;
        this.name = name;
        this.surname = surname;
        this.badge = badge;
        this.cfu = cfu;
        this.masterID = masterID;
        this.courseID = courseID;
        this.calibrated_score = calibrated_score;
        this.homeworks_score = homeworks_score;
        this.exam_score = exam_score;
        this.final_score = final_score;
        this.notes = notes;
    }


    // used when the professor gets the list of students
    public Student(Long id,String email, String name, String surname, String badge, short cfu, String masterID,Long courseID, float calibrated_score, float homeworks_score, float exam_score,String notes,float final_score, String group){
        this.id = id;
        this.email = email;
        this.name = name;
        this.surname = surname;
        this.badge = badge;
        this.cfu = cfu;
        this.masterID = masterID;
        this.courseID = courseID;
        this.calibrated_score = calibrated_score;
        this.homeworks_score = homeworks_score;
        this.exam_score = exam_score;
        this.final_score = final_score;
        this.notes = notes;
        this.group = group;
    }

    // this is used to return a student after login
    public Student(Long id, String email,String badge, String password, String masterID,Long courseID,String name, String surname, float calibrated_score, float homeworks_score, float exam_score,float final_score){
        this.id = id;
        this.email = email;
        this.password = password;
        this.badge = badge;
        this.masterID = masterID;
        this.courseID = courseID;
        this.surname = surname;
        this.name = name;
        this.calibrated_score = calibrated_score;
        this.homeworks_score = homeworks_score;
        this.exam_score = exam_score;
        this.final_score = final_score;

    }

    // this is used to return a student after login
    public Student(Long id, String email,String badge, String password, String masterID,Long courseID,String name, String surname){
        this.id = id;
        this.email = email;
        this.password = password;
        this.badge = badge;
        this.masterID = masterID;
        this.courseID = courseID;
        this.surname = surname;
        this.name = name;

    }
    // this is used in registration
    public Student(String email,String badge, String password, String masterID,Long courseID,String name, String surname){
        this.email = email;
        this.password = password;
        this.badge = badge;
        this.masterID = masterID;
        this.courseID = courseID;
        this.surname = surname;
        this.name = name;
    }

    // this is used in login
    public Student(String email, String password, String masterID,Long courseID){
        this.email = email;
        this.password = password;
        this.masterID = masterID;
        this.courseID = courseID;
    }







    public String getEmail() {
        return email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getSurname() {
        return surname;
    }

    public String getMasterID() {
        return masterID;
    }

    public short getCFU() {
        return cfu;
    }

    public Long getCourseID() {
        return courseID;
    }

    public String getBadge() {
        return badge;
    }

    public float getCalibratedScore() {
        return calibrated_score;
    }

    public float getExamScore() {
        return exam_score;
    }

    public float getHomeworksScore() {
        return homeworks_score;
    }
    public float getFinalScore() {
        return final_score;
    }

    public String getNotes() {
        return notes;
    }
    public String getGroupName() {
        return group;
    }

    public JSONObject toJSON(){
        JSONObject uJson = new JSONObject();
        uJson.put("id", id);
        uJson.put("email", email);
        uJson.put("name", name);
        uJson.put("surname", surname);
        uJson.put("surname", surname);
        uJson.put("badge", badge);
        uJson.put("courseID", courseID);
        uJson.put("masterID", masterID);
        uJson.put("cfu", cfu);
        uJson.put("notes", notes);
        uJson.put("calibrated_score", calibrated_score);
        uJson.put("exam_score", exam_score);
        uJson.put("homeworks_score", homeworks_score);

        return uJson;
    }
}
