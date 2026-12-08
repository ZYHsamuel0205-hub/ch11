public class RGBColorLab {
    public static void main(String[] args) {
//B3a
    for (int i = 0; i <= 5; i++) {
        int red = 255 - (51 * i);
        int green = 0;
        int blue = 51 * i;
        
        RGBColor color = new RGBColor(red, green, blue);  
        System.out.println(color.toHex());
        System.out.println(color);
        }
        
//B3b
/*
RGBColor c1 = new RGBColor(200, 100, 300);
RGBColor c2 = c1;
RGBColor c3 = new RGBColor(200, 100, 255);
System.out.println(c1); -----> rgb(200, 100, 255)
System.out.println(c1 == c3); -----> false

// == checks whether two reference variables point to the same object.
// equals() compares the contents of objects, depending on how
// the equals() method is defined.

System.out.println(c1.equals(c3)); -----> true 
c2.brighten(50);
System.out.println(c1); -----> rgb(250, 150, 255)
RGBColor c4 = c1.mix(c3);
System.out.println(c4); rgb(225, 125, 255)
c4.inverse();       won't print but c4 will have instance variable: rgb(30, 130, 0)
System.out.println(c4.toHex()); -----> #1E8200
System.out.println(c1 == c2); -----> true
*/



RGBColor c1 = new RGBColor(200, 100, 300);
RGBColor c2 = c1;
RGBColor c3 = new RGBColor(200, 100, 255);
System.out.println(c1);
System.out.println(c1 == c3);
System.out.println(c1.equals(c3));
c2.brighten(50);
System.out.println(c1);
RGBColor c4 = c1.mix(c3);
System.out.println(c4);

//!!
c4.inverse();


System.out.println(c4.toHex());
System.out.println(c1 == c2);


//B3c
    RGBColor teal = new RGBColor(14, 91, 102);
    RGBColor amber = new RGBColor(155, 20, 88);
    RGBColor paper = new RGBColor(242, 243, 241);
    System.out.println(darkest(teal, amber, paper));
    System.out.println(darkest(paper, amber, teal) == teal);
    }
    
//B3c
    public static RGBColor darkest(RGBColor a, RGBColor b, RGBColor c) {
        if (a.brightness() <= b.brightness() && a.brightness() <= c.brightness()) {
            return a;
        } else if (b.brightness() <= a.brightness() && b.brightness() <= c.brightness()) {
            return b;
        } else {
            return c;
        }
    }
    
// Arguments are the actual values or references passed into a method.
// Parameters are the local variables that receive those values.

// darkest(teal, amber, paper);
// teal, amber, and paper are arguments.

// darkest(RGBColor a, RGBColor b, RGBColor c)
// a, b, and c are parameters.

// Inside darkest(), must use the parameter names a, b, and c,
// because teal, amber, and paper are local variables inside main()
//and cannot be directly accessed by darkest().

// a and teal are separate reference variables,
// but they point to the same object when teal is passed into a.

// Returning a returns the original object's reference,
// not a copy of the object.

}