import java.util.Vector;

public class Faculty {
	private String _name;
	public University _unnamed_University_;
	public Employee _dean;
	public Vector<Institute> _unnamed_Institute_ = new Vector<Institute>();

	public Faculty(String aName) {
		this._name = aName;
	}

	public String getName() {
		return this._name;
	}

	public void addInstitute(Institute aI) {
		this._unnamed_Institute_.add(aI);
		aI._unnamed_Faculty_ = this;
	}

	public void setDean(Employee aE) {
		if (aE._leads != null && aE._leads != this)
			throw new IllegalStateException("Сотрудник уже декан другого факультета");
		if (this._dean != null) this._dean._leads = null;
		this._dean = aE;
		aE._leads = this;
	}

	public Employee getDean() {
		return this._dean;
	}
}
