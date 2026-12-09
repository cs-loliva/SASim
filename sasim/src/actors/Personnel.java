package actors;

/** Groups university staff under Person. Parent of CAAOStaff and OfficeHead. */
public abstract class Personnel extends Person {
    protected final String position;

    protected Personnel(String id, String name, String position) {
        super(id, name);
        this.position = position;
    }

    public String getPosition() { return position; }
}
