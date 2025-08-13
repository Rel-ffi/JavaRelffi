package Hw1;

public class Dog {
    private String name;
    private String breed;
    private void bark() {
        System.out.println(name + " Barking");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }

//    @Override
//    public String toString() {
//        return "Dog{" +
//                "name='" + name + '\'' +
//                ", breed='" + breed + '\'' +
//                '}';
//    }
}
