/*
Non-static variable: Each object has its own value.
Static variable: All objects of the same class share one value.
*/

public class VendingMachine {
    
    private String item;
    private int itemLeft;
    private int price;
    private int credit;
    private static int totalSold = 0;
    
    public VendingMachine (String item, int itemLeft, int price) {
        this.item = item;
        this.itemLeft = itemLeft;
        this.price = price;
        credit = 0;
    }
    
    public int getCredit() {
        return credit;
    }
    
    public static int getTotalSold() {
        return totalSold;
    }
    
    public boolean insert(int c) {// only accept money if item not sold out
        if (itemLeft > 0) {
            credit += c;
            return true;
        } else {
            return false;
        }
    }
    
    public int purchase() {
        if (itemLeft > 0 && credit >= price) {
        int change = credit - price;
        credit = 0;
        totalSold++;
        itemLeft--;
        return change;
        } else {
            return -1;
        }
    }
    
    public int cancel() {
        int change = credit;
        credit -= credit;
        return change;
    }
    
    public boolean isSoldOut() {
        if (itemLeft == 0) {
            return true;
        } else {
            return false;
        }
    }
    
    public String toString() {
        return item + ": " + itemLeft + " left @ " + price + "c, credit " + credit + "c";
    }
    
}