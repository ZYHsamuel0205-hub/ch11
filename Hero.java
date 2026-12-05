// static methods belong to the class, not an individual object.
// They cannot directly access instance variables.
// The class name can be omitted when called within the same class.

// Static variables belong to the class and are shared by all objects.
// Instance variables belong to individual objects.class

// Inside the same class, getters are optional for accessing instance variables.

public class Hero {
    
    private String name;
    private int hp;
    private int power; 
    private static int heroCount = 0;
    private int maxHp;
    
    public Hero(String name, int maxHp, int power) {
        this.name = name;
        hp = maxHp;
        this.power = power;
        heroCount += 1;
        this.maxHp = maxHp;
    }
    
    public String getName() {
        return name;
    }
    
    public int getHp() {
        return hp;
    }
    
    public int getPower() {
        return power;
    }
    
    public static int getHeroCount() {
        return heroCount;
    }
    
    public boolean isDefeated() {
        if (hp == 0) {
            return true;
        } else {
        return false;
        }
    }
    
    public void takeDamage(int amount) {
        if (hp - amount > 0) {
            hp -= amount;
    } else {
        hp = 0;
    }
}

    public void heal(int amount) {
      if (!isDefeated()) {//Since isDefeated() is a method, you need () to call it!!
        if (hp + amount < maxHp) {
            hp += amount;
        } else {
            hp = maxHp;
        }
    }
  }
  
  public boolean attack(Hero target) {//Hero is the data type, target is the variable name
      if (!isDefeated() && !target.isDefeated() && !name.equals(target.getName())) {
          target.takeDamage(power);
          return true;
      } else {
          return false;
      }
  }
  
  public String toString() {
      if (!isDefeated()) {
          return name + " [HP " + hp + "/" + maxHp + "]";
      } else {
          return name + " [DEFEATED]";
      }

  }
}