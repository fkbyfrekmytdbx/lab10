import java.util.Vector;

public class Course {
	private int _id;
	private String _name;
	private float _weeklyHours;
	public Vector<Lecturer> _teaches = new Vector<Lecturer>();

	public Course(int aId, String aName, float aWeeklyHours) {
		this._id = aId;
		this._name = aName;
		this._weeklyHours = aWeeklyHours;
	}

	public int getId() {
		return this._id;
	}

	public String getInfo() {
		return "Course #" + _id + " \"" + _name + "\", " + _weeklyHours + " h/week";
	}
}
