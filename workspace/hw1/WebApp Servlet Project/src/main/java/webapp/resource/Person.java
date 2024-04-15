/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package webapp.resource;
import java.sql.Date;

/**
 *
 * @author Vladislav Tikhonov
 */
public class Person {
    //The name of the person.
    private final String name;
    
    //The surname of the person.
    private final String surname;
    
    //The gender of the person.
    private final String gender;
    
    //The role of the person.
    private final Role role;
    
    //The birthplace of the person.
    private final String birthplace;
    
    //The birthdate of the person;
    private final Date birthdate;
    
    public Person(final String name, final String surname, final String gender, final Role role, final String birthplace, final Date birthdate) {
        this.name = name;
        this.surname = surname;
        this.gender = gender;
        this.role = role;
        this.birthplace = birthplace;
        this.birthdate = birthdate;
    }
    
    public final String getName(){
        return name;
    }
    
    //The surname of the person.
    public final String getSurname(){
        return surname;
    }
    
    //The gender of the person.
    public final String getGender(){
        return gender;
    }
    
    //The role of the person.
    public final Role getRole(){
        return role;
    }
    
    public final String getRoleString(){
        return role.name();
    }
    
    //The birthplace of the person.
    public final String getBirthplace(){
        return birthplace;
    }
    
    //The birthdate of the person;
    public final Date getBirthdate(){
        return birthdate;
    }
}
