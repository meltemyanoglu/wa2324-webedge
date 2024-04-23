package it.unipd.dei.webapp.students_webapp.resource;

public class MasterDegree {
	private String id;
	private String name;

	public MasterDegree(String id, String name){
		this.id = id;
		this.name = name;
	}


	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}
	

	@Override
	public String toString() {
		return "MasterDegree [id=" + id + ", name=" + name + "]";
	}
}
