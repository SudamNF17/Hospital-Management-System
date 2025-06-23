package WardPackage;

public class WardModel {
	private int wardid;
	private String wardname;
	private String roomnumber;
	private String type;
	private String capacity;
	private String status;
	
	public WardModel(int wardid, String wardname, String roomnumber, String type, String capacity, String status) {
		this.wardid = wardid;
		this.wardname = wardname;
		this.roomnumber = roomnumber;
		this.type = type;
		this.capacity = capacity;
		this.status = status;
	}

	public int getWardid() {
		return wardid;
	}

	public void setWardid(int wardid) {
		this.wardid = wardid;
	}

	public String getWardname() {
		return wardname;
	}

	public void setWardname(String wardname) {
		this.wardname = wardname;
	}

	public String getRoomnumber() {
		return roomnumber;
	}

	public void setRoomnumber(String roomnumber) {
		this.roomnumber = roomnumber;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getCapacity() {
		return capacity;
	}

	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
	

}
