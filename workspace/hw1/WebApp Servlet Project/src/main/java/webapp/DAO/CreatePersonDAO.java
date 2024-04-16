/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package webapp.DAO;
import it.unipd.dei.webapp.database.AbstractDAO;
import webapp.resource.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
/**
 *
 * @author Vladislav Tikhonov
 */
public class CreatePersonDAO extends AbstractDAO {
    
    private static final String STATEMENT = 
            "INSERT INTO movie.Person (name, surname, gender, role, birthplace, birthdate, photo, photoMediaType) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    
    private final Person person;
    
    public CreatePersonDAO(final Connection con, final Person person) {
        super(con);

        if (person == null) {
            LOGGER.error("The person cannot be null.");
            throw new NullPointerException("The person cannot be null.");
        }

        this.person = person;
    }
    
    @Override
    protected final void doAccess() throws SQLException {

        PreparedStatement pstmt = null;

        try {
            pstmt = con.prepareStatement(STATEMENT);
            pstmt.setString(1, person.getName());
            pstmt.setString(2, person.getSurname());
            pstmt.setString(3, person.getGender());
            pstmt.setString(4, person.getRoleString());
            pstmt.setString(5, person.getBirthplace());
            pstmt.setDate(6, person.getBirthdate());
            pstmt.setBytes(7, person.getPhoto());
            pstmt.setString(8, person.getPhotoMediaType());

            pstmt.execute();

            LOGGER.info("Person %d successfully stored in the database.", person.getName(), person.getSurname());
        } finally {
            if (pstmt != null) {
                pstmt.close();
            }
        }

    }
    
}
