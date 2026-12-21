class Student {

    Student() {
        System.out.println("it contains constructor Student");
    }

    Student(int marks) {
        System.out.println("the Student marks are=" + marks);
    }

    Student(int age, boolean present) {
        System.out.println("the Student age is=" + age);
        System.out.println("the Student present is=" + present);
    }

    Student(int rollNo, double percentage, char grade) {
        System.out.println("the Student rollNo is=" + rollNo);
        System.out.println("the Student percentage is=" + percentage);
        System.out.println("the Student grade is=" + grade);
    }

    Student(long studentId, int fees, int totalMarks, String name) {
        System.out.println("the Student studentId is=" + studentId);
        System.out.println("the Student fees is=" + fees);
        System.out.println("the Student totalMarks is=" + totalMarks);
        System.out.println("the Student name is=" + name);
    }

    static void theStudentDetailsPresent() {
        System.out.println("Yes the Student Details are Present");
    }
}
