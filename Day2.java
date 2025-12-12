import java.util.*;
// Enterprise level mein hum yeh nhi krte hai, reason: Bahut functionality import, overhead increase;
class Report {
    private String id;
    private int marks;
    public Report(String id, int marks) {
        this.id = id;
        this.marks = marks;
    }
    public int getMarks() {return marks;}
    public String getId() {return id;}
}
class Student {
    private String id, name;
    private int marks;
    public Student(String id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }
    public String getId() {return id;}
    public int getMarks() {return marks;}

    public String getRole() {return "undergrad";}
    // Override already made method mein change ke liye use hoga
    @Override
    public String toString() {
        return id + " " + name + " (" + marks + ") " + getRole();
    }
}
// Bina constructor ke child class nhi chalta
class GraduateStudent extends Student {
    private String area;

    public GraduateStudent(String id, String name, int marks, String area) {
        super(id, name, marks);
        this.area  =area;
    }
    // Override ke case mein functionality yeh child class ko access krta hai
    // nhi toh woh super class ka use krta hai
    @Override
    public String getRole() {
        return "Grad(" + area + ")";
    };
}
// Subclass of teacher
class Teacher extends Student {
    private String dept;
    public Teacher(String id, String name, String dept) {
        super(id, name);
        this.dept = dept;
    }
    @Override
    public String getRole() {
        return "Teacher(" + dept + ")";
    }
}
// Generic class bana rhe hai hum, jisme alag alag class store ho sktte hai
class Repository<T> {
    private Map<String, T> data = new HashMap<>();
    public void save(String id, T obj) {
        data.put(id, obj);
    }
    public T find(String id) {
        return data.get(id);
    }
    public void delete(String id) {
        data.remove(id);
    }
}
public class Main {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("23BCS12703", "Skand", 100));
        list.add(new Student("23BCS10408", "Tikku", 98));
        list.add(new Student("23BCS11176", "Manuj", 99));
        list.add(new GraduateStudent("G1", "Ansh", 200, "Java"));
        list.add(new Teacher("E10010", "Alok", "DBMS"));
        Repository<Student> repo = new Repository<>();
        List<Report> record = new ArrayList<>();
        for (Student s : list) repo.save(s.getId(), s);
        System.out.println("All: ");
        list.forEach(System.out::println);
        System.out.println("\nLOOKUP S2: ");
        Student s = repo.find("23BCS12703");
        System.out.println(s!=null? s : "Not found");
        Iterator<Student> iter = list.iterator();
        while (iter.hasNext()) {
            Student st = iter.next();
            record.add(new Report(st.getId(), st.getMarks()));
        }
        record.forEach(System.out::println);
        Iterator<Student> it = list.iterator();
        while (it.hasNext()) {
            Student st = it.next();
            if (st.getMarks() < 80) {
                it.remove();
                repo.delete(st.getId());
            }
        }
        System.out.println("\nAFTER REMOVAL:  ");
        list.forEach(System.out::println);
    }
}
