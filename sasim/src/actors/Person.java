package actors;

/**
 * Base class for students and staff. ABSTRACT: nobody is "just a Person".
 * Fields are protected so subclasses can use them directly.
 * Argument order everywhere in the project: (id, name).
 */
public abstract class Person {
    protected final String id;
    protected final String name;

    protected Person(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
}
