public class Main {

   public static void main(String []args) {
      System.out.println("Hello World");
      //BOOLEAN VARIABLES can only be true or false
      boolean lightsOn = false;
      boolean maxPresent = false;
      //BOOLEAN EXPRESSIONS are like questions (or comparisons)
      //where the only possible answers are true or false
      boolean exp1 = (maxPresent = true);// is max here?
      boolean exp2 = (lightsOn != true); //are the lights NOT on? (off)

      //comparing numerical values
      int x = 6;
      int y = 7;

      //check for EQUALITY
      System.out.println( x  == y );

      //compare numeric values (int double, using RELATIONAL operators)
      System.out.println(x<y);
      System.out.println(x>y);
      System.out.println(x<=y);
      System.out.println(x>= y);
      System.out.println(x=>y);
      System.out.println(y>=x);
      double z = 6;
      System.out.println(x ==z);
   }
}
