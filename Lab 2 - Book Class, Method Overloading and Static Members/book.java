class book
{
   int book_id;
   String title;
   String author;
   double price;
   static int count;
   book(int bid,String t,String a,double p)
   {
      book_id=bid;
      title=t;
      author=a;
      price=p;
      count++;
   }
   void display()
   {
      System.out.println("Book id : "+book_id);
      System.out.println("Title : "+title);
      System.out.println("Author : "+author);
      System.out.println("Price : "+price);
   }
   void search(int b_id)
   {
      if(book_id==b_id)
         System.out.println("Book found");
      else
         System.out.println("Book not found");
   }
   void search(String t)
   {
      if(title.equalsIgnoreCase(t))
         System.out.println("Book found");
      else
         System.out.println("Book not found");
   }
   book costlier(book b)
   {
      if(this.price>b.price)
         return this;
      else
         return b;
   }
}
class maain
{
   public static void main(String Args[])
   {
      System.out.println("NAME : ALIPTA PAUL");
      System.out.println("USN : 1WN25CS029");
      System.out.println();
      book b1=new book(101,"Hams","James",2000.00);
      b1.display();
      b1.search(101);
      b1.search("HAMS");
      book b2=new book(102,"Hammer","Bond",2200.00);
      book b3=b1.costlier(b2);
      System.out.println("Costlier book is : ");
      b3.display();
   }
}
   