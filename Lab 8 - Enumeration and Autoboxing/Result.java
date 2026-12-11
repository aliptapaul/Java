import java.util.Scanner;
enum Result
{
    PASS, FAIL, ABSENT
}
class Student
{
    Result result;
    int USN;
    String name;
    Integer marks;
    void accept()
    {
        System.out.println("NAME : ALIPTA PAUL");
        System.out.println("USN : 1WN25CS029");
        System.out.println();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter USN: ");
        USN = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Marks: ");
        marks = sc.nextInt();
    }
    void calculate()
    {
        int m = marks;
        if(m == -1)
            result = Result.ABSENT;
        else if(m >= 40)
            result = Result.PASS;
        else
            result = Result.FAIL;
    }
    void display()
    {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + result);
    }
}
class Main
{
    public static void main(String args[])
    {
        Student s = new Student();
        s.accept();
        s.calculate();
        s.display();
    }
}
