import java.util.Vector;

public class Lecturer extends ResearchAssociate {
	public Vector<Course> _teaches = new Vector<Course>();

	public Lecturer(int aSsNo, String aName, String aEmail, String aFieldOfStudy) {
		super(aSsNo, aName, aEmail, aFieldOfStudy);
	}

	public void teach(Course aC) {
		if (this._teaches.contains(aC)) throw new IllegalStateException("Курс уже назначен");
		this._teaches.add(aC);
		aC._teaches.add(this);
	}
}
