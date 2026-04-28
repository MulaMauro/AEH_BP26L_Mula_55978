public class mySeventhApp {

    public static void main(String[] args) {

        Person person1 = new Person("King", "Smith", 20, "Warsaw, Poland", 2004);

        person1.introduceYourself();

        System.out.println("Age before growOld: " + person1.getAge());

        person1.growOld(10);

        System.out.println("Age after growOld(10): " + person1.getAge());

        person1.beYounger();

        System.out.println("Age after beYounger(): " + person1.getAge());

        person1.showFullInfo();
    }
}

class Person {

    private String firstName;
    private String lastName;
    private int age;
    private String address;
    private int yearOfBirth;

    public Person(String firstName, String lastName, int age, String address, int yearOfBirth) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.address = address;
        this.yearOfBirth = yearOfBirth;
    }

    public void introduceYourself() {
        System.out.println("Hello, my name is " + firstName + " " + lastName + ".");
    }

    public void growOld(int years) {
        age = age + years;
    }

    public void beYounger() {
        age = age - 1;
    }

    public int getAge() {
        return age;
    }

    public void showFullInfo() {
        System.out.println("Full name: " + firstName + " " + lastName);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
        System.out.println("Year of birth: " + yearOfBirth);
    }
}