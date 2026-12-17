class Student {
    int rollNo;
    String name;
    String branch;
    int age;

  
    Student(int r, String n, String b, int a) {
        rollNo = r;
        name = n;
        branch = b;
        age = a;
    }


    void displayInfo() {
        System.out.println("Student Information");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Branch: " + branch);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        Student s1 = new Student(30, "abc", "IT", 18);

        s1.displayInfo();
    }
}
