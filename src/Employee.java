public abstract class Employee {
	private int _ssNo;
	private String _name;
	private String _email;
	public Faculty _leads;

	public Employee(int aSsNo, String aName, String aEmail) {
		this._ssNo = aSsNo;
		this._name = aName;
		this._email = aEmail;
	}

	public int getSsNo() {
		return this._ssNo;
	}

	public String getName() {
		return this._name;
	}

	public String getEmail() {
		return this._email;
	}
}
