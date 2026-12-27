import java.util.Vector;

public class University {
	private int _numberOfEmployees;
	public Vector<Faculty> _unnamed_Faculty_ = new Vector<Faculty>();

	public void addFaculty(Faculty aF) {
		this._unnamed_Faculty_.add(aF);
		aF._unnamed_University_ = this;
	}

	public void addEmployee(Employee aE) {
		this._numberOfEmployees++;
	}

	public int getNumberOfEmployees() {
		return this._numberOfEmployees;
	}
}
