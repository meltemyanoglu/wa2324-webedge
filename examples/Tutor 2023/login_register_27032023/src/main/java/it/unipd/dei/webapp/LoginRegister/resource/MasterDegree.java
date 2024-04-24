package it.unipd.dei.webapp.LoginRegister.resource;

public class MasterDegree {
	private final String id;
	private final String name;

	public MasterDegree(String id, String name){
		this.id = id;
		this.name = name;
	}


	public final String getId() {
		return id;
	}

	public final String getName() {
		return name;
	}
	


}
