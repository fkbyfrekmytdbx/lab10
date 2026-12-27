import java.util.Vector;

public class Institute {
	private String _name;
	private String _address;
	public Faculty _unnamed_Faculty_;
	public Vector<ResearchAssociate> _unnamed_ResearchAssociate_ = new Vector<ResearchAssociate>();

	public Institute(String aName, String aAddress) {
		this._name = aName;
		this._address = aAddress;
	}

	public String getName() {
		return this._name;
	}

	public String getAddress() {
		return this._address;
	}

	public void addResearcher(ResearchAssociate aR) {
		if (this._unnamed_ResearchAssociate_.contains(aR)) throw new IllegalStateException("Сотрудник уже прикреплён");
		this._unnamed_ResearchAssociate_.add(aR);
		aR._unnamed_Institute_.add(this);
	}
}
