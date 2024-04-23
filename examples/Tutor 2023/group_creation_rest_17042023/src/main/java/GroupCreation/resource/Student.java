package GroupCreation.resource;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import org.json.JSONObject;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;

public class Student extends AbstractResource{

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
    private String group = "";
    private float calibrated_score;
    private float homeworks_score;
    private float exam_score;
    private float final_score;

    // used when the professor gets the list of students
    public Student(Long id,String email, String name, String surname, String badge, short cfu, String masterID,Long courseID, String group){
        this.id = id;
        this.email = email;
        this.name = name;
        this.surname = surname;
        this.badge = badge;
        this.cfu = cfu;
        this.masterID = masterID;
        this.courseID = courseID;
        this.group = group;
    }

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
    public Student(String email,String badge, String password,
                   String masterID,Long courseID,String name, String surname){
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

    // this is used in rest
    public Student(String email,Long courseID){
        this.email = email;
        this.courseID = courseID;
    }





    public final String getEmail() {
        return email;
    }

    public final Long getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final String getPassword() {
        return password;
    }

    public final String getSurname() {
        return surname;
    }

    public final String getMasterID() {
        return masterID;
    }

    public final short getCFU() {
        return cfu;
    }

    public final Long getCourseID() {
        return courseID;
    }

    public final String getBadge() {
        return badge;
    }

    public final float getCalibratedScore() {
        return calibrated_score;
    }

    public final float getExamScore() {
        return exam_score;
    }

    public final float getHomeworksScore() {
        return homeworks_score;
    }
    public final float getFinalScore() {
        return final_score;
    }

    public final String getNotes() {
        return notes;
    }
    public final String getGroupName() {
        return group;
    }

    @Override
    protected void writeJSON(final OutputStream out) throws IOException {

        final JsonGenerator jg = JSON_FACTORY.createGenerator(out);

        jg.writeStartObject();

        jg.writeFieldName(String.valueOf(id));

        jg.writeStartObject();

        jg.writeStringField("name", name);

        jg.writeStringField("surname", surname);
        jg.writeStringField("email", email);
        jg.writeStringField("course", String.valueOf(courseID));
        jg.writeStringField("masterdegree", masterID);

        if (!Objects.equals(group, "")){
            jg.writeStringField("group", group);

        }

        jg.writeEndObject();

        jg.writeEndObject();

        jg.flush();
    }

    public static Student fromJSON(final InputStream in) throws IOException  {

        // the fields read from JSON
        long course = -1;
        String email = null;


        try {
            final JsonParser jp = JSON_FACTORY.createParser(in);

            // while we are not on the start of an element or the element is not
            // a token element, advance to the next element (if any)
            while (jp.getCurrentToken() != JsonToken.FIELD_NAME || !"student".equals(jp.getCurrentName())) {

                // there are no more events
                if (jp.nextToken() == null) {
                    LOGGER.error("No student object found in the stream.");
                    throw new EOFException("Unable to parse JSON: no student object found.");
                }
            }

            while (jp.nextToken() != JsonToken.END_OBJECT) {

                if (jp.getCurrentToken() == JsonToken.FIELD_NAME) {

                    switch (jp.getCurrentName()) {
                        case "course":
                            jp.nextToken();
                            course = jp.getLongValue();
                            break;
                        case "email":
                            jp.nextToken();
                            email = jp.getText();
                            break;

                    }
                }
            }
        } catch(IOException e) {
            LOGGER.error("Unable to parse an Employee object from JSON.", e);
            throw e;
        }

        return new Student(email,course);
    }
}
