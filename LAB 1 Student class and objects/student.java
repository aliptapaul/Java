import java.util.Scanner;
class student
{
   String usn;
   String name;
   void accept()
   {
      Scanner sc=new Scanner(System.in);
      System.out.print("Enter USN:");
      usn=sc.nextLine();
      System.out.print("Enter Name:");
      name=sc.nextLine();
   }
   void display()
   {
      System.out.println("USN : "+usn);
      System.out.println("Name : "+name);
   }
}
class demo1
{
   public static void main(String args[])
   {
      Scanner sc=new Scanner(System.in);
      student s1=new student();
      System.out.println("NAME : ALIPTA PAUL");
      System.out.println("USN : 1WN25CS029");
      System.out.println();
      s1.accept();
      System.out.println("Student 1 details:");
      s1.display();
      student s2=new student();
      s2.accept();
      System.out.println("Student 2 details:");
      s2.display();
      sc.close();
   }
}