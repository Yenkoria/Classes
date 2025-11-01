import java.util.Scanner;

public class Person {
    String name;
    int age;
    String profession;

    public void displayInfo(){
        System.out.println("Name: " + name
                +" ,Age: " + age
                + " ,Profession: " + profession);

    }

    public Person(String name, int age, String profession) {
        this.name = name;
        this.age = age;
        this.profession = profession;


    }

    public void setProfession(String profession) {
        this.profession = profession;

    }

    public static void main(String[] args) {
        Person person1 = new Person("John", 30, "Engineer");
        Person person2 = new Person("Mary", 25, "Teacher");
        Person person3 = new Person("Bob", 35, "Doctor");

        person1.displayInfo();
        person2.displayInfo();
        person3.displayInfo();

        System.out.println("Choose an employee to change the profession");
        Scanner scanner = new Scanner(System.in);
        int choose = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter the employee new profession:");
        String newProfession = scanner.nextLine();
        switch (choose) {
                case 1:
                person1.setProfession(newProfession);
                System.out.println("Updated info: ");
                person1.displayInfo();
                break;
                case 2:
                person2.setProfession(newProfession);
                System.out.println("Updated info: ");
                person2.displayInfo();
                break;
                case 3:
                person3.setProfession(newProfession);
                System.out.println("Updated info: ");
                person3.displayInfo();
                break;
                default:
                    System.out.println("Invalid choice");
        }

    }
}
