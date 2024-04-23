package it.unipd.dei.webapp.students_webapp.resource;

public class WorkIn {
	private long studentid;
	private String groupid;
	private String grcourseid;
	
	public long getStudentid() {
		return studentid;
	}
	
	public void setStudentid(long studentid) {
		this.studentid = studentid;
	}
	
	public String getGroupid() {
		return groupid;
	}
	
	public void setGroupid(String groupid) {
		this.groupid = groupid;
	}
	
	public String getGrcourseid() {
		return grcourseid;
	}
	
	public void setGrcourseid(String grcourseid) {
		this.grcourseid = grcourseid;
	}

	@Override
	public String toString() {
		return "WorkIn [studentid=" + studentid + ", groupid=" + groupid + ", grcourseid=" + grcourseid + "]";
	}
}
