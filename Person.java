
public class Person {
    protected String id;
    protected String name;
    protected String gender;
    protected int age;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }

    public String getInfo() {
        return "ID: " + id + ", Name: " + name + ", Gender: " + gender + ", Age: " + age;
    }
}
