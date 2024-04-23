/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package webapp.DAO;
import webapp.DAO.AbstractDAO;
import webapp.resource.Person;
import webapp.resource.Role;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

/**
 *
 * @author Vladislav Tikhonov
 */
public class GetPersonByNameSurnameIdDAO extends AbstractDAO<Person> {
    
    private static final String STATEMENT = 
                "SELECT name, surname, shortBio, birthplace, birthdate, photo, photoMediaType, role "
            + "FROM Person WHERE personid = ? AND name = ? AND surname = ?";
    
    private final int id;
    private final String name;
    private final String surname;
    
    public GetPersonByNameSurnameIdDAO(final Connection con, final int id,
            final String name, final String surname) {
		super(con);
	    this.id = id;
            this.name = name;
            this.surname = surname;
	}
    
    @Override
	public final void doAccess() throws SQLException {

		PreparedStatement pstmt = null;
		ResultSet rs = null;

		// the results of the search
		Person person = null;

		try {
			pstmt = con.prepareStatement(STATEMENT);
			pstmt.setInt(1, id);
                        pstmt.setString(2, name);
                        pstmt.setString(3, surname);

			rs = pstmt.executeQuery();
                        
                        if (rs.next()){

                            person = new Person(rs.getString("name"), 
                                rs.getString("surname"), 
                                rs.getString("shortBio"), 
                                rs.getString("birthplace"), 
                                rs.getDate("birthdate"), 
                                rs.getBytes("photo"), 
                                rs.getString("photoMediaType"),
				Role.valueOf(rs.getString("role")));
                            person.setId(id);
                        }

			LOGGER.info("Person with parameters: %d successfully listed.", id, name, surname);
		} finally {
			if (rs != null) {
				rs.close();
			}

			if (pstmt != null) {
				pstmt.close();
			}

		}

		this.outputParam = person;
	}
}
