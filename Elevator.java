public class Elevator {

    //instance variables
    private int topFloor;
    private int currentFloor;
    private int floorsTravelled;


    public Elevator (int topF) {

        topFloor = topF;
        floorsTravelled = 0; 
        currentFloor = 1;

    }

    public int getCurrentFloor() {

        return currentFloor;
    }

    public int getFloorsTravelled() {

        return floorsTravelled;


    }

    public String toString() {

        return "Floor " + currentFloor + " of " + topFloor;

    }
    public boolean goTo(int floor) {

        if(floor>=1 && floor<=topFloor && floor!= currentFloor) {
         floorsTravelled += Math.abs(floor - currentFloor);
        currentFloor = floor;
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        Elevator lift = new Elevator(12);
        System.out.println(lift);
        System.out.println(lift.goTo(9));
        System.out.println(lift.goTo(4));
        System.out.println(lift.goTo(13));
        System.out.println(lift.goTo(4));
        System.out.println(lift);
        System.out.println(lift.getFloorsTravelled());
        lift.goTo(1);
        System.out.println(lift.getCurrentFloor() + " " + 
                           lift.getFloorsTravelled());
    }



}
