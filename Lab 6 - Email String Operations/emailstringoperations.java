import java.util.Scanner;
class emailstringoperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("NAME : ALIPTA PAUL");
        System.out.println("USN : 1WN25CS029");
        System.out.println();
        System.out.println("Enter email address:");
        String email = sc.nextLine();
        System.out.println("Length: " + email.length());
        int pos = email.indexOf('@');
        System.out.println("Username: " + email.substring(0, pos));
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Valid college email");
        else
            System.out.println("Not a college email");
        email = email.toLowerCase();
        System.out.println("Lowercase: " + email);
        System.out.println("Enter prefix:");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("Starts with prefix");
        else
            System.out.println("Does not start with prefix");
        System.out.println(email.endsWith("bmsce.ac.in"));
        System.out.println("Updated email: " +
        email.replace("bmsce.ac.in", "cse.bmsce.ac.in"));
        System.out.println("Contains cse: " + email.contains("cse"));
        System.out.println("Contains 2025: " + email.contains("2025"));
        System.out.println("Trimmed email: " + email.trim());
        System.out.println("Enter another email:");
        String email2 = sc.nextLine();

        if (email.equalsIgnoreCase(email2.trim()))
            System.out.println("Both emails are same");
        else
            System.out.println("Emails are different");

        sc.close();
    }
}
