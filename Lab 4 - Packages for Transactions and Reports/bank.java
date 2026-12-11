import transaction.account;
import reports.transactionreports;
class bank
{
   public static void main(String args[])
   {
      System.out.println("NAME : ALIPTA PAUL");
      System.out.println("USN : 1WN25CS029");
      System.out.println();
      account a=new account(1001,5000.00);
      a.deposit(2000.00);
      a.withdraw(6000.00);
      transactionreports t=new transactionreports();
      t.report(a);
   }
}