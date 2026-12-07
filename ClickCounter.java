public class ClickCounter {
    
    private int count;
    private int maxCount;
    
    public ClickCounter (int maxCount) {
        count = 0;
        this.maxCount = maxCount;
    }
    
    public int getCount() {
        return count;
    }
    
    public boolean isFull() {
        if (count >= maxCount) {
            return true;
        } else {
            return false;
        }
    }
    
    public void click() {
        if (!isFull()){
           count++;  
        }
        
/* 
        OR 
        count++;
        if (count > maxCount) {
        count = maxCount;
     }
        OR
        if (count < maxCount) {
        count++;
     } 
*/
    }
    
    public void reset() {
        count = 0;
    }
    
    public String toString() {
        return "Count: " + count + "/" + maxCount;
    }
}