class StudentRunner {
    public static void main(String[] args) {

        Student.theStudentDetailsPresent();

        new Student();

        new Student(450);
        new Student(20, true);
        new Student(101, 89.5d, 'A');
        new Student(9988776l, 25000, 500, "Rahul");
    }
}
