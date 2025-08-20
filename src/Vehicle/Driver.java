package Vehicle;

public class Driver {
    private String name;
    private int age;
    private int drivingExp;

    public Driver(String name, int age, int drivingExp) {
        this.name = name;
        this.age = age;
        this.drivingExp = drivingExp;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getDrivingExp() {
        return drivingExp;
    }

    public void setDrivingExp(int drivingExp) {
        this.drivingExp = drivingExp;
    }

    @Override
    public String toString() {
        return "Driver{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", drivingExp=" + drivingExp +
                '}';
    }
}
