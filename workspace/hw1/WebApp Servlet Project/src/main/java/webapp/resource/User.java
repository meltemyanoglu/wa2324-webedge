package webapp.resource;

/*
 *  This java class represents the data about a user.
 *  
 *  Author: Umut Berk Cakmakci
 *  
 */

public class User {
	
	// The username (identifier) of the user
	public final String username; 
	
	// The name of the user
	public final String name;
	
	// The surname of the user
	public final String surname;
	
	// The e-mail address of the user
	public final String email;
	
	// The password of the user
	public final String password;
	
	public User (final String username, String name, String surname, final String email, final String password) {
		this.username = username;
		this.name = name;
		this.surname = surname;
		this.email = email;
		this.password = password;
	}

	/**
	 * @return the username
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @return the surname
	 */
	public String getSurname() {
		return surname;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}
	

}
