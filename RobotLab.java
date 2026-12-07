public class RobotLab {
    
    public static void main(String[] args) {
 //B2a 
/*
Robot r = new Robot("Bolt", 2, 3);
r.forward(4);
r.turnRight();
r.forward(3);
r.turnRight();
r.turnRight();
r.turnRight();
System.out.println(r); -----> Bolt at (5, 7) facing N
r.turnLeft();
r.forward(10); 
Robot s = new Robot("Volt", 0, 0);
System.out.println(r); -----> Bolt at (-5, 7) facing W
System.out.println(r.distanceTo(s)); -----> 12
System.out.println(r.getDistanceTravelled()); -----> 17
*/

//B2b
    Robot d = new Robot("Dizzy", 0, 0);
    for (int i = 0; i < 4; i++){
        d.turnRight();
        d.forward(5);
    }
    System.out.println(d);
    System.out.println(d.getDistanceTravelled());
    
    
//B2c
    Robot b = new Robot("Bob", 1, 1);
    moveTo(b, -4, 7);
    System.out.println(b);
    System.out.println(b.getDistanceTravelled());
    moveTo(b, 0, 0);
    System.out.println(b);
    System.out.println(b.sameSpot(d));
    
//B2d
    Robot s = new Robot("Spinner", 0, 0);
    int steps = 1;
    int moveCount = 0;
    
        while (s.distanceTo(d) <= 20) {
            s.forward(steps);
            s.turnRight();
            steps++;
            moveCount++;
        }
    System.out.println(s);
    System.out.println(s.getDistanceTravelled());
    System.out.println(moveCount);
    }

//B2c
    public static void moveTo(Robot r, int targetX, int targetY) {
        int dx = targetX - r.getX();
        int dy = targetY - r.getY();
        
        if (dx > 0) {
            while (!r.getHeading().equals("E")){//Always check the return type of the getter before comparing values.
              r.turnRight();   
            }
            r.forward(dx);
        } else if (dx < 0) {
            while (!r.getHeading().equals("W")){
              r.turnRight();   
            }
            r.forward(Math.abs(dx));
        }
        
                
        if (dy > 0) {
            while (!r.getHeading().equals("N")){
              r.turnRight();   
            }
            r.forward(dy);
        } else if (dy < 0) {
            while (!r.getHeading().equals("S")){
              r.turnRight();   
            }
            r.forward(Math.abs(dy));
        }
        
    }
}