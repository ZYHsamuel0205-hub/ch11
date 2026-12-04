public class VirtualPet {
    private int hunger;
    private int happiness;
    private String name;

    public VirtualPet(String name) {
      setName(name);
        hunger = 5;
        happiness = 5;
    }

    public VirtualPet(String name, int hunger, int happiness) {
        setName(name);
        setHunger(hunger);
        setHappiness(happiness);
    }

    public void setName(String n) {
        name = n;
    }

    public void setHunger(int h) {
        if (h <= 0) {
            hunger = 0;
        } else if (h >= 10) {
            hunger = 10;
        } else {
            hunger = h;
        }
    }

    public void setHappiness(int n) {
        if (n <= 0) {
            happiness = 0;
        } else if (n >= 10) {
            happiness = 10;
        } else {
            happiness = n;
        }
    }

    public int getHunger() {
        return hunger;
    }
    public int getHappiness() {
        return happiness;
    }
    public String getName() {
        return name;
    }

    public void feed() {
        setHunger(hunger - 3);
    }

    public void play() {
    setHappiness(happiness + 2);
    setHunger(hunger + 1);
    }
    
    
    public boolean isHappy () {
        if (happiness >= 7 && hunger <= 4) {
            return true;
        } else {
            return false;
        }
    }
    
    
        public String toString() {
            return name + "(hunger " + hunger + ", " + "happiness " + happiness + ")";
        }
}
