import java.util.Date;
import java.util.Vector;

public class Project {
	private String _name;
	private Date _startDate;
	private Date _endDate;
	public Vector<Participation> _unnamed_Participation_ = new Vector<Participation>();

	public Project(String aName, Date aStartDate, Date aEndDate) {
		this._name = aName;
		this._startDate = aStartDate;
		this._endDate = aEndDate;
	}

	public String getName() {
		return this._name;
	}

	public Date getStartDate() {
		return this._startDate;
	}

	public Date getEndDate() {
		return this._endDate;
	}

	public void addParticipation(Participation aP) {
		this._unnamed_Participation_.add(aP);
	}
}
