public class DiceLab {
  
   public static void main(String[] args) {
       //B1a
      Die d1 = new Die(); 
      Die d2 = new Die();
      int count = 0;

   for (int i = 0; i < 1000; i++) {
       d1.roll();
       d2.roll();
  
       if (d1.getValue() + d2.getValue() == 7) {
           count++;
       }
     }
   
     double percent = count / 1000.0 * 100;
     
   System.out.println("Number of sum 7: " + count);
   System.out.println("Percentage: " + percent + "%");
   
       //B1b
      Die d3 = new Die(); 
      Die d4 = new Die(); 
      Die d5 = new Die();
      
    // The constructors automatically roll the dice.
    // All five dice already have values before entering the loop.

    // Perform a fresh roll of all five dice and count it as the first attempt.
      d1.roll();
      d2.roll();
      d3.roll();
      d4.roll();
      d5.roll();
      int rollCount = 1;
      
      // Continue rolling while not all five dice match.
      while (!(d1.matches(d2) && d1.matches(d3) && d1.matches(d4) && d1.matches(d5))) {//if not all of them are true, loop continue
          d1.roll();
          d2.roll();
          d3.roll();
          d4.roll();
          d5.roll();
          rollCount++;
      }
      System.out.println("Matching value: " + d1.getValue());
      System.out.println("Number of rolls: " + rollCount);
      
      //B1c
      int countAbove15 = 0;
      int countTotal9 = 0;
      Die d6 = new Die(20);
      
      for (int i = 0; i < 10000; i++) {
          d6.roll();
          if (d6.getValue() >= 15) {
              countAbove15++;
          }
          
          d1.roll();
          d2.roll();
          if (d1.getValue() + d2.getValue() >= 9){
              countTotal9++;
          }
      }
      
      System.out.println("d20 rolls of 15 or more: " + countAbove15);
      System.out.println("2d6 rolls totalling 9 or more: " + countTotal9);
      
      if (countAbove15 > countTotal9) {
          System.out.println("Yes. A d20 roll of 15 or more is more likely than a 2d6 roll totalling 9 or more.");
      } else if (countAbove15 < countTotal9) {
          System.out.println("No. A d20 roll of 15 or more is less likely than a 2d6 roll totalling 9 or more.");
      } else {
          System.out.println("Equally likely!");
      }
   }
}