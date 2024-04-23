package GroupCreation.resource;


/**
 * Contains constants for the actions performed by the application.
 *
 * @author Nicola Ferro
 * @version 1.00
 * @since 1.00
 */
public final class Actions {

	public static final String STATEMENT_GROUP_CREATION = "STATEMENT_GROUP_CREATION";

	public static final String STATEMENT_MEMBER_ADD = "STATEMENT_MEMBER_ADD";

	public static final String STATEMENT_GROUP_MEMBERS = "STATEMENT_GROUP_MEMBERS";
	public static final String STATEMENT_STUDENTS_COURSE = "STATEMENT_STUDENTS_COURSE";
	public static final String STATEMENT_GROUP_INFO = "STATEMENT_GROUP_INFO";
	public static final String STATEMENT_LOAD_LOGO = "STATEMENT_LOAD_LOGO";
	public static final String LIST_STUDENTS = "LIST_STUDENTS";
	public static final String GET_STUDENT_BY_ID = "GET_STUDENT_BY_ID";
	public static final String GET_STUDENTS_BY_COURSEID = "GET_STUDENTS_BY_COURSEID";
	public static final String GET_STUDENTS_BY_GROUP = "GET_STUDENTS_BY_GROUP";
	public static final String ADD_STUDENT_TO_GROUP = "ADD_STUDENT_TO_GROUP";
	public static final String DELETE_STUDENT_FROM_GROUP = "DELETE_STUDENT_FROM_GROUP";
	public static final String GET_STUDENT = "GET_STUDENT";

	private Actions() {
		throw new AssertionError(String.format("No instances of %s allowed.", Actions.class.getName()));
	}
}