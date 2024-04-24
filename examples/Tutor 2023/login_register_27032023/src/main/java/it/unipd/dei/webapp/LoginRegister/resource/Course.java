package it.unipd.dei.webapp.LoginRegister.resource;

public class Course {
	private final Long id;
	private final String name;
	private String regDeadline;
	private String groupDeadline;
	private String assessDeadline;
	private String academicyear;

	public Course(Long id, String name, String groupDeadline, String regDeadline, String assessDeadline){
		this.id = id;
		this.name = name;
		this.groupDeadline = groupDeadline;
		this.regDeadline = regDeadline;
		this.assessDeadline = assessDeadline;
	}
	public Course(Long id, String name,String academicYear){
		this.id = id;
		this.name = name;
		this.academicyear = academicYear;
	}
	public Course(Long id, String name){
		this.id = id;
		this.name = name;
	}
	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getGroupDeadline() {
		return groupDeadline;
	}

	public String getRegDeadline() {
		return regDeadline;
	}

	public String getAssessDeadline() {
		return assessDeadline;
	}

	public String getAcademicYear() {
		return academicyear;
	}

	public String getAcademicyearFormatted(){

		// format the interval to correctly display only the two years involved
		String academicYear = academicyear.substring(1, academicyear.length()-1);

		String[] academicYears = academicYear.split(",");
		academicYears[0] = academicYears[0].substring(0,4);
		academicYears[1] = academicYears[1].substring(0,4);
		String academicYearStr = String.join("/",academicYears);
		return academicYearStr;
	}



//	@Override
//	public String toString() {
//		return "Corso [id=" + id + ", name=" + name + ", RegDeadline=" + RegDeadline + ", GroupDeadline="
//				+ GroupDeadline + ", AssessDeadline=" + AssessDeadline + ", AnnoAccademico=" + AnnoAccademico
//				+ ", attivo=" + attivo + "]";
//	}
}
