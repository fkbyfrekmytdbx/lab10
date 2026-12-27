import java.util.Vector;

public class ResearchAssociate extends Employee {
	private String _fieldOfStudy;
	public Vector<Institute> _unnamed_Institute_ = new Vector<Institute>();
	public Vector<Participation> _unnamed_Participation_ = new Vector<Participation>();

	public ResearchAssociate(int aSsNo, String aName, String aEmail, String aFieldOfStudy) {
		super(aSsNo, aName, aEmail);
		this._fieldOfStudy = aFieldOfStudy;
	}

	public String getFieldOfStudy() {
		return this._fieldOfStudy;
	}

	public void joinProject(Project aP, int aHours) {
		for (Participation x : this._unnamed_Participation_)
			if (x._unnamed_Project_ == aP) throw new IllegalStateException("Сотрудник уже в проекте");
		Participation part = new Participation(this, aP, aHours);
		this._unnamed_Participation_.add(part);
		aP.addParticipation(part);
	}
}
