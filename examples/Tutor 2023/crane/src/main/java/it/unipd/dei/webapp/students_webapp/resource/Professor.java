package it.unipd.dei.webapp.students_webapp.resource;

import org.json.JSONObject;

public class Professor {

    private long id;
    private String badge;
    final String email;
    private String password;
    private String first_name;
    private String last_name;


    public Professor(Long id, String email, String password, String first_name, String last_name, String badge){
        this.id = id;
        this.email = email;
        this.password = password;
        this.first_name = first_name;
        this.last_name = last_name;
        this.badge = badge;

    }
    public Professor(String email,String password, String first_name, String last_name, String badge){
        this.email = email;
        this.password = password;
        this.first_name = first_name;
        this.last_name = last_name;
        this.badge = badge;

    }
    public Professor(String email, String password){
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return first_name;
    }

    public String getPassword() {
        return password;
    }

    public String getSurname() {
        return last_name;
    }



    public String getBadge() {
        return badge;
    }


    public JSONObject toJSON(){

        JSONObject uJson = new JSONObject();
        uJson.put("id", id);
        uJson.put("email", email);
        uJson.put("first_name", first_name);
        uJson.put("last_name", last_name);
        uJson.put("last_name", last_name);
        uJson.put("badge", badge);


        return uJson;
    }
}
