import java.util.*;

abstract class Student {
    private int rollNumber;
    private String name;
    private int semester;

    final int MAX_SEMESTER = 8;

    static String universityName;

    static {
        universityName = "Lovely Professional University";
    }

    Student(int rollNumber, String name, int semester) {
        this.rollNumber = rollNumber;
        this.name = name;
        setSem(semester);
    }

    // Encapsulation: getters & setter
    public int getRoll() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public int getSem() {
        return semester;
    }

    public void setSem(int semester) {
        if (semester > 0 && semester <= MAX_SEMESTER) {
            this.semester = semester;
        } else {
            System.out.println("Invalid Semester Value!");
        }
    }

    // Abstraction
    abstract double calculateGrade();

    void displayDetails() {
        System.out.println("Roll No: " + getRoll());
        System.out.println("Name: " + getName());
        System.out.println("Semester: " + getSem());
        System.out.println("Grade: " + calculateGrade());
    }

    static void displayUniversityName() {
        System.out.println("University: " + universityName);
    }

    // final method
    final void showRules() {
        System.out.println("Rules:");
        System.out.println("1) Semester cannot exceed " + MAX_SEMESTER);
        System.out.println("2) Follow university guidelines");
    }
}

// Inheritance + Method Overriding
class EngineeringStudent extends Student {
    private int internalMarks;
    private int externalMarks;

    EngineeringStudent(int roll, String name, int sem, int internal, int external) {
        super(roll, name, sem);
        this.internalMarks = internal;
        this.externalMarks = external;
    }

    @Override
    double calculateGrade() {
        double total = internalMarks * 0.4 + externalMarks * 0.6;
        if (total >= 85) return 9.0;
        else if (total >= 75) return 8.0;
        else if (total >= 55) return 7.0;
        else return 5.0;
    }
}

class MedicalStudent extends Student {
    private int internalMarks;
    private int externalMarks;

    MedicalStudent(int roll, String name, int sem, int internal, int external) {
        super(roll, name, sem);
        this.internalMarks = internal;
        this.externalMarks = external;
    }

    @Override
    double calculateGrade() {
        double total = internalMarks * 0.4 + externalMarks * 0.6;
        if (total >= 95) return 9.0;
        else if (total >= 75) return 8.0;
        else if (total >= 65) return 7.0;
        else return 5.0;
    }
}

// Interfaces
interface SportsParticipant {
    void playSport();
}

interface CulturalParticipant {
    void performActivity();
}

// Multiple Inheritance using Interfaces
class AllRounderStudent extends Student implements SportsParticipant, CulturalParticipant {

    AllRounderStudent(int roll, String name, int sem) {
        super(roll, name, sem);
    }

    @Override
    double calculateGrade() {
        return 8.8;
    }

    @Override
    public void playSport() {
        System.out.println("Plays university-level sports");
    }

    @Override
    public void performActivity() {
        System.out.println("Performs cultural activities");
    }
}

// Main class (file name must match this)
public class Assignment2 {
    public static void main(String[] args) {

        // Polymorphism & Late Binding
        Student s1 = new EngineeringStudent(101, "Nitin Kumar", 6, 80, 85);
        Student s2 = new MedicalStudent(102, "Riya", 6, 88, 90);
        Student s3 = new AllRounderStudent(103, "Neha", 4);

        s1.displayDetails();
        System.out.println();

        s2.displayDetails();
        System.out.println();

        s3.displayDetails();
        System.out.println();

        // Interface polymorphism
        SportsParticipant sp = new AllRounderStudent(104, "Rahul", 3);
        sp.playSport();

        System.out.println();
        Student.displayUniversityName();
        s1.showRules();
    }

 
    
}
