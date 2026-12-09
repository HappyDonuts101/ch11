public class ClickCounter {

    //instance variables
   private int count;
   private int total;

    public ClickCounter(int total) {
        this.total = total;
        count = 0; 
    }

    public int getCount() {
        return count;
    }

    

    public void click() {

        if(count<total) count++;
    }

    public boolean isFull() {

        return count==total;
    }

    public void reset() {

        count = 0; 


    }
    


 



}
