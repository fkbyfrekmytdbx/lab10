public class Participation {
	private int _hours;
	public ResearchAssociate _unnamed_ResearchAssociate_;
	public Project _unnamed_Project_;

	public Participation(ResearchAssociate aResearcher, Project aProject, int aHours) {
		this._unnamed_ResearchAssociate_ = aResearcher;
		this._unnamed_Project_ = aProject;
		this._hours = aHours;
	}

	public int getHours() {
		return this._hours;
	}
}
