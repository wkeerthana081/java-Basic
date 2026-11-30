class Student {
    private int studentId;
    private String studentName;
    private int marks;

    public Student(int studentId, String studentName, int marks){
        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
    }

    public int getstudentId(){
        return studentId;
    }
    public void setstudentID(int studentId){
        this.studentId = studentId;
    }

    public String getstudentName(){
        return studentName;
    }
    public void setstudentName(String studentName){
        this.studentName = studentName;
    }

    public int getmarks(){
        return marks;
    }
    public void setmarks(int marks){
        this.marks = marks;
    }

    void displayDetails(){
        System.out.println(studentId);
        System.out.println(studentName);
        System.out.println(marks);
    }
}



public class Main {
    public static void main(String[] args) {
        Student s  = new Student(101, "keethu", 90);
        s.displayDetails();
    }
}
