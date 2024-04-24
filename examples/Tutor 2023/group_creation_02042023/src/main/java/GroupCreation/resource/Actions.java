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

	private Actions() {
		throw new AssertionError(String.format("No instances of %s allowed.", Actions.class.getName()));
	}
}