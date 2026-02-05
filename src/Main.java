import java.io.*;
import java.util.*;

interface Manageable {
    void displayInfo();
}

class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Patient extends Person implements Manageable {
    private String patientId;
    private String disease;

    public Patient(String patientId, String name, int age, String disease) {
        super(name, age);
        this.patientId = patientId;
        this.disease = disease;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
    }

    public String getData() {
        return patientId + "," + name + "," + age + "," + disease;
    }

    public String getData(String prefix) {
        return prefix + ":" + getData();
    }
}

class Doctor extends Person implements Manageable {
    private String specialization;

    public Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }

    @Override
    public void displayInfo() {
        System.out.println("Doctor: " + name + ", " + specialization);
    }
}

class FileHandler {
    private static final String FILE_NAME = "patients.txt";

    public static void savePatient(String data) {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            fw.write(data + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("File error");
        }
    }

    public static void readPatients() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("No records found");
        }
    }
}

class AutoSaveThread extends Thread {
    public void run() {
        try {
            while (true) {
                Thread.sleep(10000);
                System.out.println("Auto save running...");
            }
        } catch (InterruptedException e) {
            System.out.println("Thread stopped");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AutoSaveThread t = new AutoSaveThread();
        t.start();

        while (true) {
            try {
                System.out.println("\n1. Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.print("Patient ID: ");
                    String id = sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Disease: ");
                    String disease = sc.nextLine();

                    Patient p = new Patient(id, name, age, disease);
                    p.displayInfo();
                    FileHandler.savePatient(p.getData("Patient"));
                    System.out.println("Patient saved");

                } else if (choice == 2) {
                    FileHandler.readPatients();

                } else if (choice == 3) {
                    System.exit(0);

                } else {
                    System.out.println("Invalid choice");
                }

            } catch (Exception e) {
                System.out.println("Invalid input");
                sc.nextLine();
            }
        }
    }
}
