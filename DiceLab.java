public class DiceLab {

    public static void main(String [] args) {
        b1a();
        b1b();
        b1c();

    }
    public static void b1a() {
    Die d1 = new Die();
        Die d2 = new Die();

        int trials = 1000;
        int sevens = 0; 
        for(int i =0; i<1000; i++) {
            int sum = d1.roll() + d2.roll();
            if(sum == 7) {
                sevens ++;
            }
        }
        double percent = 100.0 * sevens/trials;
        System.out.print(percent);
    }
    public static void b1b() {
        Die d1 = new Die();
        Die d2 = new Die();
        Die d3 = new Die();
        Die d4 = new Die();
        Die d5 = new Die();

        boolean sixseven = false;
        int rolls = 0;
       while(!sixseven) {
        d1.roll(); 
        d2.roll();
        d3.roll();
        d4.roll();
        d5.roll();
        rolls++;
        sixseven = d1.getValue() == d2.getValue() && d1.getValue() == d3.getValue()  && d1.getValue() == d4.getValue() && d1.getValue() == d5.getValue();

       }
           System.out.println("Yahtzee of " + d1.getValue() + "s after " + rolls + " rolls");

    }

    public static void b1c() {

        Die d1 = new Die(20);
        Die d2 = new Die();
        Die d3 = new Die();

        int countFifteen = 0;
        int countSum = 0;

        for(int i =0; i<10000; i++) {
            if(d2.roll()+ d3.roll()>=9) {
                countSum++;
            }
            if(d1.roll()>=15) {
                countFifteen ++;
            }
        }
ystem.out.println("d20 rolls of 15 or more: " + countFifteen);
    System.out.println("2d6 totals of 9 or more: " + countSum);
    }


}
