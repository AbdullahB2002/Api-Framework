package api.payload;

public class UserPayload {
	private String name;
	private String job;
//	constructor
	public UserPayload(String name,String job) {
		this.name=name;
		this.job=job;
	}
//	Getters
	public String getName() {
		return name;
	}
	public String getJob() {
		return job;
	}
//	Setters
	public void setname(String name) {
		this.name=name;	
	}
	public void setjob(String job) {
		this.job=job;	
	}

}
