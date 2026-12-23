package JavaBinaryIoLab;
import java.io.*;


class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private double score;

    public Student(String name, double score) {
        this.name = name;
        this.score = score;
    }

    public String getName()  { return name; }
    public double getScore() { return score; }

    @Override
    public String toString() {
        return "Student{name='" + name + "', score=" + score + "}";
    }
}

public class JavaBinaryIoLab {

    static final String DATA_FILE = "students.dat";
    static final String OBJ_FILE  = "students_obj.dat";
    static final String BUF_FILE  = "students_buffered.dat";

    static final String[] NAMES  = {"Ahmed", "Sara", "Omar"};
    static final double[] SCORES = {85.5, 92.0, 78.25};

    static void task1WriteData() throws IOException {
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(DATA_FILE))) {
            for (int i = 0; i < NAMES.length; i++) {
                out.writeUTF(NAMES[i]);   
                out.writeDouble(SCORES[i]); 
            }
        }
        System.out.println("Task 1: data saved to " + DATA_FILE);
    }

    static void task2ReadData() throws IOException {
        System.out.println("\nTask 2: reading data from " + DATA_FILE);
        try (DataInputStream in = new DataInputStream(new FileInputStream(DATA_FILE))) {
            for (int i = 0; i < NAMES.length; i++) {
                String name  = in.readUTF();     // نفس ترتيب الكتابة
                double score = in.readDouble();
                System.out.println("Name: " + name + " | Score: " + score);
            }
        }
    }

    static void task3Objects() throws IOException, ClassNotFoundException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(OBJ_FILE))) {
            for (int i = 0; i < NAMES.length; i++) {
                out.writeObject(new Student(NAMES[i], SCORES[i]));
            }
        }
        System.out.println("\nTask 3: reading objects from " + OBJ_FILE);
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(OBJ_FILE))) {
            for (int i = 0; i < NAMES.length; i++) {
                Student s = (Student) in.readObject();
                System.out.println(s);
            }
        }
    }

    
    static void challengeBuffered() throws IOException {
        try (DataOutputStream out = new DataOutputStream(
                new BufferedOutputStream(new FileOutputStream(BUF_FILE)))) {
            for (int i = 0; i < NAMES.length; i++) {
                out.writeUTF(NAMES[i]);
                out.writeDouble(SCORES[i]);
            }
        }
        System.out.println("\nChallenge: reading with buffering");
        try (DataInputStream in = new DataInputStream(
                new BufferedInputStream(new FileInputStream(BUF_FILE)))) {
            for (int i = 0; i < NAMES.length; i++) {
                System.out.println("Name: " + in.readUTF() + " | Score: " + in.readDouble());
            }
        }

        System.out.println("\nReading in the WRONG order (double first instead of UTF):");
        try (DataInputStream in = new DataInputStream(
                new BufferedInputStream(new FileInputStream(BUF_FILE)))) {
            System.out.println("Wrong value: " + in.readDouble());
            System.out.println("Wrong value: " + in.readUTF()); 
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }

    public static void main(String[] args) {
        try {
            task1WriteData();
            task2ReadData();
            task3Objects();
            challengeBuffered();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}