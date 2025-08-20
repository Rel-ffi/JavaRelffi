import User.Car;
import User.GENDER;
import User.Skill;
import User.User;
import Vehicle.Driver;
import Vehicle.Vehicle;
import ZooClub.Person;
import ZooClub.Pet;
import ZooClub.ZooClub;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Predicate;


public class Main {
    public static void main(String[] args) {

        ArrayList<User> users = new ArrayList<>();
        ArrayList<Skill> userSkill = new ArrayList<>();
        userSkill.add(new Skill("java", 10));
        userSkill.add(new Skill("js", 10));
        userSkill.add(new Skill("c++", 10));
        ArrayList<Skill> user2Skill = new ArrayList<>();
        user2Skill.add(new Skill("java", 10));
        user2Skill.add(new Skill("js", 10));
        ArrayList<Skill> user3Skill = new ArrayList<>();
        user3Skill.add(new Skill("java", 10));
        user3Skill.add(new Skill("js", 10));
        user3Skill.add(new Skill("c++", 10));
        user3Skill.add(new Skill("c#", 10));
        user3Skill.add(new Skill("python", 10));
        users.add(new User(
                1,
                "vasya",
                "pumpkin",
                "asd@asd.com",
                31,
                GENDER.MALE,
                userSkill,
                new Car("toyota", 2021, 250)
                ));
        users.add(new User(
                2,
                "petyaa",
                "potato",
                "qwe@qwe.com",
                29,
                GENDER.MALE,
                user2Skill,
                new Car("toyota", 2021, 250)
        ));
        System.out.println("asc age");
        users.sort((Comparator<User>) (o1, o2) -> o1.getAge() - o2.getAge());
        users.forEach((Consumer<User>) System.out::println);
        System.out.println("desc age");
        users.sort((Comparator<User>) (o1, o2) -> o2.getAge() - o1.getAge());
        users.forEach((Consumer<User>) System.out::println);
        System.out.println("-----------------");
        System.out.println("asc name");
        users.sort((Comparator<User>) (o1, o2) -> o1.getName().length() - o2.getName().length());
        users.forEach((Consumer<User>) System.out::println);
        System.out.println("desc name");
        users.sort((Comparator<User>) (o1, o2) -> o2.getName().length() - o1.getName().length());
        users.forEach((Consumer<User>) System.out::println);

        ArrayList<String> strings = new ArrayList<>();
        strings.add("asdss");
        strings.add("qsd");
        strings.add("bsdbb");
        strings.add("hsd");
        strings.add("wsddd");
        strings.add("jsdbb");
        strings.add("esdee");
        strings.add("lsd");
        strings.add("usd");
        strings.add("osdhh");
        strings.add("psd");
        strings.add("zsd");
        strings.add("xsd");
        strings.add("csd");
        strings.add("nsd");
        strings.add("dsd");
        strings.add("tsd");

        strings.sort((o1, o2) -> o1.charAt(0) - o2.charAt(0));
        System.out.println(strings);

        List<String> listOfStringsSorted = strings.stream().filter(s -> s.length() <= 4).toList();
        System.out.println(listOfStringsSorted);

        HashSet<User> usersHashSet = new HashSet<>();
        usersHashSet.add(new User(
                1,
                "vasya",
                "pumpkin",
                "asd@asd.com",
                31,
                GENDER.MALE,
                userSkill,
                new Car("toyota", 2021, 250)
        ));
        usersHashSet.add(new User(
                2,
                "petyaa",
                "potato",
                "qwe@qwe.com",
                29,
                GENDER.MALE,
                userSkill,
                new Car("BMW", 2009, 200)
        ));
        usersHashSet.add(new User(
                3,
                "masha",
                "cherry",
                "zxc@zxc.com",
                19,
                GENDER.FEMALE,
                user2Skill,
                new Car("mazda", 1998, 195)
        ));
        usersHashSet.add(new User(
                4,
                "andrew",
                "pineapple",
                "qrt@qrt.com",
                22,
                GENDER.MALE,
                user3Skill,
                new Car("mazda", 1998, 195)
        ));
        usersHashSet.add(new User(
                5,
                "anna",
                "strawberry",
                "cvb@cvb.com",
                24,
                GENDER.FEMALE,
                user2Skill,
                new Car("tesla", 2016, 282)
        ));
        usersHashSet.add(new User(
                6,
                "lana",
                "lemon",
                "sdf@sdf.com",
                18,
                GENDER.FEMALE,
                user2Skill,
                new Car("tesla", 2019, 285)
        ));
        usersHashSet.add(new User(
                7,
                "tolya",
                "cucumber",
                "ghj@ghj.com",
                31,
                GENDER.MALE,
                userSkill,
                new Car("toyota", 2001, 210)
        ));
        usersHashSet.add(new User(
                8,
                "endy",
                "apple",
                "jkl@jkl.com",
                32,
                GENDER.MALE,
                userSkill,
                new Car("toyota", 2004, 220)
        ));
        usersHashSet.add(new User(
                8,
                "mita",
                "tomato",
                "uio@uio.com",
                27,
                GENDER.FEMALE,
                user3Skill,
                new Car("toyota", 2009, 240)
        ));
        usersHashSet.add(new User(
                9,
                "kira",
                "berry",
                "bnm@bnm.com",
                18,
                GENDER.FEMALE,
                user2Skill,
                new Car("tesla", 2013, 210)
        ));
        usersHashSet.add(new User(
                10,
                "oleg",
                "oleg12345",
                "kla@kla.com",
                18,
                GENDER.FEMALE,
                user2Skill,
                new Car("bmw", 2013, 260)
        ));
        usersHashSet.removeIf((Predicate<User>) user -> user.getGender() == GENDER.MALE);
        System.out.println(usersHashSet);

        TreeSet<User> usersTreeSet = new TreeSet<>(Comparator.comparingInt((User u) -> u.getSkills().size())/* if need non-unique*/ /* .thenComparingInt(User::getId)*/);
        usersTreeSet.add(new User(
                1,
                "vasya",
                "pumpkin",
                "asd@asd.com",
                31,
                GENDER.MALE,
                userSkill,
                new Car("toyota", 2021, 250)
        ));
        usersTreeSet.add(new User(
                2,
                "petyaa",
                "potato",
                "qwe@qwe.com",
                29,
                GENDER.MALE,
                userSkill,
                new Car("BMW", 2009, 200)
        ));
        usersTreeSet.add(new User(
                3,
                "masha",
                "cherry",
                "zxc@zxc.com",
                19,
                GENDER.FEMALE,
                user2Skill,
                new Car("mazda", 1998, 195)
        ));
        usersTreeSet.add(new User(
                4,
                "andrew",
                "pineapple",
                "qrt@qrt.com",
                22,
                GENDER.MALE,
                user3Skill,
                new Car("mazda", 1998, 195)
        ));
        usersTreeSet.add(new User(
                5,
                "anna",
                "strawberry",
                "cvb@cvb.com",
                24,
                GENDER.FEMALE,
                user2Skill,
                new Car("tesla", 2016, 282)
        ));
        usersTreeSet.add(new User(
                6,
                "lana",
                "lemon",
                "sdf@sdf.com",
                18,
                GENDER.FEMALE,
                user2Skill,
                new Car("tesla", 2019, 285)
        ));
        usersTreeSet.add(new User(
                7,
                "tolya",
                "cucumber",
                "ghj@ghj.com",
                31,
                GENDER.MALE,
                userSkill,
                new Car("toyota", 2001, 210)
        ));
        usersTreeSet.add(new User(
                8,
                "endy",
                "apple",
                "jkl@jkl.com",
                32,
                GENDER.MALE,
                userSkill,
                new Car("toyota", 2004, 220)
        ));
        usersTreeSet.add(new User(
                8,
                "mita",
                "tomato",
                "uio@uio.com",
                27,
                GENDER.FEMALE,
                user3Skill,
                new Car("toyota", 2009, 240)
        ));
        usersTreeSet.add(new User(
                9,
                "kira",
                "berry",
                "bnm@bnm.com",
                18,
                GENDER.FEMALE,
                user2Skill,
                new Car("tesla", 2013, 210)
        ));
        usersTreeSet.add(new User(
                10,
                "oleg",
                "oleg12345",
                "kla@kla.com",
                18,
                GENDER.FEMALE,
                user2Skill,
                new Car("bmw", 2013, 260)
        ));
        usersTreeSet.forEach(u ->
                System.out.println(u.getName() + " -> skills: " + u.getSkills().size())
        );


        ZooClub zooClub = new ZooClub();
        Person person1 = new Person(1, "Masha");
        Person person2 = new Person(2, "Petya");
        Pet pet1 = new Pet(1,"Bobik");
        Pet pet2 = new Pet(2,"Vobik");
        Pet pet3 = new Pet(3,"Mobik");
        Pet pet4 = new Pet(4,"Jobik");
        Pet pet5 = new Pet(5,"Lobik");

        zooClub.addMember(person1);
        zooClub.addMember(person2);

        zooClub.addPetToMember(person1 ,pet1);
        zooClub.addPetToMember(person1 ,pet2);
        zooClub.addPetToMember(person2 ,pet3);
        zooClub.addPetToMember(person2 ,pet4);
        zooClub.addPetToMember(person2 ,pet5);

        zooClub.removePetFromPerson(person2, pet5);

        zooClub.removePerson(person1);

        zooClub.removePetFromAll(pet4);

        zooClub.printlnClub();

        ArrayList<Integer> integers = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i <= 20; i++) {
            integers.add(random.nextInt(100));
        }
        System.out.println(integers);
        System.out.println(integers.stream().sorted().toList());
        System.out.println(integers.stream().filter(integer -> integer % 3 == 0).toList());
        System.out.println(integers.stream().filter(integer -> integer % 10 == 0).toList());
//        integers.forEach(integer -> {
//            /* integer future logic */
//        });
        System.out.println(integers.stream().map(integer -> integer * 3).toList());


        ArrayList<Vehicle> cars = new ArrayList<>();
        cars.add(new Vehicle("bmw",250.4,new Driver("vasya",21,2), 2000));
        cars.add(new Vehicle("mazda",230.2,new Driver("petya",26,4), 1000));
        cars.add(new Vehicle("toyota",260.7,new Driver("kolya",29,7), 2013));
        cars.add(new Vehicle("tesla",280.9,new Driver("nastya",26,3), 3213));
        cars.add(new Vehicle("Bmw",230.4,new Driver("mita",30,8), 7546));
        cars.add(new Vehicle("toyota",210.2,new Driver("alya",26,4), 3165));
        cars.add(new Vehicle("tesla",270.1,new Driver("masha",26,6), 1231));
        cars.add(new Vehicle("tesla",220.3,new Driver("anna",21,2), 1002));
        System.out.println(cars);

        cars.stream()
                .limit(cars.size() / 2)
                .forEach(vehicle -> vehicle.setPower(vehicle.getPower() * 1.1));
        System.out.println(cars);

        cars.stream().forEach( vehicle -> {
            if (vehicle.getDriver().getDrivingExp() < 5 && vehicle.getDriver().getAge() > 25) {
                int drivingExp = vehicle.getDriver().getDrivingExp();
                vehicle.getDriver().setDrivingExp(drivingExp + 1);
            }
        });
        System.out.println(cars);


        int totalPrice = cars.stream()
                .mapToInt(Vehicle::getPrice)
                .sum();

        System.out.println("Sum: " + totalPrice);






    }
}