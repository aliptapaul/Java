abstract class EnergySource
{
   int source_id;
   String Sourcename;
   double EnergyGenerated;
   abstract double calculateEffiency();
   EnergySource(int s,String sn,double Eg)
   {
      source_id=s;
      Sourcename=sn;
      EnergyGenerated=Eg;
   }
   void display()
   {
      System.out.println("Source ID : "+source_id);
      System.out.println("Source name : "+Sourcename);
      System.out.println("Energy Generated : "+EnergyGenerated);
      System.out.println("Efficiency : "+ calculateEffiency() +"%");
   }
}
class SolarEnergy extends EnergySource
{
   SolarEnergy(int i,String sn, double EG)
   {
      super(i,sn,EG);
   }
   double calculateEffiency()
   {
      return (EnergyGenerated/5000)*100;
   }
}
class WindEnergy extends EnergySource
{
   WindEnergy(int o,String sn, double EG)
   {
      super(o,sn,EG);
   }
   double calculateEffiency()
   {
      return (EnergyGenerated/8000)*100;
   }
}
class Energy
{
   public static void main(String args[])
   {
      EnergySource e;
      System.out.println("NAME : ALIPTA PAUL");
      System.out.println("USN : 1WN25CS029");
      System.out.println();
      e = new SolarEnergy(101,"Solar Panel",500.00);
      System.out.println("Solar Energy details:");
      e.display();
      e = new WindEnergy(102,"Wind Mill",600.00);
      System.out.println("Wind Energy details:");
      e.display();
   }
}