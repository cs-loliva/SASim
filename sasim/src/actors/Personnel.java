package actors;

public abstract class Personnel extends Person {
    protected String position;

    protected Personnel(String name, String id, String position) {
        super(name, id);
        this.position = position;
    }
    public String getPosition() {
        return position;
    }
}
