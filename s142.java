import java.util.Scanner;

class SYMarks {
    int computer, maths, electronics;

    SYMarks(int c, int m, int e) {
        this.computer = c;
        this.maths = m;
        this.electronics = e;
    }
}

class TYMarks {
    int theory, practicals;

    TYMarks(int t, int p) {
        this.theory = t;
        this.practicals = p;
    }
}

class Student {
    int roll;
    String name;
    SYMarks sy;
    TYMarks ty;

    Student(int roll, String name, SYMarks sy, TYMarks ty) {
        this.roll = roll;
        this.name = name;
        this.sy = sy;
        this.ty = ty;
    }

    void displayResult() {
        int totalComputer = sy.computer + ty.theory; 
        int total = sy.computer + sy.maths + sy.electronics + ty.theory + ty.practicals;
        double percent = (total * 100.0) / 500; 
        String grade;
        if(percent >= 70) 
        grade = "A";
        else if(percent >= 60)
         grade = "B";
        else if(percent >= 50)
         grade = "C";
        else if(percent >= 40) 
        grade = "Pass Class";
        else grade = "FAIL";

        System.out.println("\n--- Student Result ---");
        System.out.println("Roll: " + roll + ", Name: " + name);
        System.out.println("SY Marks - Computer: " + sy.computer + ", Maths: " + sy.maths + ", Electronics: " + sy.electronics);
        System.out.println("TY Marks - Theory: " + ty.theory + ", Practicals: " + ty.practicals);
        System.out.println("Total Computer Marks (SY+TY): " + totalComputer);
        System.out.println("Percentage: " + percent + "%");
        System.out.println("Grade: " + grade);
    }
}

public class s142{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        Student[] students = new Student[n];

        for(int i=0; i<n; i++) {
            System.out.println("\nEnter details for student " + (i+1));
            System.out.print("Roll: "); int roll = sc.nextInt();
            sc.nextLine(); 
            System.out.print("Name: "); String name = sc.nextLine();

            System.out.println("Enter SY Marks (Computer Maths Electronics):");
            int c = sc.nextInt();
            int m = sc.nextInt();
            int e = sc.nextInt();
            SYMarks sy = new SYMarks(c, m, e);

            System.out.println("Enter TY Marks (Theory Practicals):");
            int t = sc.nextInt();
            int p = sc.nextInt();
            TYMarks ty = new TYMarks(t, p);

            students[i] = new Student(roll, name, sy, ty);
        }

        for(Student s : students) s.displayResult();
        sc.close();
    }
}
