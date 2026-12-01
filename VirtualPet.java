public class VirtualPet {

    //instance variables

    private int hunger; 
    private int happiness;
    private String name; 

    public VirtualPet(String n) {

        name = n; 
        hunger = 5;
        happiness = 5;


    }

    public VirtualPet(String n, int hu, int ha) {

        name = n;
        hunger = hu;
        happiness = ha;

    }

    public String getName() {

        return name;
    }

    public int getHunger() {

        return hunger;
    }

    public int getHappiness() {

        return happiness;
    }

    public boolean isHappy() {

        return happiness>=7 && hunger<=4;

    }

    public String toString() {

return name + " (hunger " + hunger + ", happiness " + happiness + ")";    
}

    public void play() {
        happiness = happiness + 2;
        if(happiness>10) {
        happiness = 10;
        }
        hunger++;
        if(hunger>10) {
            
            hunger  = 10;
        }


    }

    public void feed() {
        hunger = hunger - 3;
        if(hunger<0) {
            hunger = 0;
        }
    }

   public static void main(String[] args) {
    VirtualPet mochi = new VirtualPet("Mochi");
    VirtualPet rex = new VirtualPet("Rex", 9, 9);
    System.out.println(mochi);
    System.out.println(rex.isHappy());
    mochi.play();
    mochi.play();
    System.out.println(mochi);
    mochi.feed();
    mochi.feed();
    mochi.feed();
    System.out.println(mochi.getHunger());
    System.out.println(mochi.isHappy());
    rex.play();
    rex.play();
    System.out.println(rex);
}



}
